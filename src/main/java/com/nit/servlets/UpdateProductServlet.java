package com.nit.servlets;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import com.nit.beans.ProductBean;
import com.nit.dao.UpdateProductDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/update")
public class UpdateProductServlet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession(false);
		System.out.println(session);
		if(session==null) {
			System.out.println("Session Expired");
			req.getRequestDispatcher("AdminLogin.html").forward(req, resp);
		}
		else {
			String code = req.getParameter("code");
			ArrayList<ProductBean> al=(ArrayList<ProductBean>) session.getAttribute("productList");
			ProductBean pb= null;
			Iterator<ProductBean> i=al.iterator();
			
			while(i.hasNext()) {
				pb=i.next();
				if(code.equals(pb.getCode())) {
					break;
				}
				
			}
			pb.setPrice(req.getParameter("price"));
			  pb.setQuantity(req.getParameter("quantity"));
			  
			  UpdateProductDAO dao = new UpdateProductDAO();
			  int rowCount = dao.updateProduct(pb);
			  if(rowCount>0)
			  {
				  req.setAttribute("data", "Product updated...");
				  req.getRequestDispatcher("UpdateProduct.jsp").forward(req, resp);
			  }
		}
	}
}
