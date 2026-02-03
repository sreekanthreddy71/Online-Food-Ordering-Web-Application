package com.tap.Daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.OrderItemDAO;
import com.tap.model.Order;
import com.tap.model.OrderItem;
import com.tap.model.User;
import com.tap.util.DBConnection;

public class Orderitemimpl implements OrderItemDAO {
	private static final String select = "select * from orderitem where order_id=?";
	private static final String INSERT = "INSERT into orderitem (order_id,menuid,quantity,price,itemTotal) "
			+ "values (?,?,?,?,?)";
	private static final String get = "select * from orderitem where orderItemId=?";
	int res;
	OrderItem orderitem=null;
	@Override
	public int addOrderItem(OrderItem orderItem) {
		
		try(Connection connection=	DBConnection.getConnection();
				
				PreparedStatement pstmt= connection.prepareStatement(INSERT);
					) {
				
				
				
				
				pstmt.setInt(1, orderItem.getOrderId());
				pstmt.setInt(2, orderItem.getMenuid());
				pstmt.setInt( 3, orderItem.getQuantity());
				pstmt.setDouble(4,orderItem.getPrice());
				pstmt.setDouble(5,orderItem.getItemTotal());
				
				 res=pstmt.executeUpdate();
				System.out.println(res);
		
				
		} 
		
		
		
		
		
		
		
		
		
		catch (SQLException e) {
		
			e.printStackTrace();
		}
			
			
		
		
		
		return res;
	}

	@Override
	public OrderItem getOrderItem(int orderitemId) {
try(Connection connection=	DBConnection.getConnection();
				
				PreparedStatement pstmt= connection.prepareStatement(get);
					) {
				
				pstmt.setInt(1, orderitemId );
			ResultSet res=	pstmt.executeQuery();
			
			while(res.next())
			{
				
			int orderItemId=	res.getInt("orderItemId");
			int orderid=res.getInt("order_id");
			int menuid=res.getInt("menuid");
			int quantity=res.getInt("quantity");
			double price=res.getInt("price");
			double itemTotal=res.getInt("itemTotal");
			
				
				
		 orderitem=	new OrderItem(orderItemId, orderid, menuid, quantity, price, itemTotal);
			
				
				
			}
			
				
				
				
				
				
			} 
			
			
			
			
			
			
			
			
			
			catch (SQLException e) {
			
				e.printStackTrace();
			}
		return orderitem;
	}

	@Override
	public List<OrderItem> getOrderItemByOrderId(int orderId) {
                List<OrderItem> orderitems = new ArrayList<>();
		
		try(Connection con = DBConnection.getConnection();
			PreparedStatement pstmt=con.prepareStatement(select);
			
			) {
			
			ResultSet res = pstmt.executeQuery();
			
			while(res.next())
			{
				
				
				 orderitem=	new OrderItem(	res.getInt("orderItemId"),
					res.getInt("order_id"),
				 
					res.getInt("menuid"),
						res.getInt("quantity"),
						res.getDouble("price"),
					res.getDouble("itemTotal"));
					
				 orderitems.add(orderitem);
			}
			
			
			
			
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return orderitems;
	}


}
