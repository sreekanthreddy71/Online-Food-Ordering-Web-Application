package com.tap.DAO;

import java.util.List;

import com.tap.model.OrderItem;

public interface OrderItemDAO {
	int  addOrderItem (OrderItem orderItem);
	OrderItem getOrderItem(int orderitemId);
	
	List<OrderItem> getOrderItemByOrderId(int orderId);
	
}
