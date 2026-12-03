package com.tap.Daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.OrderDAO;
import com.tap.model.Order;
import com.tap.util.DBConnection;

public  class Orderimpl implements OrderDAO {
	private static final String select = "select * from orders where user_id=?";
	private static final String INSERT = "INSERT into orders (restaurant_id,user_id,order_date,total_amount,status,payment_mode,address) "
			+ "values (?,?,?,?,?,?,?)";
	int	orderId;
	Order order=null;
	@Override
	public int addOrder (Order order) {
		try(Connection connection=	DBConnection.getConnection();
				
				PreparedStatement pstmt= connection.prepareStatement(INSERT,  Statement.RETURN_GENERATED_KEYS);
					) {
				
				
				
				
				pstmt.setInt(1, order.getRestaurantId());
				pstmt.setInt(2, order.getUserId());
				pstmt.setTimestamp( 3, new Timestamp(System.currentTimeMillis()));
				pstmt.setDouble(4, order.getTotalAmount());
				pstmt.setString(5, order.getStatus());
				pstmt.setString(6, order.getPaymentMode());
				pstmt.setString(7, order.getAddress());
				
				int res=pstmt.executeUpdate();
				ResultSet result = pstmt.getGeneratedKeys();
				
				while(result.next()) {
				orderId = result.getInt(1);
				}

		} 
		
		
		
		
		
		
		
		
		
		catch (SQLException e) {
		
			e.printStackTrace();
		}
			
		return orderId;
	}

	
	public List <Order> getOrderByUserId(int userId) {
      List<Order> orders = new ArrayList<>();
		
		try(Connection con = DBConnection.getConnection();
			PreparedStatement pstmt=con.prepareStatement(select);
			
			) {
			pstmt.setInt(1, userId);
			ResultSet res = pstmt.executeQuery();
			
			while(res.next())
			{
				
				
				 order=	new Order(	res.getInt("order_id"),
					res.getInt("restaurant_id"),
					res.getInt("user_id"),
					res.getTimestamp("order_date"),
					res.getDouble("total_amount"),
					res.getString("status"),
					res.getString("payment_mode")
					);
					
				 orders.add(order);
			}
			
			
			
			
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return orders;
	}

	}

	

	

