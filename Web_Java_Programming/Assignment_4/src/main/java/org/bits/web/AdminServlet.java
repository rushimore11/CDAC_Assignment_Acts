package org.bits.web;

import java.io.IOException;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.bits.web.dao.ShoppingDAO;
import org.bits.web.dao.ShoppingDAOImpl;

@WebServlet("/admin/Manage")
public class AdminServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ShoppingDAO shoppingDAO;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        shoppingDAO = new ShoppingDAOImpl(getServletContext());
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("addCategory".equals(action)) {
            String name = request.getParameter("categoryName");
            String desc = request.getParameter("description");
            String img = request.getParameter("imageName");
            shoppingDAO.addCategory(name, desc, img);
            response.sendRedirect(request.getContextPath() + "/admin/categories.jsp");
        } else if ("deleteCategory".equals(action)) {
            int catId = Integer.parseInt(request.getParameter("categoryId"));
            shoppingDAO.deleteCategory(catId);
            response.sendRedirect(request.getContextPath() + "/admin/categories.jsp");
        } else if ("addProduct".equals(action)) {
            int catId = Integer.parseInt(request.getParameter("categoryId"));
            String name = request.getParameter("productName");
            double price = Double.parseDouble(request.getParameter("price"));
            int stock = Integer.parseInt(request.getParameter("stock"));
            String img = request.getParameter("imageName");
            shoppingDAO.addProduct(catId, name, price, stock, img);
            response.sendRedirect(request.getContextPath() + "/admin/products.jsp");
        } else if ("deleteProduct".equals(action)) {
            int prodId = Integer.parseInt(request.getParameter("productId"));
            shoppingDAO.deleteProduct(prodId);
            response.sendRedirect(request.getContextPath() + "/admin/products.jsp");
        } else {
            response.sendRedirect(request.getContextPath() + "/admin/dashboard.jsp");
        }
    }
}