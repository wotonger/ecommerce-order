<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>未结账订单查询结果</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: "Microsoft YaHei", sans-serif; background: #f0f2f5; padding: 20px; }
        .container { max-width: 1100px; margin: 0 auto; background: white; border-radius: 12px; box-shadow: 0 2px 12px rgba(0,0,0,0.1); padding: 30px; }
        h1 { color: #333; margin-bottom: 8px; font-size: 22px; }
        .query-info { background: #e8f0fe; padding: 12px 16px; border-radius: 8px; margin: 15px 0; font-size: 14px; color: #555; }
        .query-info strong { color: #667eea; }
        table { width: 100%; border-collapse: collapse; margin-top: 15px; }
        th { background: #e74c3c; color: white; padding: 12px 16px; text-align: left; font-weight: 500; }
        td { padding: 12px 16px; border-bottom: 1px solid #f0f0f0; }
        tr:hover td { background: #fff5f5; }
        .pagination { margin-top: 24px; text-align: center; }
        .pagination a, .pagination span { display: inline-block; padding: 8px 14px; margin: 0 3px; border-radius: 6px; text-decoration: none; color: #e74c3c; border: 1px solid #e0e0e0; font-size: 14px; }
        .pagination .current { background: #e74c3c; color: white; border-color: #e74c3c; }
        .pagination a:hover { background: #fff5f5; }
        .pagination .disabled { color: #ccc; }
        .back-link { display: inline-block; margin-bottom: 15px; color: #667eea; text-decoration: none; font-size: 14px; }
        .amount { color: #e74c3c; font-weight: bold; }
        .no-data { text-align: center; padding: 60px; color: #999; }
        .status-badge {
            display: inline-block; padding: 3px 10px; border-radius: 20px;
            font-size: 12px; font-weight: bold;
            background: #ffeaa7; color: #d63031;
        }
    </style>
</head>
<body>
    <div class="container">
        <a href="unsettled_query.jsp" class="back-link">← 返回查询页面</a>
        <h1>🔍 未结账订单查询结果</h1>

        <div class="query-info">
            查询条件：商品名称包含 <strong>"${empty productName ? '不限' : productName}"</strong>，
            商品价格 ≥ <strong>${empty minPrice ? '不限' : minPrice} 元</strong> |
            共 <strong>${totalCount}</strong> 条结果，
            第 <strong>${currentPage}/${totalPages}</strong> 页
        </div>

        <c:choose>
            <c:when test="${not empty orders}">
                <table>
                    <thead>
                        <tr>
                            <th>序号</th>
                            <th>订单编号</th>
                            <th>商品名称</th>
                            <th>商品价格（元）</th>
                            <th>数量</th>
                            <th>总金额（元）</th>
                            <th>商品类别</th>
                            <th>下单时间</th>
                            <th>状态</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${orders}" var="order" varStatus="status">
                            <tr>
                                <td>${status.index + 1 + (currentPage - 1) * 10}</td>
                                <td>${order.orderId}</td>
                                <td>${order.productName}</td>
                                <td>${order.productPrice}</td>
                                <td>${order.quantity}</td>
                                <td class="amount">¥${order.totalAmount}</td>
                                <td>${order.category}</td>
                                <td>${order.orderDate}</td>
                                <td><span class="status-badge">${order.status}</span></td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>

                <div class="pagination">
                    <c:if test="${currentPage > 1}">
                        <a href="unsettledOrders?page=1&productName=${productName}&minPrice=${minPrice}">首页</a>
                        <a href="unsettledOrders?page=${currentPage - 1}&productName=${productName}&minPrice=${minPrice}">上一页</a>
                    </c:if>
                    <c:if test="${currentPage == 1}">
                        <span class="disabled">首页</span>
                        <span class="disabled">上一页</span>
                    </c:if>

                    <c:forEach begin="1" end="${totalPages}" var="p">
                        <c:choose>
                            <c:when test="${p == currentPage}">
                                <span class="current">${p}</span>
                            </c:when>
                            <c:otherwise>
                                <a href="unsettledOrders?page=${p}&productName=${productName}&minPrice=${minPrice}">${p}</a>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>

                    <c:if test="${currentPage < totalPages}">
                        <a href="unsettledOrders?page=${currentPage + 1}&productName=${productName}&minPrice=${minPrice}">下一页</a>
                        <a href="unsettledOrders?page=${totalPages}&productName=${productName}&minPrice=${minPrice}">末页</a>
                    </c:if>
                    <c:if test="${currentPage == totalPages}">
                        <span class="disabled">下一页</span>
                        <span class="disabled">末页</span>
                    </c:if>
                </div>
            </c:when>
            <c:otherwise>
                <div class="no-data">
                    <p style="font-size:48px;margin-bottom:15px;">📭</p>
                    <p>未查询到符合条件的未结账订单</p>
                    <p style="font-size:12px;color:#ccc;margin-top:8px;">请调整查询条件后重新搜索</p>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html>
