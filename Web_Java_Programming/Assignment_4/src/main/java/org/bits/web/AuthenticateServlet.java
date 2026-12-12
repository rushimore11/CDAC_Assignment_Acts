package org.bits.web;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.bits.web.dao.UserDAO;
import org.bits.web.dao.UserDAOImpl;

@WebServlet("/Authenticate")
public class AuthenticateServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserDAO userDAO;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        userDAO = new UserDAOImpl(getServletContext());
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String userName = request.getParameter("userName");
        String password = request.getParameter("password");
        PrintWriter out = response.getWriter();

        if (userName == null || password == null || userName.isBlank() || password.isBlank()) {
            out.println("<font color='red'>Authentication failed: missing credentials</font>");
            RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
            rd.include(request, response);
            return;
        }

        if (userDAO.validateUser(userName, password)) {
            String role = userDAO.getUserRole(userName);
            HttpSession session = request.getSession();
            session.setAttribute("userName", userName);
            session.setAttribute("role", role);

            if ("ADMIN".equalsIgnoreCase(role)) {
                response.sendRedirect(request.getContextPath() + "/admin/dashboard.jsp");
            } else {
                response.sendRedirect(request.getContextPath() + "/category.jsp");
            }
        } else {
            out.println("<font color='red'>Authentication failed</font>");
            RequestDispatcher dispatcher = request.getRequestDispatcher("login.jsp");
            dispatcher.include(request, response);
        }
    }
}