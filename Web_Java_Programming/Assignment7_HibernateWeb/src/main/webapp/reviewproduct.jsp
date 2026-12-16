<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Review Product</title>
</head>
<body>
    

    <h2>Review Details</h2>
    Category ID : <%= objProductId.getCategoryId() %><br/>
    Product ID : <%= objProductId.getProductId() %><br/>
    Product Name : <%= objProduct.getProductName() %><br/>
    Description : <%= objProduct.getProductDescription() %><br/>
    Price : <%= objProduct.getProductPrice() %><br/><br/>

    <a href="confirmproduct.jsp">Confirm</a>
</body>
</html>

