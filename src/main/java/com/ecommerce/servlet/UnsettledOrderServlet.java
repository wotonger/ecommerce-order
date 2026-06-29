package com.ecommerce.servlet;

import com.ecommerce.dao.MongoOrderDao;
import com.ecommerce.model.Order;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

/**
 * 未结账订单查询Servlet
 * 功能：根据用户输入的商品名称和最低价格查询MongoDB中未结账订单
 * 并以表格形式分页（每页10条记录）显示在Web页面中
 */
public class UnsettledOrderServlet extends HttpServlet {

    private static final int PAGE_SIZE = 10;
    private MongoOrderDao mongoOrderDao;

    @Override
    public void init() throws ServletException {
        mongoOrderDao = new MongoOrderDao();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        // 从请求参数获取查询条件
        String productName = request.getParameter("productName");
        String priceStr = request.getParameter("minPrice");

        try {
            // 获取当前页码
            int page = 1;
            String pageParam = request.getParameter("page");
            if (pageParam != null && !pageParam.isEmpty()) {
                page = Integer.parseInt(pageParam);
            }

            // 解析最低价格
            BigDecimal minPrice = null;
            if (priceStr != null && !priceStr.trim().isEmpty()) {
                minPrice = new BigDecimal(priceStr.trim());
            }

            // 查询MongoDB中的未结账订单
            List<Order> orders = mongoOrderDao.queryUnsettledOrders(
                productName, minPrice, page, PAGE_SIZE);
            long totalCount = mongoOrderDao.countUnsettledOrders(productName, minPrice);
            int totalPages = (int) Math.ceil((double) totalCount / PAGE_SIZE);

            // 设置请求属性
            request.setAttribute("orders", orders);
            request.setAttribute("currentPage", page);
            request.setAttribute("totalPages", totalPages);
            request.setAttribute("totalCount", totalCount);
            // 保留查询条件用于回显和翻页
            request.setAttribute("productName", productName);
            request.setAttribute("minPrice", priceStr);

            // 转发到结果页面
            request.getRequestDispatcher("/unsettled_result.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "查询未结账订单失败: " + e.getMessage());
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }
}
