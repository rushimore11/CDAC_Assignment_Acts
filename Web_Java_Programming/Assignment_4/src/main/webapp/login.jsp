<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Online Shopping - Login</title>
</head>
<body>
<h1>Welcome to Online Shopping</h1>
<% if ("1".equals(request.getParameter("registered"))) { %>
    <p style="color:green;">Registration successful! Please log in.</p>
<% } %>
<form action="Authenticate" method="post">
    User Name: <input type="text" value="admin" name="userName" required/><br/><br/>
    Password: <input type="password" value="admin@1234" name="password" required/><br/><br/>
    <input type="submit" value="Login"/>
</form>
<br/>
<a href="newuser.jsp">New User? Register Here</a>
</body>
</html>