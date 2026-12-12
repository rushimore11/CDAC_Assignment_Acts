<%@ page import="java.util.Map, org.bits.web.beans.ProductBean, org.bits.web.dao.ShoppingDAOImpl" language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Shopping Cart</title>
</head>
<body>
<%
    String user = (String) session.getAttribute("userName");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    @SuppressWarnings("unchecked")
    Map<Integer, Integer> cart = (Map<Integer, Integer>) session.getAttribute("cart");
    ShoppingDAOImpl dao = new ShoppingDAOImpl(application);
    double total = 0.0;
%>
<p><a href="category.jsp">Continue Shopping</a> | <a href="Logout">Logout</a></p>
<h2>Your Cart (<%= user %>)</h2>
<% if (cart == null || cart.isEmpty()) { %>
    <p>Your cart is empty.</p>
<% } else { %>
    <table border="1" cellpadding="8">
        <tr>
            <th>Product</th>
            <th>Price</th>
            <th>Qty</th>
            <th>Subtotal</th>
            <th>Remove</th>
        </tr>
        <% for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {
               ProductBean p = dao.getProductById(entry.getKey());
               if (p != null) {
                   double sub = p.getPrice() * entry.getValue();
                   total += sub;
        %>
        <tr>
            <td><%= p.getProductName() %></td>
            <td>₹<%= p.getPrice() %></td>
            <td><%= entry.getValue() %></td>
            <td>₹<%= sub %></td>
            <td>
                <form action="Cart" method="post">
                    <input type="hidden" name="action" value="remove"/>
                    <input type="hidden" name="productId" value="<%= p.getProductId() %>"/>
                    <input type="submit" value="Remove"/>
                </form>
            </td>
        </tr>
        <%     }
           } %>
    </table>
    <h3>Total: ₹<%= total %></h3>
    <form action="Cart" method="post">
        <input type="hidden" name="action" value="checkout"/>
        <input type="submit" value="Place Order"/>
    </form>
<% } %>
</body>
</html>