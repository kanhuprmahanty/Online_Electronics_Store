<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.nit.beans.ProductBean"%>

<%
ProductBean pb = (ProductBean)request.getAttribute("pbean");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Buy Product</title>
</head>
<body>

<h2 align="center">Buy Product</h2>

<form action="buyProduct" method="post">

Product Code :
<input type="text" name="code" value="<%=pb.getCode()%>" readonly><br><br>

Product Name :
<input type="text" name="name" value="<%=pb.getName()%>" readonly><br><br>

Company :
<input type="text" name="company" value="<%=pb.getCompany()%>" readonly><br><br>

Price :
<input type="text" name="price" value="<%=pb.getPrice()%>" readonly><br><br>

Available Quantity :
<input type="text" name="qty" value="<%=pb.getQuantity()%>" readonly><br><br>

Required Quantity :
<input type="number" name="reqQty" min="1" required><br><br>

<input type="submit" value="Buy Now">

</form>

</body>
</html>