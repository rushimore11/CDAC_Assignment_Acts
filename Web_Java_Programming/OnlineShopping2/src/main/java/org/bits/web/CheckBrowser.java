package org.bits.web;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class CheckBrowser extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        String userAgent = request.getHeader("User-Agent");
        if (userAgent != null && (userAgent.contains("Chrome") || userAgent.contains("Firefox") || userAgent.contains("Edg"))) {
            response.sendRedirect("login.html");
        } else {
            out.println("<h3>Unsupported Browser. Please use Chrome, Firefox, or Edge.</h3>");
        }
    }
}
