package com.nit.servlets;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import com.nit.beans.ProductBean;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/edit")
public class EditProductServlet extends HttpServlet{
		@Override
		protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
			HttpSession session = req.getSession(false);
			System.out.println(session);
			if(session==null) {
				System.out.println("Session Expired");
				req.getRequestDispatcher("AdminLogin.html").forward(req, resp);
			}
			else {
				String code= req.getParameter("code");
				ArrayList<ProductBean> al=(ArrayList<ProductBean>) session.getAttribute("productList");
				ProductBean pb= null;
				Iterator<ProductBean> i=al.iterator();
				
				while(i.hasNext()) {
					pb=i.next();
					if(code.equals(pb.getCode())) {
						break;
					}
					
				}
				req.setAttribute("pbean", pb);
				req.getRequestDispatcher("EditProduct.jsp").forward(req, resp);
			}
		}
}
