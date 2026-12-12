<%@ page import="java.util.List, org.bits.web.beans.ProductBean, org.bits.web.dao.ShoppingDAOImpl" language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Products</title>
</head>
<body>
<%
    String user = (String) session.getAttribute("userName");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    int categoryId = Integer.parseInt(request.getParameter("categoryId"));
    ShoppingDAOImpl dao = new ShoppingDAOImpl(application);
    List<ProductBean> products = dao.getProductsByCategory(categoryId);
%>
<p><a href="category.jsp">Categories</a> | <a href="cart.jsp">View Cart</a> | <a href="Logout">Logout</a></p>
<h2>Products</h2>
<table border="1" cellpadding="8">
    <tr>
        <th>Product</th>
        <th>Price (INR)</th>
        <th>In Stock</th>
        <th>Image</th>
        <th>Add to Cart</th>
    </tr>
    <% for (ProductBean p : products) { %>
    <tr>
        <td><%= p.getProductName() %></td>
        <td>₹<%= p.getPrice() %></td>
        <td><%= p.getStock() %></td>
        <td><img src="Images/<%= p.getImageName() %>" height="60" width="60" alt="<%= p.getProductName() %>"/></td>
        <td>
            <form action="Cart" method="post">
                <input type="hidden" name="action" value="add"/>
                <input type="hidden" name="productId" value="<%= p.getProductId() %>"/>
                Qty: <input type="number" name="qty" value="1" min="1" max="<%= Math.max(1, p.getStock()) %>"/>
                <input type="submit" value="Add" <%= p.getStock() <= 0 ? "disabled" : "" %>/>
            </form>
        </td>
    </tr>
    <% } %>
</table>
</body>
</html>