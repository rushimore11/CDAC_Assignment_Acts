package org.bits.web;


import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.bits.web.beans.Product;
import org.bits.web.cart.Cart;
import org.bits.web.cart.ShoppingCart;

public class AddCart extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userName") == null) {
            response.sendRedirect("login.html");
            return;
        }

        Cart objCart = (Cart) session.getAttribute("cart");
        if (objCart == null) {
            objCart = new ShoppingCart();
            session.setAttribute("cart", objCart);
        }

        int categoryId = Integer.parseInt(request.getParameter("categoryId"));
        int productId = Integer.parseInt(request.getParameter("productId"));
        String productName = request.getParameter("productName");
        double productPrice = Double.parseDouble(request.getParameter("productPrice"));
        String productImageUrl = request.getParameter("productImageUrl");

        Product product = new Product(categoryId, productId, productName, "", productPrice, productImageUrl);
        objCart.addProduct(product);

        response.sendRedirect("ListCart");
    }
}
