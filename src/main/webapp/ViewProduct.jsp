<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Iterator"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<%@ page import="java.util.ArrayList" %>
<%@ page import="com.nit.beans.ProductBean" %>
</head>
<body>

		<h1>
		
		<%
		ArrayList<ProductBean> al=(ArrayList<ProductBean>)session.getAttribute("productList");
						
		if(al.size()==0){
			out.println("product data does not available.");
		}
		else{
					Iterator<ProductBean> itr=	al.iterator();
					out.println("ID  NAme  Company    Price    Quantity"+"<br>");
					while(itr.hasNext()){
						ProductBean p= itr.next();
						out.println(p.getCode()+" "+p.getName()+"      "+p.getCompany()+" "+p.getPrice()+" "+p.getQuantity()+" "
							+"<a href=edit?code="+p.getCode()+">Edit</a>"+" "+"<a href=delete?code="+p.getCode()+">Delete</a>"+"<br>"
								);
					}
		}
		
		
		
		%>
		
		<a href="logout">Logout</a>
		</h1>

</body>
</html>