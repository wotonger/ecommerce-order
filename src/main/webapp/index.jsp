<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>简易电商订单管理系统</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body {
            font-family: "Microsoft YaHei", "微软雅黑", sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }
        .container {
            background: white;
            border-radius: 16px;
            box-shadow: 0 20px 60px rgba(0,0,0,0.3);
            padding: 40px;
            max-width: 700px;
            width: 90%;
        }
        h1 {
            text-align: center;
            color: #333;
            margin-bottom: 10px;
            font-size: 28px;
        }
        .subtitle {
            text-align: center;
            color: #888;
            margin-bottom: 30px;
            font-size: 14px;
        }
        .nav-list {
            list-style: none;
        }
        .nav-list li {
            margin-bottom: 12px;
        }
        .nav-list a {
            display: block;
            padding: 16px 24px;
            background: #f8f9fa;
            border-radius: 10px;
            text-decoration: none;
            color: #333;
            font-size: 16px;
            transition: all 0.3s ease;
            border-left: 4px solid transparent;
        }
        .nav-list a:hover {
            background: #e8f0fe;
            border-left-color: #667eea;
            transform: translateX(5px);
            box-shadow: 0 4px 15px rgba(102,126,234,0.2);
        }
        .nav-list .func-name {
            font-weight: bold;
            font-size: 18px;
            color: #444;
        }
        .nav-list .func-desc {
            font-size: 13px;
            color: #999;
            margin-top: 4px;
        }
        .footer {
            text-align: center;
            margin-top: 30px;
            color: #bbb;
            font-size: 12px;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>🛒 简易电商订单管理系统</h1>
        <p class="subtitle">NoSQL数据库课程实验 — 基于MySQL + MongoDB的混合存储架构</p>
        <ul class="nav-list">
            <li>
                <a href="settledOrders">
                    <div class="func-name">📋 功能一：已结账订单查询</div>
                    <div class="func-desc">以表格形式分页显示已结账订单信息（商品名称、数量、价格）</div>
                </a>
            </li>
            <li>
                <a href="unsettled_query.jsp">
                    <div class="func-name">🔍 功能二：未结账订单查询</div>
                    <div class="func-desc">输入商品名称和最低价格，查询MongoDB中未结账订单信息</div>
                </a>
            </li>
            <li>
                <a href="categorySummary">
                    <div class="func-name">📊 功能三：分类别汇总</div>
                    <div class="func-desc">按商品类别汇总未结账订单的商品金额（金额=价格×数量）</div>
                </a>
            </li>
        </ul>
        <p class="footer">3124003105 吴桐 | NoSQL数据库期末试题七</p>
    </div>
</body>
</html>
