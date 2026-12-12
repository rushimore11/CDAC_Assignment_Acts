<%@ page import="java.util.List, org.bits.web.beans.CategoryBean, org.bits.web.beans.ProductBean, org.bits.web.dao.ShoppingDAOImpl" language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin - Products</title>
</head>
<body>
<h2>Manage Products</h2>
<p><a href="dashboard.jsp">Dashboard</a> | <a href="categories.jsp">Manage Categories</a></p>
<%
    ShoppingDAOImpl dao = new ShoppingDAOImpl(application);
    List<CategoryBean> cats = dao.getAllCategories();
%>
<form action="Manage" method="post">
    <input type="hidden" name="action" value="addProduct"/>
    Category:
    <select name="categoryId">
        <% for (CategoryBean c : cats) { %>
            <option value="<%= c.getCategoryId() %>"><%= c.getCategoryName() %></option>
        <% } %>
    </select>
    Name: <input type="text" name="productName" required/>
    Price: <input type="number" step="0.01" name="price" required/>
    Stock: <input type="number" name="stock" value="10" required/>
    Image: <input type="text" name="imageName" value="item.jpg" required/>
    <input type="submit" value="Add Product"/>
</form>
<br/>
<table border="1" cellpadding="8">
    <tr><th>ID</th><th>Product</th><th>Price</th><th>Stock</th><th>Action</th></tr>
    <%
        for (CategoryBean c : cats) {
            for (ProductBean p : dao.getProductsByCategory(c.getCategoryId())) {
    %>
    <tr>
        <td><%= p.getProductId() %></td>
        <td><%= p.getProductName() %></td>
        <td>₹<%= p.getPrice() %></td>
        <td><%= p.getStock() %></td>
        <td>
            <form action="Manage" method="post" style="display:inline;">
                <input type="hidden" name="action" value="deleteProduct"/>
                <input type="hidden" name="productId" value="<%= p.getProductId() %>"/>
                <input type="submit" value="Delete"/>
            </form>
        </td>
    </tr>
    <%     }
        } %>
</table>
</body>
</html>