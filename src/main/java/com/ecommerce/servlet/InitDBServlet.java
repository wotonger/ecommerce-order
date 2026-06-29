package com.ecommerce.servlet;

import com.ecommerce.util.DBUtil;
import com.ecommerce.util.MongoUtil;
import com.mongodb.client.MongoCollection;
import org.bson.Document;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import java.sql.Connection;
import java.sql.Statement;
import java.util.Arrays;
import java.util.Date;

/**
 * 数据库初始化Servlet
 * 在应用启动时自动创建MySQL表结构和MongoDB示例数据
 */
public class InitDBServlet extends HttpServlet {

    @Override
    public void init() throws ServletException {
        System.out.println("=== 开始初始化数据库 ===");
        try {
            initMySQL();
            System.out.println("MySQL初始化完成");
        } catch (Exception e) {
            System.err.println("MySQL初始化失败: " + e.getMessage());
            e.printStackTrace();
        }
        try {
            initMongoDB();
            System.out.println("MongoDB初始化完成");
        } catch (Exception e) {
            System.err.println("MongoDB初始化失败: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println("=== 数据库初始化结束 ===");
    }

    private void initMySQL() throws Exception {
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement()) {

            // 创建商品表
            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS products (" +
                "  id INT AUTO_INCREMENT PRIMARY KEY," +
                "  name VARCHAR(200) NOT NULL COMMENT '商品名称'," +
                "  price DECIMAL(10,2) NOT NULL COMMENT '商品价格'," +
                "  category VARCHAR(100) NOT NULL COMMENT '商品类别'" +
                ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品信息表'"
            );

            // 创建订单表
            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS orders (" +
                "  order_id VARCHAR(50) PRIMARY KEY COMMENT '订单ID'," +
                "  product_id INT NOT NULL COMMENT '商品ID'," +
                "  quantity INT NOT NULL DEFAULT 1 COMMENT '商品数量'," +
                "  total_amount DECIMAL(12,2) NOT NULL COMMENT '订单总金额'," +
                "  order_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '订单日期'," +
                "  status VARCHAR(20) NOT NULL DEFAULT '未结账' COMMENT '订单状态'," +
                "  FOREIGN KEY (product_id) REFERENCES products(id)" +
                ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单信息表'"
            );

            // 插入示例商品数据（如果表为空）
            java.sql.ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM products");
            rs.next();
            if (rs.getInt(1) == 0) {
                stmt.executeUpdate(
                    "INSERT INTO products (name, price, category) VALUES " +
                    "('笔记本电脑', 8000.00, '电子产品')," +
                    "('机械键盘', 599.00, '电子产品')," +
                    "('无线鼠标', 199.00, '电子产品')," +
                    "('Python编程书籍', 89.00, '图书')," +
                    "('NoSQL数据库实战', 69.00, '图书')," +
                    "('运动跑鞋', 899.00, '运动户外')," +
                    "('瑜伽垫', 129.00, '运动户外')," +
                    "('速干T恤', 159.00, '服装')," +
                    "('休闲牛仔裤', 399.00, '服装')," +
                    "('智能手机', 4999.00, '电子产品')," +
                    "('蓝牙耳机', 459.00, '电子产品')," +
                    "('Java核心技术', 99.00, '图书')," +
                    "('羽毛球拍', 259.00, '运动户外')," +
                    "('运动水壶', 79.00, '运动户外')," +
                    "('冬季羽绒服', 1299.00, '服装')"
                );
            }

            // 插入示例已结账订单数据
            rs = stmt.executeQuery("SELECT COUNT(*) FROM orders WHERE status='已结账'");
            rs.next();
            if (rs.getInt(1) == 0) {
                stmt.executeUpdate(
                    "INSERT INTO orders (order_id, product_id, quantity, total_amount, order_date, status) VALUES " +
                    "('ORD20260601001', 1, 1, 8000.00, '2026-06-01 10:30:00', '已结账')," +
                    "('ORD20260601002', 2, 2, 1198.00, '2026-06-01 14:20:00', '已结账')," +
                    "('ORD20260602001', 4, 3, 267.00, '2026-06-02 09:15:00', '已结账')," +
                    "('ORD20260603001', 6, 1, 899.00, '2026-06-03 16:45:00', '已结账')," +
                    "('ORD20260604001', 8, 2, 318.00, '2026-06-04 11:00:00', '已结账')," +
                    "('ORD20260605001', 10, 1, 4999.00, '2026-06-05 08:30:00', '已结账')," +
                    "('ORD20260606001', 3, 5, 995.00, '2026-06-06 13:20:00', '已结账')," +
                    "('ORD20260607001', 5, 2, 138.00, '2026-06-07 10:00:00', '已结账')," +
                    "('ORD20260608001', 7, 3, 387.00, '2026-06-08 15:30:00', '已结账')," +
                    "('ORD20260609001', 9, 1, 399.00, '2026-06-09 12:00:00', '已结账')," +
                    "('ORD20260610001', 11, 2, 918.00, '2026-06-10 09:45:00', '已结账')," +
                    "('ORD20260611001', 12, 1, 99.00, '2026-06-11 14:00:00', '已结账')," +
                    "('ORD20260612001', 13, 2, 518.00, '2026-06-12 11:30:00', '已结账')," +
                    "('ORD20260613001', 14, 3, 237.00, '2026-06-13 16:00:00', '已结账')," +
                    "('ORD20260614001', 15, 1, 1299.00, '2026-06-14 10:15:00', '已结账')"
                );
            }
        }
    }

    private void initMongoDB() {
        MongoCollection<Document> collection = MongoUtil.getUnsettledOrderCollection();

        // 检查是否已有数据
        if (collection.countDocuments() > 0) {
            System.out.println("MongoDB已有数据，跳过初始化");
            return;
        }

        // 插入示例未结账订单数据
        Document[][] sampleOrders = {
            {new Document("orderId", "ORD20260615001")
                .append("productId", 1).append("productName", "笔记本电脑")
                .append("productPrice", 8000.00).append("category", "电子产品")
                .append("quantity", 2).append("totalAmount", 16000.00)
                .append("orderDate", new Date()).append("status", "未结账")},
            {new Document("orderId", "ORD20260615002")
                .append("productId", 3).append("productName", "无线鼠标")
                .append("productPrice", 199.00).append("category", "电子产品")
                .append("quantity", 5).append("totalAmount", 995.00)
                .append("orderDate", new Date()).append("status", "未结账")},
            {new Document("orderId", "ORD20260616001")
                .append("productId", 5).append("productName", "NoSQL数据库实战")
                .append("productPrice", 69.00).append("category", "图书")
                .append("quantity", 10).append("totalAmount", 690.00)
                .append("orderDate", new Date()).append("status", "未结账")},
            {new Document("orderId", "ORD20260616002")
                .append("productId", 10).append("productName", "智能手机")
                .append("productPrice", 4999.00).append("category", "电子产品")
                .append("quantity", 1).append("totalAmount", 4999.00)
                .append("orderDate", new Date()).append("status", "未结账")},
            {new Document("orderId", "ORD20260617001")
                .append("productId", 6).append("productName", "运动跑鞋")
                .append("productPrice", 899.00).append("category", "运动户外")
                .append("quantity", 3).append("totalAmount", 2697.00)
                .append("orderDate", new Date()).append("status", "未结账")},
            {new Document("orderId", "ORD20260617002")
                .append("productId", 8).append("productName", "速干T恤")
                .append("productPrice", 159.00).append("category", "服装")
                .append("quantity", 4).append("totalAmount", 636.00)
                .append("orderDate", new Date()).append("status", "未结账")},
            {new Document("orderId", "ORD20260618001")
                .append("productId", 11).append("productName", "蓝牙耳机")
                .append("productPrice", 459.00).append("category", "电子产品")
                .append("quantity", 8).append("totalAmount", 3672.00)
                .append("orderDate", new Date()).append("status", "未结账")},
            {new Document("orderId", "ORD20260618002")
                .append("productId", 13).append("productName", "羽毛球拍")
                .append("productPrice", 259.00).append("category", "运动户外")
                .append("quantity", 6).append("totalAmount", 1554.00)
                .append("orderDate", new Date()).append("status", "未结账")},
            {new Document("orderId", "ORD20260619001")
                .append("productId", 15).append("productName", "冬季羽绒服")
                .append("productPrice", 1299.00).append("category", "服装")
                .append("quantity", 2).append("totalAmount", 2598.00)
                .append("orderDate", new Date()).append("status", "未结账")},
            {new Document("orderId", "ORD20260619002")
                .append("productId", 2).append("productName", "机械键盘")
                .append("productPrice", 599.00).append("category", "电子产品")
                .append("quantity", 15).append("totalAmount", 8985.00)
                .append("orderDate", new Date()).append("status", "未结账")},
            {new Document("orderId", "ORD20260620001")
                .append("productId", 9).append("productName", "休闲牛仔裤")
                .append("productPrice", 399.00).append("category", "服装")
                .append("quantity", 7).append("totalAmount", 2793.00)
                .append("orderDate", new Date()).append("status", "未结账")},
            {new Document("orderId", "ORD20260620002")
                .append("productId", 7).append("productName", "瑜伽垫")
                .append("productPrice", 129.00).append("category", "运动户外")
                .append("quantity", 20).append("totalAmount", 2580.00)
                .append("orderDate", new Date()).append("status", "未结账")},
        };

        for (Document[] docs : sampleOrders) {
            collection.insertOne(docs[0]);
        }
        System.out.println("MongoDB插入 " + sampleOrders.length + " 条未结账订单数据");
    }
}
