<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Review User Details</title>
</head>
<body>
<h2>Review Your Details</h2>
<jsp:useBean id="objuser" class="org.bits.web.beans.UserBean" scope="session"/>
<jsp:setProperty property="*" name="objuser"/>

<p><strong>User Name:</strong> <jsp:getProperty name="objuser" property="userName"/></p>
<p><strong>Name:</strong> <jsp:getProperty name="objuser" property="name"/></p>
<p><strong>Email:</strong> <jsp:getProperty name="objuser" property="email"/></p>

<a href="confirm.jsp">Confirm</a> | <a href="newuser.jsp">Cancel</a>
</body>
</html>