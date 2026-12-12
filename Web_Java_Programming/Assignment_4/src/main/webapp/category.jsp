<%@ page import="java.util.List, org.bits.web.beans.CategoryBean, org.bits.web.dao.ShoppingDAOImpl" language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Categories</title>
</head>
<body>
<%
    String user = (String) session.getAttribute("userName");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    ShoppingDAOImpl dao = new ShoppingDAOImpl(application);
    List<CategoryBean> categories = dao.getAllCategories();
%>
<p>Welcome, <strong><%= user %></strong> | <a href="cart.jsp">View Cart</a> | <a href="Logout">Logout</a></p>
<h2>Categories</h2>
<table border="1" cellpadding="8">
    <tr>
        <th>Category</th>
        <th>Description</th>
        <th>Image</th>
        <th>Action</th>
    </tr>
    <% for (CategoryBean c : categories) { %>
    <tr>
        <td><%= c.getCategoryName() %></td>
        <td><%= c.getDescription() %></td>
        <td><img src="Images/<%= c.getImageName() %>" height="60" width="60" alt="<%= c.getCategoryName() %>"/></td>
        <td><a href="products.jsp?categoryId=<%= c.getCategoryId() %>">Browse Products</a></td>
    </tr>
    <% } %>
</table>
</body>
</html>