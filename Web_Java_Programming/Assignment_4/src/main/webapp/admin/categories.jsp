<%@ page import="java.util.List, org.bits.web.beans.CategoryBean, org.bits.web.dao.ShoppingDAOImpl" language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin - Categories</title>
</head>
<body>
<h2>Manage Categories</h2>
<p><a href="dashboard.jsp">Dashboard</a> | <a href="products.jsp">Manage Products</a></p>

<form action="Manage" method="post">
    <input type="hidden" name="action" value="addCategory"/>
    Name: <input type="text" name="categoryName" required/>
    Description: <input type="text" name="description" required/>
    Image Name: <input type="text" name="imageName" value="default.jpg" required/>
    <input type="submit" value="Add Category"/>
</form>
<br/>
<table border="1" cellpadding="8">
    <tr><th>ID</th><th>Name</th><th>Description</th><th>Action</th></tr>
    <%
        ShoppingDAOImpl dao = new ShoppingDAOImpl(application);
        for (CategoryBean c : dao.getAllCategories()) {
    %>
    <tr>
        <td><%= c.getCategoryId() %></td>
        <td><%= c.getCategoryName() %></td>
        <td><%= c.getDescription() %></td>
        <td>
            <form action="Manage" method="post" style="display:inline;">
                <input type="hidden" name="action" value="deleteCategory"/>
                <input type="hidden" name="categoryId" value="<%= c.getCategoryId() %>"/>
                <input type="submit" value="Delete"/>
            </form>
        </td>
    </tr>
    <% } %>
</table>
</body>
</html>