package com.tap.Daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.RestaurantDAO;
import com.tap.model.Restaurant;
import com.tap.util.DBConnection;

public class Restaurantimpl implements RestaurantDAO{
	private static final String INSERT_RESTAURANT = "INSERT into restaurant (restaurantId,restaurantName,address,rating,cuisine,deliveryTime,isActive,imageURL,adminUserId) "
			+ "values (?,?,?,?,?,?,?,?,?)";
	private static final String UPDATERESTAURANT = "UPDATE restaurant Set restaurantName=?,address=?,isActive=?,deliveryTime=? where restaurantId=?";
	private static final String GET_RESTAURANT = "select * from restaurant where restaurantId=?";
	private static final String GETALLRESTAURANT = "select * from restaurant";
	private static final String DELETERESTAURANT = "delete from restaurant where restaurantId=?";
	Restaurant restaurant;
	
	@Override
	public Restaurant getRestaurant(int restaurantId) {
try(Connection connection=	DBConnection.getConnection();
				
				PreparedStatement pstmt= connection.prepareStatement(GET_RESTAURANT);
					) {
				
				pstmt.setInt(1, restaurantId);
			ResultSet res=	pstmt.executeQuery();
			
			while(res.next())
			{
				
			int id=	res.getInt("restaurantId");
			String name=res.getString("restaurantName");
			String address=res.getString("address");
			double rating=res.getDouble("rating");
			String cuisine=res.getString("cuisine");
			int deliveryTime=res.getInt("deliveryTime");
			boolean isActive=res.getBoolean("isActive");
			String imageURL=res.getString("imageURL");
			int adminUserId=res.getInt("adminUserId");
				
				
		 restaurant=	new Restaurant(id, name, address, rating, cuisine, deliveryTime, isActive,imageURL,adminUserId);
				
			}
							
			}

			catch (SQLException e) {
			
				e.printStackTrace();
			}
			return restaurant;
	}

	@Override
	public void addRestaurant(Restaurant restaurant) {

		try(Connection connection=	DBConnection.getConnection();
				
			PreparedStatement pstmt= connection.prepareStatement(INSERT_RESTAURANT);
				) {
			
			
			
			pstmt.setInt(1, restaurant.getRestaurantId());
			pstmt.setString(2, restaurant.getRestaurantName());
			pstmt.setString(3, restaurant.getAddress());
			pstmt.setDouble (4, restaurant.getRating());
			pstmt.setString(5, restaurant.getCuisine());
			pstmt.setInt(6, restaurant.getDeliveryTime());
			pstmt.setBoolean(7, restaurant.getIsActive());
			pstmt.setString(8, restaurant.getImageURL());
			pstmt.setInt(9, restaurant.getAdminUserId());
			int res=pstmt.executeUpdate();
			System.out.println(res);
			
			
			
			
		} 
		
		
		
		
		
		
		
		
		
		catch (SQLException e) {
		
			e.printStackTrace();
		}
		
	}

	@Override
	public void updateRestaurant(Restaurant restaurant) {
			try(Connection connection=	DBConnection.getConnection();
							
							PreparedStatement pstmt= connection.prepareStatement(UPDATERESTAURANT);
								) {
						
						pstmt.setString(1, restaurant.getRestaurantName());
						pstmt.setString(2, restaurant.getAddress());
						pstmt.setBoolean (3, restaurant.getIsActive());
						pstmt. setInt(4, restaurant.getDeliveryTime());
						
						
					int res=	pstmt.executeUpdate();
					System.out.println(res);
						
						
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
		
	}

	@Override
	public void deleteRestaurant(int restaurantId) {

		try(Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(DELETERESTAURANT);
				
					) {
				
				pstmt.setInt(1, restaurantId);
				
				
				int res = pstmt.executeUpdate();
				
				System.out.println(res);
				
				
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
	}

	@Override
	public List<Restaurant> getAllRestaurant() {
			List<Restaurant> restaurants = new ArrayList<>();
			
			
			try(Connection connection = DBConnection.getConnection();
					PreparedStatement pstmt=connection.prepareStatement(GETALLRESTAURANT);
					ResultSet res = pstmt.executeQuery();
					) {
					
					
					
					while(res.next())
					{
					
							
							
					 restaurant=	new Restaurant(	res.getInt("restaurantId"),
							 						res.getString("restaurantName"),
							 						res.getString("address"),
							 						res.getDouble("rating"),
							 						res.getString("cuisine"),
							 						res.getInt("deliveryTime"),
							 						res.getBoolean("isActive"),
							 						res.getString("imageURL"),
							 						res.getInt("adminUserId"));
							
					 restaurants.add(restaurant);
					}
					
					
					
					
					
				} catch (SQLException e) {
					
					e.printStackTrace();
				}
				
			
			
			
			

		return restaurants;
	}

}
