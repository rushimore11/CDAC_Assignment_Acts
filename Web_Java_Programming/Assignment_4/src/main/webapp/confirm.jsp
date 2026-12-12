<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Confirm Registration</title>
</head>
<body>
<jsp:useBean id="objuser" class="org.bits.web.beans.UserBean" scope="session"/>
<h2>Confirm Registration</h2>
<p>User Name: <jsp:getProperty name="objuser" property="userName"/></p>
<p>Name: <jsp:getProperty name="objuser" property="name"/></p>
<p>Email: <jsp:getProperty name="objuser" property="email"/></p>

<form action="Register" method="post">
    <input type="submit" value="Complete Registration"/>
</form>
<br/>
<a href="newuser.jsp">Edit Details</a>
</body>
</html>