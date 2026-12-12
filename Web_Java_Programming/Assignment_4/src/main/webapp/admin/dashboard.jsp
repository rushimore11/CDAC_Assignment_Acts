<%@ page import="java.util.List, org.bits.web.beans.UserBean, org.bits.web.dao.UserDAOImpl" language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>
</head>
<body>
<h2>Admin Dashboard - <%= session.getAttribute("userName") %></h2>
<p>
    <a href="categories.jsp">Manage Categories</a> |
    <a href="products.jsp">Manage Products</a> |
    <a href="<%= request.getContextPath() %>/Logout">Logout</a>
</p>

<h3>Test StandardFilter (Enter "Idiot" to trigger block)</h3>
<form action="dashboard.jsp" method="get">
    <input type="text" name="data" placeholder="Enter test text"/>
    <input type="submit" value="Check Filter"/>
</form>

<h3>Registered Users</h3>
<table border="1" cellpadding="8">
    <tr><th>User Name</th><th>Name</th><th>Email</th><th>Role</th></tr>
    <%
        UserDAOImpl userDAO = new UserDAOImpl(application);
        List<UserBean> users = userDAO.getAllUsers();
        for (UserBean u : users) {
    %>
    <tr>
        <td><%= u.getUserName() %></td>
        <td><%= u.getName() %></td>
        <td><%= u.getEmail() %></td>
        <td><%= u.getRole() %></td>
    </tr>
    <% } %>
</table>
</body>
</html>