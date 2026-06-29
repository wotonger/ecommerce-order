package com.ecommerce.dao;

import com.ecommerce.model.Order;
import com.ecommerce.util.MongoUtil;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import org.bson.Document;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.*;

/**
 * MongoDB订单数据访问对象（未结账订单）
 * 负责对MongoDB中未结账订单的查询和操作
 */
public class MongoOrderDao {

    private MongoCollection<Document> collection;

    public MongoOrderDao() {
        collection = MongoUtil.getUnsettledOrderCollection();
    }

    /**
     * 查询未结账订单：根据商品名称和最低价格筛选，分页返回
     */
    public List<Order> queryUnsettledOrders(String productName, BigDecimal minPrice,
                                            int page, int pageSize) {
        List<Order> orders = new ArrayList<>();
        List<Document> pipeline = new ArrayList<>();

        // 匹配条件：未结账状态
        Document match = new Document("status", "未结账");

        // 如果指定了商品名称，添加名称筛选（模糊匹配）
        if (productName != null && !productName.trim().isEmpty()) {
            match.append("productName",
                new Document("$regex", productName.trim())
                      .append("$options", "i"));
        }

        // 如果指定了最低价格，添加价格筛选
        if (minPrice != null) {
            match.append("productPrice",
                new Document("$gte", minPrice.doubleValue()));
        }

        pipeline.add(new Document("$match", match));
        pipeline.add(new Document("$sort", new Document("orderDate", -1)));
        pipeline.add(new Document("$skip", (page - 1) * pageSize));
        pipeline.add(new Document("$limit", pageSize));

        MongoCursor<Document> cursor = collection.aggregate(pipeline).iterator();
        try {
            while (cursor.hasNext()) {
                orders.add(documentToOrder(cursor.next()));
            }
        } finally {
            cursor.close();
        }
        return orders;
    }

    /**
     * 获取符合条件的未结账订单总数
     */
    public long countUnsettledOrders(String productName, BigDecimal minPrice) {
        Document match = new Document("status", "未结账");

        if (productName != null && !productName.trim().isEmpty()) {
            match.append("productName",
                new Document("$regex", productName.trim())
                      .append("$options", "i"));
        }
        if (minPrice != null) {
            match.append("productPrice",
                new Document("$gte", minPrice.doubleValue()));
        }
        return collection.countDocuments(match);
    }

    /**
     * 分类别汇总未结账订单的商品金额（商品金额 = 商品价格 × 商品数量）
     */
    public List<Document> getCategoryAmountSummary() {
        List<Document> pipeline = new ArrayList<>();

        // 仅统计未结账订单
        pipeline.add(new Document("$match", new Document("status", "未结账")));

        // 按商品类别分组，汇总金额
        pipeline.add(new Document("$group",
            new Document("_id", "$category")
                  .append("totalAmount", new Document("$sum",
                      new Document("$multiply",
                          java.util.Arrays.asList("$productPrice", "$quantity"))))
                  .append("orderCount", new Document("$sum", 1))
                  .append("productList", new Document("$addToSet", "$productName"))
        ));

        // 按总金额降序排列
        pipeline.add(new Document("$sort", new Document("totalAmount", -1)));

        List<Document> results = new ArrayList<>();
        MongoCursor<Document> cursor = collection.aggregate(pipeline).iterator();
        try {
            while (cursor.hasNext()) {
                results.add(cursor.next());
            }
        } finally {
            cursor.close();
        }
        return results;
    }

    /**
     * 向MongoDB中插入未结账订单
     */
    public void insertUnsettledOrder(Order order) {
        Document doc = orderToDocument(order);
        collection.insertOne(doc);
    }

    /**
     * 将订单状态从"未结账"更新为"已结账"（结账操作）
     */
    public void settleOrder(String orderId) {
        collection.updateOne(
            new Document("orderId", orderId),
            new Document("$set", new Document("status", "已结账"))
        );
    }

    // 辅助方法：Document -> Order
    private Order documentToOrder(Document doc) {
        Order order = new Order();
        order.setOrderId(doc.getString("orderId"));
        order.setProductId(doc.getInteger("productId", 0));
        order.setProductName(doc.getString("productName"));
        order.setProductPrice(BigDecimal.valueOf(doc.getDouble("productPrice")));
        order.setCategory(doc.getString("category"));
        order.setQuantity(doc.getInteger("quantity", 0));
        order.setTotalAmount(BigDecimal.valueOf(doc.getDouble("totalAmount")));
        order.setOrderDate(doc.getDate("orderDate"));
        order.setStatus(doc.getString("status"));
        return order;
    }

    // 辅助方法：Order -> Document
    private Document orderToDocument(Order order) {
        return new Document("orderId", order.getOrderId())
            .append("productId", order.getProductId())
            .append("productName", order.getProductName())
            .append("productPrice", order.getProductPrice().doubleValue())
            .append("category", order.getCategory())
            .append("quantity", order.getQuantity())
            .append("totalAmount", order.getTotalAmount().doubleValue())
            .append("orderDate", order.getOrderDate())
            .append("status", order.getStatus());
    }
}
