<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>New User Registration</title>
</head>
<body>
<h2>New User Registration</h2>
<% if ("1".equals(request.getParameter("error"))) { %>
    <p style="color:red;">Could not register user. Username may already exist.</p>
<% } %>
<form action="reviewuser.jsp" method="post">
    User Name: <input type="text" name="userName" required/><br/><br/>
    Password: <input type="password" name="password" required/><br/><br/>
    Name: <input type="text" name="name" required/><br/><br/>
    Email: <input type="email" name="email" required/><br/><br/>
    <input type="submit" value="Review Details"/>
</form>
</body>
</html>