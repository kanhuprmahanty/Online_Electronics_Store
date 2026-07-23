<%@page import="com.nit.beans.AdminBean"%>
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
				String data= (String)request.getAttribute("data");
				out.println("Hello !!!"+ab.getFname()+"<br><br>");
				out.println(data+"<br><br>");
	
	
	%>
<a href="addProduct.html">Add Product</a>
	<a href="view1">View product</a>
	<a href="logout">Logout</a>
</h1>

</body>
</html>