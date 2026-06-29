<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>已结账订单列表</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: "Microsoft YaHei", sans-serif; background: #f0f2f5; padding: 20px; }
        .container { max-width: 1100px; margin: 0 auto; background: white; border-radius: 12px; box-shadow: 0 2px 12px rgba(0,0,0,0.1); padding: 30px; }
        h1 { color: #333; margin-bottom: 8px; font-size: 24px; }
        .info-bar { color: #888; font-size: 14px; margin-bottom: 20px; padding-bottom: 15px; border-bottom: 1px solid #eee; }
        .info-bar span { margin-right: 20px; }
        table { width: 100%; border-collapse: collapse; margin-top: 10px; }
        th { background: #667eea; color: white; padding: 12px 16px; text-align: left; font-weight: 500; }
        td { padding: 12px 16px; border-bottom: 1px solid #f0f0f0; }
        tr:hover td { background: #f8f9ff; }
        .pagination { margin-top: 24px; text-align: center; }
        .pagination a, .pagination span { display: inline-block; padding: 8px 14px; margin: 0 3px; border-radius: 6px; text-decoration: none; color: #667eea; border: 1px solid #e0e0e0; font-size: 14px; }
        .pagination .current { background: #667eea; color: white; border-color: #667eea; }
        .pagination a:hover { background: #e8f0fe; }
        .pagination .disabled { color: #ccc; }
        .back-link { display: inline-block; margin-bottom: 15px; color: #667eea; text-decoration: none; font-size: 14px; }
        .amount { color: #e74c3c; font-weight: bold; }
        .no-data { text-align: center; padding: 60px; color: #999; }
    </style>
</head>
<body>
    <div class="container">
        <a href="index.jsp" class="back-link">← 返回首页</a>
        <h1>📋 已结账订单列表</h1>
        <div class="info-bar">
            <span>共 <strong>${totalCount}</strong> 条记录</span>
            <span>第 <strong>${currentPage}/${totalPages}</strong> 页</span>
        </div>

        <c:choose>
            <c:when test="${not empty orders}">
                <table>
                    <thead>
                        <tr>
                            <th>序号</th>
                            <th>订单编号</th>
                            <th>商品名称</th>
                            <th>商品数量</th>
                            <th>商品价格（元）</th>
                            <th>订单总金额（元）</th>
                            <th>商品类别</th>
                            <th>下单时间</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${orders}" var="order" varStatus="status">
                            <tr>
                                <td>${status.index + 1 + (currentPage - 1) * 10}</td>
                                <td>${order.orderId}</td>
                                <td>${order.productName}</td>
                                <td>${order.quantity}</td>
                                <td>${order.productPrice}</td>
                                <td class="amount">¥${order.totalAmount}</td>
                                <td>${order.category}</td>
                                <td>${order.orderDate}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>

                <!-- 分页导航 -->
                <div class="pagination">
                    <c:if test="${currentPage > 1}">
                        <a href="settledOrders?page=1">首页</a>
                        <a href="settledOrders?page=${currentPage - 1}">上一页</a>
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
                                <a href="settledOrders?page=${p}">${p}</a>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>

                    <c:if test="${currentPage < totalPages}">
                        <a href="settledOrders?page=${currentPage + 1}">下一页</a>
                        <a href="settledOrders?page=${totalPages}">末页</a>
                    </c:if>
                    <c:if test="${currentPage == totalPages}">
                        <span class="disabled">下一页</span>
                        <span class="disabled">末页</span>
                    </c:if>
                </div>
            </c:when>
            <c:otherwise>
                <div class="no-data">暂无已结账订单数据</div>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html>
