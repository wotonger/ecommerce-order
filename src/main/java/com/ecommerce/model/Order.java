package com.ecommerce.model;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 订单实体类
 * 已结账订单存储在MySQL关系数据库中
 * 未结账订单存储在MongoDB中
 */
public class Order {
    private String orderId;         // 订单ID
    private int productId;          // 商品ID
    private String productName;     // 商品名称
    private BigDecimal productPrice;// 商品价格
    private String category;        // 商品类别
    private int quantity;           // 商品数量
    private BigDecimal totalAmount; // 总金额 (price * quantity)
    private Date orderDate;         // 订单日期
    private String status;          // 订单状态: "已结账" / "未结账"

    public Order() {}

    public Order(String orderId, int productId, String productName,
                 BigDecimal productPrice, String category, int quantity,
                 BigDecimal totalAmount, Date orderDate, String status) {
        this.orderId = orderId;
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.category = category;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
        this.orderDate = orderDate;
        this.status = status;
    }

    // Getters and Setters
    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public BigDecimal getProductPrice() { return productPrice; }
    public void setProductPrice(BigDecimal productPrice) { this.productPrice = productPrice; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    public Date getOrderDate() { return orderDate; }
    public void setOrderDate(Date orderDate) { this.orderDate = orderDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
