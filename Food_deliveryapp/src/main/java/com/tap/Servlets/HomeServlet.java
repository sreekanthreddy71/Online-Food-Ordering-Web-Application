package com.tap.Servlets;

import java.io.IOException;
import java.util.List;

import com.tap.Daoimpl.Restaurantimpl;
import com.tap.model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/home")
public class HomeServlet extends HttpServlet {

@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
	System.out.println("homesrvlet called");
	

	Restaurantimpl restaurantimpl = new Restaurantimpl();
	
	

	List<Restaurant> allRestaurant = restaurantimpl.getAllRestaurant();
		req.setAttribute("allRestaurant", allRestaurant);
		
		
		RequestDispatcher rd = req.getRequestDispatcher("home_jsp.jsp");
		rd.forward(req, resp);
		
}

}
