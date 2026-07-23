package com.nit.servlets;

import java.io.IOException;

import com.nit.beans.ProductBean;
import com.nit.dao.AddProductDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/addProduct")
public class AddProductServlet extends HttpServlet{
		@Override
		protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
			HttpSession session = req.getSession(false);
			
			if(session==null) {
				System.out.println("Session Expired");
				req.getRequestDispatcher("AdminLogin.html").forward(req, resp);
			}
			else {
				AddProductDAO ap= new AddProductDAO();
				
				ProductBean pb= new ProductBean();
				
				pb.setCode(req.getParameter("code"));
				pb.setName(req.getParameter("name"));
				pb.setCompany(req.getParameter("company"));
				pb.setPrice(req.getParameter("price"));
				pb.setQuantity(req.getParameter("quantity"));
				
				int rowCount = ap.addProduct(pb);
				
				if(rowCount>0) {
					req.setAttribute("msg", "Product Added Successfully");
					req.getRequestDispatcher("addProduct.jsp").forward(req, resp);
				}
				else {
					req.setAttribute("msg", "Data Insertion Failed");
					req.getRequestDispatcher("addProduct.jsp").forward(req, resp);
				}
				
			}
			
		}
}
