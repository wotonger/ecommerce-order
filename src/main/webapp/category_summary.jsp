<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>未结账订单分类汇总</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: "Microsoft YaHei", sans-serif; background: #f0f2f5; padding: 20px; }
        .container { max-width: 900px; margin: 0 auto; background: white; border-radius: 12px; box-shadow: 0 2px 12px rgba(0,0,0,0.1); padding: 30px; }
        h1 { color: #333; margin-bottom: 8px; font-size: 22px; }
        .info-bar { color: #888; font-size: 14px; margin-bottom: 20px; padding-bottom: 15px; border-bottom: 1px solid #eee; }
        table { width: 100%; border-collapse: collapse; margin-top: 15px; }
        th { background: #27ae60; color: white; padding: 12px 16px; text-align: left; font-weight: 500; }
        td { padding: 12px 16px; border-bottom: 1px solid #f0f0f0; }
        tr:hover td { background: #f0fff4; }
        .amount { color: #e74c3c; font-weight: bold; font-size: 16px; }
        .back-link { display: inline-block; margin-bottom: 15px; color: #667eea; text-decoration: none; font-size: 14px; }
        .no-data { text-align: center; padding: 60px; color: #999; }
        .highlight { background: #fffde7; }
        .category-tag {
            display: inline-block; padding: 4px 12px; border-radius: 20px;
            font-size: 13px; font-weight: bold; color: white;
        }
        .cat-电子产品 { background: #667eea; }
        .cat-图书 { background: #e17055; }
        .cat-运动户外 { background: #00b894; }
        .cat-服装 { background: #fdcb6e; color: #333; }
    </style>
</head>
<body>
    <div class="container">
        <a href="index.jsp" class="back-link">← 返回首页</a>
        <h1>📊 未结账订单 — 分类别商品金额汇总</h1>
        <div class="info-bar">
            统计说明：商品金额 = 商品价格 × 商品数量（仅统计未结账订单）
        </div>

        <c:choose>
            <c:when test="${not empty summaries}">
                <table>
                    <thead>
                        <tr>
                            <th>序号</th>
                            <th>商品类别</th>
                            <th>涉及商品</th>
                            <th>订单数量</th>
                            <th>类别总金额（元）</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:set var="grandTotal" value="0" />
                        <c:forEach items="${summaries}" var="summary" varStatus="status">
                            <tr <c:if test="${status.index == 0}">class="highlight"</c:if>>
                                <td>${status.index + 1}</td>
                                <td>
                                    <span class="category-tag cat-${summary._id}">${summary._id}</span>
                                </td>
                                <td>${summary.productList}</td>
                                <td>${summary.orderCount} 笔</td>
                                <td class="amount">¥${String.format("%.2f", summary.totalAmount)}</td>
                            </tr>
                            <c:set var="grandTotal" value="${grandTotal + summary.totalAmount}" />
                        </c:forEach>
                    </tbody>
                    <tfoot>
                        <tr style="background: #f8f9fa; font-weight: bold;">
                            <td colspan="4" style="text-align: right;">合计：</td>
                            <td class="amount">¥${String.format("%.2f", grandTotal)}</td>
                        </tr>
                    </tfoot>
                </table>
            </c:when>
            <c:otherwise>
                <div class="no-data">
                    <p style="font-size:48px;margin-bottom:15px;">📊</p>
                    <p>暂无未结账订单数据</p>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html>
