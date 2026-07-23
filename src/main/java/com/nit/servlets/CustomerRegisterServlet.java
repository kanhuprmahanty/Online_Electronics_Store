package com.nit.servlets;

import java.io.IOException;

import com.nit.beans.CustomerBean;
import com.nit.dao.CustomerRegisterDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/registerc")
public class CustomerRegisterServlet extends HttpServlet{
		@Override
		protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
					CustomerRegisterDAO cr = new CustomerRegisterDAO();
					CustomerBean cb= new CustomerBean();
					
					cb.setUsername(req.getParameter("username"));
					cb.setPassword(req.getParameter("password"));
					cb.setFname(req.getParameter("fname"));
					cb.setLname(req.getParameter("lname"));
					cb.setAddress(req.getParameter("address"));
					cb.setEmail(req.getParameter("email"));
					cb.setMobile(req.getParameter("mobile"));
					
					int rowCount = cr.registerCustomer(cb);
					
					if(rowCount>0) {
						req.getRequestDispatcher("CustomerLogin.jsp").forward(req, resp);
					}
					else {
						req.setAttribute("msg", "Customer Registration Failed");
						req.getRequestDispatcher("CustomerRegister.jsp").forward(req, resp);
					}
		}
}
