package com.tap.Servlets;

import java.io.IOException;
import java.util.List;

import com.tap.Daoimpl.Orderimpl;
import com.tap.model.Order;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/order")
public class OrderServlet extends HttpServlet {


	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session = req.getSession();
		System.out.print("orderservlet is called");
		Integer userId = (Integer) session.getAttribute("userId");
		
		
		if(userId == null || userId == 0) {
			resp.sendRedirect("login.jsp");
			return;
		}
		
		Orderimpl orderDAO = new Orderimpl();
		List<Order> order = orderDAO.getOrderByUserId(userId);
		
		System.out.println("orders in order servlet "+order);
		
		session.setAttribute("orders", order);
		RequestDispatcher rd = req.getRequestDispatcher("order.jsp");
		rd.forward(req, resp);
		
	}



}
