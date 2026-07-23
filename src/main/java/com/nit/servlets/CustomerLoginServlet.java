package com.nit.servlets;

import java.io.IOException;

import com.nit.beans.CustomerBean;
import com.nit.dao.CustomerLoginDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/clogin")

public class CustomerLoginServlet extends HttpServlet {
		@Override
		protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
						CustomerBean cb = new CustomerLoginDAO().loginCustomer(req.getParameter("username"), req.getParameter("password"));
						
						if(cb==null) {
							resp.sendRedirect("CustomerLogin.jsp");
						}
						else {
							HttpSession session= req.getSession();
							session.setAttribute("cbean", cb);
							req.getRequestDispatcher("CustomerHome.jsp").forward(req, resp);
							
						}
		}
}
