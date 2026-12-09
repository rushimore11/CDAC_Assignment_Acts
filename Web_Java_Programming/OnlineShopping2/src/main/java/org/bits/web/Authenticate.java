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

public class Authenticate extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        String userName = request.getParameter("userName");
        String password = request.getParameter("password");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/onlineshop", "root", "root");
                 PreparedStatement ps = con.prepareStatement("SELECT * FROM users WHERE username=? AND password=?")) {
                ps.setString(1, userName);
                ps.setString(2, password);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    HttpSession session = request.getSession(true);
                    session.setAttribute("userName", userName);
                    response.sendRedirect("Category");
                } else {
                    out.println("<h3 style='color:red;'>Invalid Username or Password</h3>");
                    out.println("<a href='login.html'>Try Again</a>");
                }
            }
        } catch (Exception e) {
            e.printStackTrace(out);
        }
    }
}
