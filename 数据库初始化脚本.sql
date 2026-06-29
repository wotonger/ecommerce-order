-- ============================================
-- 电商订单管理系统 - MySQL数据库初始化脚本
-- 适用于MySQL 5.7+ / 8.0+
-- ============================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS ecommerce
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_unicode_ci;

USE ecommerce;

-- 创建商品信息表
DROP TABLE IF EXISTS orders;
DROP TABLE IF EXISTS products;

CREATE TABLE products (
    id INT AUTO_INCREMENT PRIMARY KEY COMMENT '商品ID',
    name VARCHAR(200) NOT NULL COMMENT '商品名称',
    price DECIMAL(10,2) NOT NULL COMMENT '商品价格',
    category VARCHAR(100) NOT NULL COMMENT '商品类别'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品信息表';

-- 创建订单表（已结账订单存储在此）
CREATE TABLE orders (
    order_id VARCHAR(50) PRIMARY KEY COMMENT '订单ID',
    product_id INT NOT NULL COMMENT '商品ID',
    quantity INT NOT NULL DEFAULT 1 COMMENT '商品数量',
    total_amount DECIMAL(12,2) NOT NULL COMMENT '订单总金额',
    order_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '订单日期',
    status VARCHAR(20) NOT NULL DEFAULT '未结账' COMMENT '订单状态：已结账/未结账',
    FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单信息表';

-- 插入示例商品数据
INSERT INTO products (name, price, category) VALUES
('笔记本电脑', 8000.00, '电子产品'),
('机械键盘', 599.00, '电子产品'),
('无线鼠标', 199.00, '电子产品'),
('Python编程书籍', 89.00, '图书'),
('NoSQL数据库实战', 69.00, '图书'),
('运动跑鞋', 899.00, '运动户外'),
('瑜伽垫', 129.00, '运动户外'),
('速干T恤', 159.00, '服装'),
('休闲牛仔裤', 399.00, '服装'),
('智能手机', 4999.00, '电子产品'),
('蓝牙耳机', 459.00, '电子产品'),
('Java核心技术', 99.00, '图书'),
('羽毛球拍', 259.00, '运动户外'),
('运动水壶', 79.00, '运动户外'),
('冬季羽绒服', 1299.00, '服装');

-- 插入示例已结账订单数据
INSERT INTO orders (order_id, product_id, quantity, total_amount, order_date, status) VALUES
('ORD20260601001', 1, 1, 8000.00, '2026-06-01 10:30:00', '已结账'),
('ORD20260601002', 2, 2, 1198.00, '2026-06-01 14:20:00', '已结账'),
('ORD20260602001', 4, 3, 267.00, '2026-06-02 09:15:00', '已结账'),
('ORD20260603001', 6, 1, 899.00, '2026-06-03 16:45:00', '已结账'),
('ORD20260604001', 8, 2, 318.00, '2026-06-04 11:00:00', '已结账'),
('ORD20260605001', 10, 1, 4999.00, '2026-06-05 08:30:00', '已结账'),
('ORD20260606001', 3, 5, 995.00, '2026-06-06 13:20:00', '已结账'),
('ORD20260607001', 5, 2, 138.00, '2026-06-07 10:00:00', '已结账'),
('ORD20260608001', 7, 3, 387.00, '2026-06-08 15:30:00', '已结账'),
('ORD20260609001', 9, 1, 399.00, '2026-06-09 12:00:00', '已结账'),
('ORD20260610001', 11, 2, 918.00, '2026-06-10 09:45:00', '已结账'),
('ORD20260611001', 12, 1, 99.00, '2026-06-11 14:00:00', '已结账'),
('ORD20260612001', 13, 2, 518.00, '2026-06-12 11:30:00', '已结账'),
('ORD20260613001', 14, 3, 237.00, '2026-06-13 16:00:00', '已结账'),
('ORD20260614001', 15, 1, 1299.00, '2026-06-14 10:15:00', '已结账');
