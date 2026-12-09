package org.bits.web;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Iterator;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.bits.web.beans.Product;
import org.bits.web.cart.Cart;

public class ListCart extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userName") == null) {
            response.sendRedirect("login.html");
            return;
        }

        Cart objCart = (Cart) session.getAttribute("cart");
        out.println("<html><body><h2>Your Shopping Cart</h2>");

        if (objCart == null || !objCart.listCart().hasNext()) {
            out.println("<p>Cart is empty.</p><a href='Category'>Continue Shopping</a>");
        } else {
            out.println("<table border='1' cellpadding='10'><tr><th>Product</th><th>Price</th></tr>");
            Iterator<Product> iter = objCart.listCart();
            while (iter.hasNext()) {
                Product p = iter.next();
                out.println("<td><img src='" + request.getContextPath() + "/Images/" + p.getProductImageUrl() + "' width='60' height='60'/></td>");

            }
            out.println("<tr><td><b>Total Amount</b></td><td><b>Rs. " + objCart.getTotalAmount() + "</b></td></tr>");
            out.println("</table><br/>");
            out.println("<a href='Category'>Continue Shopping</a> | ");
            out.println("<a href='payment.html'><button>Proceed to Payment</button></a>");
        }
        out.println("</body></html>");
    }
}
