package com.tap.Servlets;

import java.io.IOException;

import com.tap.Daoimpl.Userimpl;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class SignUpServlet extends HttpServlet {
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String userName =req.getParameter("userName");
		String email =req.getParameter("emial");
		String password =req.getParameter("password");
		
		String phoneNumber = req.getParameter("phoneNumber");
		String address =req.getParameter("address");
		String role =req.getParameter("role");

				Userimpl impl = new Userimpl();
				User user = new User(userName, email, phoneNumber, password, address, role);
				
				
				
					impl.addUser(user);
					resp.sendRedirect("login.jsp");
				
	}

}
