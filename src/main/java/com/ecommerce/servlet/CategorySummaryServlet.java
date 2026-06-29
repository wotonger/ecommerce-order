package com.ecommerce.servlet;

import com.ecommerce.dao.MongoOrderDao;
import org.bson.Document;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 分类别汇总Servlet
 * 功能：分类别汇总未结账的商品金额（商品金额=商品价格×商品数量）
 * 并以表格形式显示在Web页面中
 */
public class CategorySummaryServlet extends HttpServlet {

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

        try {
            // 从MongoDB获取分类汇总数据
            List<Document> summaries = mongoOrderDao.getCategoryAmountSummary();

            // 设置请求属性
            request.setAttribute("summaries", summaries);

            // 转发到JSP页面
            request.getRequestDispatcher("/category_summary.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "分类汇总查询失败: " + e.getMessage());
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }
}
