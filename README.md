# 基于 Maven 的电商订单 Web 系统

课程实验项目：基于 Maven 的电商订单 Web 系统设计与实现。

## 技术栈

- Java Web（Servlet + JSP + JSTL）
- Maven 项目管理
- MySQL（已结账订单、商品信息）
- MongoDB（未结账订单）
- JDBC + MongoDB Java Driver

## 功能模块

1. **商品信息与订单数据存储**
   - 商品信息存储在 MySQL 的 `products` 表中
   - 已结账订单存储在 MySQL 的 `orders` 表中
   - 未结账订单以 BSON 文档形式存储在 MongoDB 的 `unsettled_orders` 集合中

2. **已结账订单分页显示**
   - 使用 MySQL `LIMIT` / `OFFSET` 实现分页
   - JSP + JSTL 渲染分页导航

3. **未结账订单条件查询**
   - 支持按商品名称模糊查询（`$regex`）
   - 支持按最低价格筛选（`$gte`）
   - MongoDB 聚合管道实现分页与排序

4. **分类别汇总未结账商品金额**
   - MongoDB 聚合管道按类别分组统计
   - 计算每类总金额、订单数量及商品列表

## 项目结构

```
ecommerce-order/
├── pom.xml                    # Maven 配置文件
├── 数据库初始化脚本.sql        # MySQL 数据库与示例数据
├── 实验报告-题目7.docx         # 实验报告
├── src/
│   └── main/
│       ├── java/com/ecommerce/
│       │   ├── dao/           # 数据访问层
│       │   ├── model/         # 实体类
│       │   ├── servlet/       # Servlet 控制器
│       │   └── util/          # 数据库工具类
│       └── webapp/            # JSP 页面与 Web 配置
└── target/                    # 编译输出
```

## 运行方式

1. 启动 MySQL 和 MongoDB 服务。
2. 在 MySQL 中执行 `数据库初始化脚本.sql`。
3. 确认 MongoDB 连接配置（默认连接本地 `ecommerce` 数据库），应用启动时会自动初始化示例数据。
4. 使用 Maven 编译打包：
   ```bash
   mvn clean package
   ```
5. 部署生成的 WAR 包到 Tomcat，或直接运行：
   ```bash
   mvn tomcat7:run
   ```
6. 访问 http://localhost:8080/ecommerce

## 作者

3124003105 吴桐
