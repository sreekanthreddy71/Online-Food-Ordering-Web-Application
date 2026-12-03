package com.tap.DAO;

import java.util.List;

import com.tap.model.User;

public interface UserDAO {
	
		User getUser(int userId);
		void addUser(User user) ;
		void updateUser(User user);
		void deleteUser(int userId);
		List<User>getAllUser();
	 
	
	
	

}
