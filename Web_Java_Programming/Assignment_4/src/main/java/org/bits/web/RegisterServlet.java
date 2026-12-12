package org.bits.web;

import java.io.IOException;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.bits.web.beans.UserBean;
import org.bits.web.dao.UserDAO;
import org.bits.web.dao.UserDAOImpl;

@WebServlet("/Register")
public class RegisterServlet extends HttpServlet {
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
        HttpSession session = request.getSession(false);
        UserBean objUser = (session != null) ? (UserBean) session.getAttribute("objuser") : null;

        if (objUser == null || objUser.getUserName() == null || objUser.getPassword() == null) {
            response.sendRedirect(request.getContextPath() + "/newuser.jsp");
            return;
        }

        boolean created = userDAO.createNewUser(
                objUser.getUserName(),
                objUser.getPassword(),
                objUser.getName(),
                objUser.getEmail()
        );

        if (created) {
            session.removeAttribute("objuser");
            response.sendRedirect(request.getContextPath() + "/login.jsp?registered=1");
        } else {
            response.sendRedirect(request.getContextPath() + "/newuser.jsp?error=1");
        }
    }
}