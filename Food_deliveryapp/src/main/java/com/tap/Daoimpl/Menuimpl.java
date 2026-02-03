package com.tap.Daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.MenuDAO;
import com.tap.model.Menu;
import com.tap.model.User;
import com.tap.util.DBConnection;

public class Menuimpl implements MenuDAO {
	private static final String INSERT_MENU = "INSERT into user (userName,email,phonenumber,password,address,role,created_date,lastLoginDate) "
			+ "values (?,?,?,?,?,?,?,?)";
	private static final String UPDATE = "UPDATE user Set username=?,password=?,address=?,role=? where userId=?";
	private static final String GET_MENU = "select * from menu where menuId=?";
	private static final String GETALLMENU = "select * from menu";
	private static final String DELETEMENU = "delete from user where userId=?";
	private static final String select = "SELECT * FROM `menu` WHERE `restaurantId`=?";
	Menu menu1;
	Menu menu=null;
	@Override
	public List<Menu> getAllMenus() {
		  List<Menu> menus = new ArrayList<>();
			
			try(Connection con = DBConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(GETALLMENU);
				
				) {
				
				ResultSet res = pstmt.executeQuery();
				
				while(res.next())
				{
					
					
					menu = new Menu(res.getInt("menuId"),
							res.getInt("restaurantId"),
							res.getString("itemName"),
							res.getString("description"),
							res.getDouble("price"),
							res.getBoolean("isAvailable"),
							res.getString("imageurl"));
							
						
					 menus.add(menu);
				}
				
				
				
				
				
			} catch (SQLException e) {
				
				e.printStackTrace();
			}
			return menus ;
	}

	@Override
	public List<Menu> getAllMenusOfRestaurant(int restaurantId) {
		  List<Menu> menus = new ArrayList<>();
			
			try(Connection con = DBConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(select);
				
				) {
				pstmt.setInt(1, restaurantId);
				ResultSet res = pstmt.executeQuery();
				
				while(res.next())
				{
					
					
					menu = new Menu(res.getInt("menuId"),
							res.getString("itemName"),
							res.getString("description"),
							res.getDouble("price"),
							res.getBoolean("isAvailable"),
							res.getString("imageurl"));
							
						
					 menus.add(menu);
				}
				
				
				
				
				
			} catch (SQLException e) {
				
				e.printStackTrace();
			}
			return menus ;
	}

	@Override
	public int addMenu(Menu menu) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int updateMenu(Menu menu) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int deleteMenu(int menuId) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public Menu getMenu(int menuId) {
try(Connection connection=	DBConnection.getConnection();
				
				PreparedStatement pstmt= connection.prepareStatement(GET_MENU);
					) {
				
				pstmt.setInt(1, menuId);
			ResultSet res=	pstmt.executeQuery();
			
			while(res.next())
			{
				
			int menuid=res.getInt("menuId");
			int restaurantId=res.getInt("restaurantId");
			String itemName=res.getString("itemName");
			String description=res.getString("description");
			double price=res.getDouble("price");
			boolean isAvailable=res.getBoolean("isAvailable");
			String imageurl=res.getString("imageurl");
			
				
				
		 menu1=	new Menu(menuid, restaurantId, itemName, description, price, isAvailable, imageurl);
				
			
				
				
			}
			
				
				
				
				
				
			} 
			
			
			
			
			
			
			
			
			
			catch (SQLException e) {
			
				e.printStackTrace();
			}
		return menu1;
	}

}
