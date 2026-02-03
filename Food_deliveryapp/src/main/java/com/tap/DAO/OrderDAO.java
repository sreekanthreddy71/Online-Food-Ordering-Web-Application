package com.tap.DAO;

import java.util.List;

import com.mysql.cj.x.protobuf.MysqlxCrud.Order;
public interface OrderDAO {
	
	
	
	
	
	
	List<com.tap.model.Order> getOrderByUserId(int userId);





	int addOrder(com.tap.model.Order order);





	
	
}
