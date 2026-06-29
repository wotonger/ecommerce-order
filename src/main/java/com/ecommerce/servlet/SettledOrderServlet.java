package com.ecommerce.servlet;

import com.ecommerce.dao.OrderDao;
import com.ecommerce.model.Order;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 已结账订单Servlet
 * 功能：以表格形式分页（每页10条记录）显示已结账订单信息
 * 显示每个商品的名称、商品数量、商品价格
 */
public class SettledOrderServlet extends HttpServlet {

    private static final int PAGE_SIZE = 10;
    private OrderDao orderDao;

    @Override
    public void init() throws ServletException {
        orderDao = new OrderDao();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 设置请求编码
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        try {
            // 获取当前页码，默认为第1页
            int page = 1;
            String pageParam = request.getParameter("page");
            if (pageParam != null && !pageParam.isEmpty()) {
                page = Integer.parseInt(pageParam);
            }

            // 查询已结账订单（分页）
            List<Order> orders = orderDao.getSettledOrdersByPage(page, PAGE_SIZE);
            int totalCount = orderDao.getSettledOrderCount();
            int totalPages = (int) Math.ceil((double) totalCount / PAGE_SIZE);

            // 设置请求属性
            request.setAttribute("orders", orders);
            request.setAttribute("currentPage", page);
            request.setAttribute("totalPages", totalPages);
            request.setAttribute("totalCount", totalCount);

            // 转发到JSP页面
            request.getRequestDispatcher("/settled_orders.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "查询已结账订单失败: " + e.getMessage());
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }
}
