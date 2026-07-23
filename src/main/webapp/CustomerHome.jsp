<%@page import="com.nit.beans.CustomerBean"%>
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
					CustomerBean cb=(CustomerBean)session.getAttribute("cbean");
				
				out.println("Welcome !!!  "+cb.getFname());
				
		
		%>
		<a href="view2">View Products</a>
		<a href="logout">Logout</a>
</h1>


</body>
</html>