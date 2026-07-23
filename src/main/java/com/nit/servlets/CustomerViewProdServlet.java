package com.nit.servlets;

import java.io.IOException;
import java.util.ArrayList;

import com.nit.beans.ProductBean;
import com.nit.dao.ViewProductDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/view2")
public class CustomerViewProdServlet extends HttpServlet{
		@Override
		protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
			HttpSession session = req.getSession(false);
			System.out.println(session);
			if(session==null) {
				System.out.println("Session Expired");
				req.getRequestDispatcher("CustomerLogin.jsp").forward(req, resp);
			}
			else {
				ArrayList<ProductBean> al = new ViewProductDAO().retrieveProduct();
				
				session.setAttribute("productList", al);
				req.getRequestDispatcher("CustomerViewProduct.jsp").forward(req, resp);
			}
					 
		}
}
