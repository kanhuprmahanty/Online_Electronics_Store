<%@page import="com.nit.beans.AdminBean"%>
<%@page import="java.text.Normalizer.Form"%>
<%@page import="java.awt.im.InputContext"%>
<%@page import="com.nit.beans.ProductBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>
	<%
		AdminBean ab= (AdminBean) session.getAttribute("adminBean");
		System.out.println(ab);
		ProductBean pb=(ProductBean)	request.getAttribute("pbean");
		
		out.println("Hello !!!  "+ab.getFname()+" Please Edit "+"<br><br>");
	
		
	
	
	
	%>
	<form action="update"  method="post">
	
	Product Price : <input type="text" name="price" value="<%= pb.getPrice() %>"><br><br>
	Product Quantity : <input type="text" name="quantity" value="<%= pb.getQuantity() %>"><br><br>
	
	<input type="hidden" name="code" value="<%= pb.getCode() %>">
	<input type="submit" value="Update">
	
	
	</form>
	<a href="view1">View product</a>
	

</h1>


</body>
</html>