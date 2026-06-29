package com.ecommerce.dao;

import com.ecommerce.model.Order;
import com.ecommerce.util.DBUtil;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * 订单数据访问对象 - MySQL（已结账订单）
 * 负责对MySQL中已结账订单的CRUD操作
 */
public class OrderDao {

    /**
     * 分页查询已结账订单信息
     * 返回：商品名称、商品数量、商品价格
     */
    public List<Order> getSettledOrdersByPage(int page, int pageSize) throws SQLException {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT o.order_id, o.product_id, p.name AS product_name, " +
                     "p.price AS product_price, p.category, o.quantity, o.total_amount, " +
                     "o.order_date, o.status " +
                     "FROM orders o " +
                     "JOIN products p ON o.product_id = p.id " +
                     "WHERE o.status = '已结账' " +
                     "ORDER BY o.order_date DESC " +
                     "LIMIT ? OFFSET ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, pageSize);
            stmt.setInt(2, (page - 1) * pageSize);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    orders.add(mapOrder(rs));
                }
            }
        }
        return orders;
    }

    /**
     * 获取已结账订单总数
     */
    public int getSettledOrderCount() throws SQLException {
        String sql = "SELECT COUNT(*) FROM orders WHERE status = '已结账'";
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }

    /**
     * 获取所有已结账订单（不分页）
     */
    public List<Order> getAllSettledOrders() throws SQLException {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT o.order_id, o.product_id, p.name AS product_name, " +
                     "p.price AS product_price, p.category, o.quantity, o.total_amount, " +
                     "o.order_date, o.status " +
                     "FROM orders o JOIN products p ON o.product_id = p.id " +
                     "WHERE o.status = '已结账' ORDER BY o.order_date DESC";

        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                orders.add(mapOrder(rs));
            }
        }
        return orders;
    }

    private Order mapOrder(ResultSet rs) throws SQLException {
        Order order = new Order();
        order.setOrderId(rs.getString("order_id"));
        order.setProductId(rs.getInt("product_id"));
        order.setProductName(rs.getString("product_name"));
        order.setProductPrice(rs.getBigDecimal("product_price"));
        order.setCategory(rs.getString("category"));
        order.setQuantity(rs.getInt("quantity"));
        order.setTotalAmount(rs.getBigDecimal("total_amount"));
        order.setOrderDate(rs.getTimestamp("order_date"));
        order.setStatus(rs.getString("status"));
        return order;
    }
}
