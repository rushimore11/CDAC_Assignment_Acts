package org.bits.web;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.bits.web.dao.ShoppingDAO;
import org.bits.web.dao.ShoppingDAOImpl;

@WebServlet("/Cart")
public class CartServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ShoppingDAO shoppingDAO;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        shoppingDAO = new ShoppingDAOImpl(getServletContext());
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Map<Integer, Integer> cart = (Map<Integer, Integer>) session.getAttribute("cart");
        if (cart == null) {
            cart = new LinkedHashMap<>();
            session.setAttribute("cart", cart);
        }

        String action = request.getParameter("action");
        if ("add".equals(action)) {
            int productId = Integer.parseInt(request.getParameter("productId"));
            int qty = Integer.parseInt(request.getParameter("qty"));
            cart.put(productId, cart.getOrDefault(productId, 0) + qty);
            response.sendRedirect(request.getContextPath() + "/cart.jsp");
        } else if ("remove".equals(action)) {
            int productId = Integer.parseInt(request.getParameter("productId"));
            cart.remove(productId);
            response.sendRedirect(request.getContextPath() + "/cart.jsp");
        } else if ("checkout".equals(action)) {
            for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {
                shoppingDAO.reduceStock(entry.getKey(), entry.getValue());
            }
            session.setAttribute("lastOrderCart", new LinkedHashMap<>(cart));
            cart.clear();
            response.sendRedirect(request.getContextPath() + "/orderSuccess.jsp");
        } else {
            response.sendRedirect(request.getContextPath() + "/category.jsp");
        }
    }
}