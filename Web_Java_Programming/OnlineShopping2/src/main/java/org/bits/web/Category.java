package org.bits.web;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class Category extends HttpServlet {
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

        out.println("<html><body>");
        out.println("<h2>Welcome, " + session.getAttribute("userName") + " | <a href='ListCart'>View Cart</a> | <a href='Logout'>Logout</a></h2>");
        out.println("<table border='1' cellpadding='10'><tr><th>Name</th><th>Description</th><th>Image</th></tr>");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/onlineshop", "root", "root");
                 Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery("SELECT * FROM category")) {
                while (rs.next()) {
                	 System.out.println("Featched from database sucessfully............");
                    int catId = rs.getInt("categoryId");
                    System.out.println("............"+catId);
                    String catName = rs.getString("categoryName");
                    out.println("<tr>");
                    out.println("<td><a href='Products?categoryId=" + catId + "'>" + catName + "</a></td>");
                    out.println("<td>" + rs.getString("categoryDescription") + "</td>");
                    String imgUrl =  rs.getString("categoryImageUrl");
                    System.out.println("............"+imgUrl);
                    out.println("<td><img src='"+imgUrl+"'width='80' height='80'/></td>");
                    out.println("</tr>");
                }
            }
        } catch (Exception e) {
            e.printStackTrace(out);
        }
        out.println("</table></body></html>");
    }
}
