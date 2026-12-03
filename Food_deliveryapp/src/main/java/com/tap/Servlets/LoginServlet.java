package com.tap.Servlets;

import java.io.IOException;
import java.util.List;

import com.mysql.cj.Session;
import com.tap.Daoimpl.Userimpl;
import com.tap.model.Cart;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/login")
public class LoginServlet extends HttpServlet{
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String userName = req.getParameter("userName");
		String password = req.getParameter("password");
	  
		
		
	Userimpl impl = new	Userimpl();
	List<User> allUser = impl.getAllUser();
		HttpSession session = req.getSession();
		
		Cart cart = (Cart)session.getAttribute("cart");
		int userid=0;
		
		for(User u:allUser)
		{
			if(userName.equals(u.getUserName()) && password.equals(u.getPassword())) {
				userid = u.getUserId();	
				session.setAttribute("userId", userid);
				System.out.println("Your user Id is" + userid);
				if (cart==null) {
				resp.sendRedirect("home");
				}
				else {
					
					
					resp.sendRedirect("checkout.jsp");
				}
				System.out.println("loginServlet going to restaurant jsp");
			}	
		}
		
		if(userid == 0) {
			resp.sendRedirect("signup.jsp");
			System.out.println("loginServlet going to signUp jsp");
		}
		}
		
	}
	
	
	
	

