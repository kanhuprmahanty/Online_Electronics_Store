package com.nit.servlets;


import java.io.IOException;

import com.nit.dao.BuyProductDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/buyProduct")
public class BuyUpdateProductServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        String code = req.getParameter("code");

        int availableQty =
                Integer.parseInt(req.getParameter("qty"));

        int reqQty =
                Integer.parseInt(req.getParameter("reqQty"));

        if(reqQty > availableQty) {

            req.setAttribute("msg",
                    "Insufficient Quantity Available");

            req.getRequestDispatcher("BuyProduct.jsp")
            .forward(req, resp);

            return;
        }

        int newQty = availableQty - reqQty;

        int k = new BuyProductDAO().updateQuantity(code, newQty);

        if(k>0) {
            req.setAttribute("msg",
                    "Product Purchased Successfully");
        }
        else {
            req.setAttribute("msg",
                    "Purchase Failed");
        }

        req.getRequestDispatcher("BuyStatus.jsp")
        .forward(req, resp);

    }

}
