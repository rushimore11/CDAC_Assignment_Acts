<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Product</title>
</head>
<body>
    <h2>Enter Product Details</h2>
    <form action="reviewproduct.jsp" method="post">
        Category Id : <input type="text" name="categoryId"/><br/>
        Product Id : <input type="text" name="productId"/><br/>
        Product Name : <input type="text" name="productName"/><br/>
        Description : <input type="text" name="productDescription"/><br/>
        ImageURL : <input type="text" name="productImageUrl"/><br/>
        Price : <input type="text" name="productPrice"/><br/>
        <input type="submit" value="Review Product"/>
    </form>
</body>
</html>
