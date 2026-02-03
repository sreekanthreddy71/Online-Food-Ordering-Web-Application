package com.tap.Daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.UserDAO;
import com.tap.model.User;
import com.tap.util.DBConnection;

public class Userimpl implements UserDAO{
	private static final String INSERT_USER = "INSERT into user (userName,email,phonenumber,password,address,role,created_date,lastLoginDate) "
			+ "values (?,?,?,?,?,?,?,?)";
	private static final String UPDATE = "UPDATE user Set username=?,password=?,address=?,role=? where userId=?";
	private static final String GET_USER = "select * from user where userId=?";
	private static final String GETALLUSER = "select * from user";
	private static final String DELETEUSER = "delete from user where userId=?";
	
	
	User user=null;
	@Override
	public User getUser(int userId) {
		try(Connection connection=	DBConnection.getConnection();
				
				PreparedStatement pstmt= connection.prepareStatement(GET_USER);
					) {
				
				pstmt.setInt(1, userId);
			ResultSet res=	pstmt.executeQuery();
			
			while(res.next())
			{
				
			int id=	res.getInt("userId");
			String name=res.getString("userName");
			String email=res.getString("email");
			String phonenumber=res.getString("phonenumber");
			String password=res.getString("password");
			String address=res.getString("address");
			String role=res.getString("role");
			Timestamp creac=res.getTimestamp("created_Date");
			Timestamp last=res.getTimestamp("lastLoginDate");
				
				
		 user=	new User(id, name, email, phonenumber, password, address, role,creac,last);
				
			
				
				
			}
			
				
				
				
				
				
			} 
			
			
			
			
			
			
			
			
			
			catch (SQLException e) {
			
				e.printStackTrace();
			}
		return user;
	}

	@Override
	public void addUser(User user) {
	
	
	try(Connection connection=	DBConnection.getConnection();
			
		PreparedStatement pstmt= connection.prepareStatement(INSERT_USER);
			) {
		
		
		
		
		pstmt.setString(1, user.getUserName());
		pstmt.setString(2, user.getEmail());
		pstmt.setString( 3, user.getPhoneNumber());
		pstmt.setString(4, user.getPassword());
		pstmt.setString(5, user.getAddress());
		pstmt.setString(6, user.getRole());
		pstmt.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
		pstmt.setTimestamp(8, new Timestamp(System.currentTimeMillis()));
		int res=pstmt.executeUpdate();
		System.out.println(res);
		
		
		
		
	} 
	
	
	
	
	
	
	
	
	
	catch (SQLException e) {
	
		e.printStackTrace();
	}
		
		
		
		
		
		
	}

	@Override
	public void updateUser(User user) {
		try(Connection connection=	DBConnection.getConnection();
				
				PreparedStatement pstmt= connection.prepareStatement(UPDATE);
					) {
			
			pstmt.setString(1, user.getUserName());
			pstmt.setString(2, user.getPassword());
			pstmt.setString (3, user.getAddress());
			pstmt.setString(4, user.getRole());
			pstmt.setInt(5, user.getUserId());
			
		int res=	pstmt.executeUpdate();
		System.out.println(res);
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
	

	@Override
	public void deleteUser(int userId) {
		
		try(Connection con = DBConnection.getConnection();
			PreparedStatement pstmt = con.prepareStatement(DELETEUSER);
			
				) {
			
			pstmt.setInt(1, userId);
			
			
			int res = pstmt.executeUpdate();
			
			System.out.println(res);
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public List<User> getAllUser() {
		
		List<User> Users = new ArrayList<>();
		
		try(Connection con = DBConnection.getConnection();
			PreparedStatement pstmt=con.prepareStatement(GETALLUSER);
			
			) {
			
			ResultSet res = pstmt.executeQuery();
			
			while(res.next())
			{
				
				
				 user=	new User(	res.getInt("userId"),
					res.getString("userName"),
				 
					res.getString("email"),
						res.getString("phonenumber"),
					res.getString("password"),
					res.getString("address"),
						res.getString("role"),
					res.getTimestamp("created_Date"),
					res.getTimestamp("lastLoginDate"));
					
				 Users.add(user);
			}
			
			
			
			
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return Users;
	}

	
	
	
	
	
}
