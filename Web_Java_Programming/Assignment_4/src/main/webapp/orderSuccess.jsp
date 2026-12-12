<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order Placed</title>
</head>
<body>
<h2>Thank you, <%= session.getAttribute("userName") %>! Your order has been placed.</h2>
<a href="category.jsp">Back to Categories</a> | <a href="Logout">Logout</a>
</body>
</html>