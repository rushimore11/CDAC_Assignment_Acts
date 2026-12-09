package org.bits.web;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class Products extends HttpServlet {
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

        int categoryId = Integer.parseInt(request.getParameter("categoryId"));
        out.println("<html><body>");
        out.println("<h2>Products | <a href='Category'>Categories</a> | <a href='ListCart'>View Cart</a> | <a href='Logout'>Logout</a></h2>");
        out.println("<table border='1' cellpadding='10'><tr><th>Image</th><th>Name</th><th>Description</th><th>Price</th><th>Action</th></tr>");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/onlineshop", "root", "root");
                 PreparedStatement ps = con.prepareStatement("SELECT * FROM products WHERE categoryId=?")) {
                ps.setInt(1, categoryId);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    int pid = rs.getInt("productId");
                    String pname = rs.getString("productName");
                    String pdesc = rs.getString("productDescription");
                    double price = rs.getDouble("productPrice");
                    String img = rs.getString("productImageUrl");

                    out.println("<tr>");
                    out.println("<td><img src='" + img + "' width='80' height='80'/></td>");
                    out.println("<td>" + pname + "</td>");
                    out.println("<td>" + pdesc + "</td>");
                    out.println("<td>Rs. " + price + "</td>");
                    String ctx = request.getContextPath();
                    out.println("<td><img src='" + ctx + "/" + img + "' width='80' height='80'/></td>");
                    // ...
                    out.println("<td><a href='AddCart?categoryId=" + categoryId + "&productId=" + pid + "&productName=" + pname + "&productPrice=" + price + "&productImageUrl=" + img + "'><img src='" + ctx + "/Images/AddCart.jpg' width='90' height='30' alt='Add to Cart'/></a></td>");

                    out.println("</tr>");
                }
            }
        } catch (Exception e) {
            e.printStackTrace(out);
        }
        out.println("</table></body></html>");
    }
}
