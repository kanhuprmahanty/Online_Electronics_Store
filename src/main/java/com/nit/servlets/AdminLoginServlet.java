package com.nit.servlets;

import java.io.IOException;

import com.nit.beans.AdminBean;
import com.nit.dao.AdminLoginDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/adminlogin")
public class AdminLoginServlet extends HttpServlet{
		
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
			AdminBean ab= new AdminLoginDAO().checkLogin(req.getParameter("adminname"), req.getParameter("password"));
			System.out.println(ab);
			if(ab==null) {
				
				req.getRequestDispatcher("AdminLogin.html").forward(req, resp);;
			}
			else {
				HttpSession session= req.getSession();
				session.setAttribute("adminBean", ab);
				System.out.println(session.getAttribute("adminBean"));
				req.getRequestDispatcher("AdminHome.jsp").forward(req, resp);
			}
			
			
	}
}
