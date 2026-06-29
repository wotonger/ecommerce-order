<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>未结账订单查询</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: "Microsoft YaHei", sans-serif; background: #f0f2f5; display: flex; justify-content: center; align-items: center; min-height: 100vh; padding: 20px; }
        .container { background: white; border-radius: 12px; box-shadow: 0 2px 12px rgba(0,0,0,0.1); padding: 40px; max-width: 500px; width: 100%; }
        h1 { color: #333; font-size: 22px; margin-bottom: 25px; text-align: center; }
        .form-group { margin-bottom: 20px; }
        label { display: block; margin-bottom: 6px; color: #555; font-weight: 500; font-size: 14px; }
        input[type="text"], input[type="number"] {
            width: 100%; padding: 10px 14px; border: 1px solid #ddd; border-radius: 8px;
            font-size: 15px; transition: border-color 0.3s; outline: none;
        }
        input:focus { border-color: #667eea; box-shadow: 0 0 0 3px rgba(102,126,234,0.15); }
        .btn { width: 100%; padding: 12px; background: #667eea; color: white; border: none; border-radius: 8px; font-size: 16px; cursor: pointer; transition: background 0.3s; margin-top: 10px; }
        .btn:hover { background: #5a6fd6; }
        .hint { color: #999; font-size: 12px; margin-top: 4px; }
        .back-link { display: inline-block; margin-bottom: 15px; color: #667eea; text-decoration: none; font-size: 14px; }
        .info-note { background: #fff3cd; padding: 12px; border-radius: 8px; color: #856404; font-size: 13px; margin-top: 20px; }
    </style>
</head>
<body>
    <div class="container">
        <a href="index.jsp" class="back-link">← 返回首页</a>
        <h1>🔍 未结账订单查询</h1>
        <form action="unsettledOrders" method="get">
            <div class="form-group">
                <label for="productName">商品名称：</label>
                <input type="text" id="productName" name="productName"
                       placeholder="例如：笔记本电脑（支持模糊匹配）">
                <div class="hint">留空表示不限制商品名称</div>
            </div>
            <div class="form-group">
                <label for="minPrice">商品最低价格（元）：</label>
                <input type="number" id="minPrice" name="minPrice"
                       placeholder="例如：1000" step="0.01" min="0">
                <div class="hint">查询价格大于等于此金额的未结账订单</div>
            </div>
            <button type="submit" class="btn">查 询</button>
        </form>
        <div class="info-note">
            💡 <strong>说明：</strong>未结账订单数据存储在MongoDB中。系统将在MongoDB中查询未结账订单，条件为商品名称包含输入内容且商品价格大于等于输入的最低价格。
        </div>
    </div>
</body>
</html>
