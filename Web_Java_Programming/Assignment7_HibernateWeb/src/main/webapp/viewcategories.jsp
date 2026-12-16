<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.Set" %>
<%@ page import="java.util.List" %>
<%@ page import="org.bits.assignment7.dao.CategoryDAO" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Categories & Products</title>
</head>
<body>
    <h2>Category List</h2>
    <a href="addproduct.jsp">Add New Product</a><br/><br/>
    <table border="1">
        <tr>
            <th>Category Name</th>
            <th>Category Description</th>
            <th>Products</th>
        </tr>
         resultCategory = categoryDao.getAllCategories();
            for (org.bits.assignment7.entity.Category objCategory : resultCategory) {
        %>
        <tr>
            <td><%= objCategory.getCategoryName() %></td>
            <td><%= objCategory.getCategoryDescription() %></td>
            <td>
                <table border="1">
                     allProducts = objCategory.getProducts();
                        if (allProducts != null) {
                            for (org.bits.assignment7.entity.Product objProduct : allProducts) {
                    %>
                    <tr>
                        <td><%= objProduct.getProductName() %></td>
                        <td><%= objProduct.getProductDescription() %></td>
                    </tr>
                    <%
                            }
                        }
                    %>
                </table>
            </td>
        </tr>
        <%
            }
        %>
    </table>
</body>
</html>
