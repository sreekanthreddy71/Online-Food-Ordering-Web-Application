package com.tap.Servlets;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

import com.tap.Daoimpl.Orderimpl;
import com.tap.Daoimpl.Orderitemimpl;
import com.tap.model.Cart;
import com.tap.model.CartItems;
import com.tap.model.Order;
import com.tap.model.OrderItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
	
	
	private Orderimpl orderDAO;
	private Orderitemimpl orderItemDAO;
	private OrderItem orderItem;
	
	@Override
	public void init() throws ServletException {
		orderDAO = new Orderimpl ();
		orderItemDAO = new Orderitemimpl();
		System.out.print("checkout servlet is called");
	}
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession();
		
		
		
		Enumeration<String> attrs = session.getAttributeNames();
		while (attrs.hasMoreElements()) {
		    System.out.println(attrs.nextElement());
		}
		Cart cart = (Cart) session.getAttribute("cart");
		Integer userId = (Integer) session.getAttribute("userId");
		if(userId == null || userId == 0) {
			resp.sendRedirect("login.jsp");
			return;
		}
		
		System.out.println("Your user id is"+ userId);
		int restaurantId = (int) session.getAttribute("restaurantId");
		
		if(cart != null && userId != 0 && !cart.getItems().isEmpty() ) {
			String paymentMode = req.getParameter("paymentMode");
			String address = req.getParameter("address");
			
			
			session.setAttribute("address", address);
			String status = "Pending";
			double totalAmount = cart.getTotalPrice();
			
			Order order = new Order(restaurantId, userId, totalAmount, status, paymentMode, address);
			
			orderDAO = new Orderimpl();
			int orderId = orderDAO.addOrder(order);
			
			System.out.println("Your order is successfully placed, order Id "+ orderId);
			
			System.out.println("The grant total of the order is "+totalAmount);
			
			List<OrderItem> list = new ArrayList<>();
			
			for(CartItems item : cart.getItems().values()) {
				int menuId = item.getMenuId();
				double price = item.getPrice();
				int quantity = item.getQuantity();
				double totalPrice = price * quantity;
				
				orderItem = new OrderItem(orderId, menuId, quantity, price, totalPrice);
				
				System.out.println(orderItem);
				
				orderItemDAO = new Orderitemimpl();
				orderItemDAO.addOrderItem(orderItem);
				
				list.add(orderItem); 
				
			}
			
			session.setAttribute("orderItem", list);
			session.setAttribute("orderId", orderId);
			
			session.removeAttribute("cart");
			resp.sendRedirect("orderConformation.jsp");	
		}
		
		else {
			resp.sendRedirect("cart.jsp");
		}
	}
}
