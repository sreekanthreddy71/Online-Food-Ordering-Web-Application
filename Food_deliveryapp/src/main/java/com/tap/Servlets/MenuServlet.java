package com.tap.Servlets;

import java.io.IOException;
import java.util.List;

import com.tap.Daoimpl.Menuimpl;
import com.tap.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/menu")
public class MenuServlet extends HttpServlet {

	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int rId = Integer.parseInt(req.getParameter("restaurantId"));	
		System.out.println(rId);
		Menuimpl impl = new Menuimpl();
		
		List<Menu> allMenusOfRestaurant = impl.getAllMenusOfRestaurant(rId);
		
		for (Menu res:allMenusOfRestaurant)
		{
			System.out.println(res);
		}
		req.setAttribute("allMenusOfRestaurant", allMenusOfRestaurant);
		RequestDispatcher rd = req.getRequestDispatcher("menu.jsp");
		rd.forward(req, resp);
		
		
		
		
		
		
		
		
	}
	
	
}
