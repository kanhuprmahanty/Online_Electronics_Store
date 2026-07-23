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

@WebServlet("/view1")
public class ViewProdServlet extends HttpServlet{
		@Override
		protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
			HttpSession session = req.getSession(false);
			System.out.println(session);
			if(session==null) {
				System.out.println("Session Expired");
				req.getRequestDispatcher("AdminLogin.html").forward(req, resp);
			}
			else {
				ArrayList<ProductBean> al = new ViewProductDAO().retrieveProduct();
				
				session.setAttribute("productList", al);
				req.getRequestDispatcher("ViewProduct.jsp").forward(req, resp);
			}
		}
}
