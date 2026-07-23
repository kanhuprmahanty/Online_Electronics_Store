package com.nit.servlets;

import java.io.IOException;

import com.nit.dao.DeleteProductDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/delete")
public class DeleteProductServlet extends HttpServlet{
		@Override
		protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
			HttpSession session = req.getSession(false);
			System.out.println(session);
			if(session==null) {
				System.out.println("Session Expired");
				req.getRequestDispatcher("AdminLogin.html").forward(req, resp);
			}
			else {
				int rowCount = new DeleteProductDAO().deleteProduct(req.getParameter("code"));
				if(rowCount>0) {
					req.setAttribute("data", "Product Deleted");
					req.getRequestDispatcher("DeleteProduct.jsp").forward(req, resp);
				}
				
			}
		}
}
