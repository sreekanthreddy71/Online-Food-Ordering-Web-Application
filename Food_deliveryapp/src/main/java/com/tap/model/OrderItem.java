	package com.tap.model;

public class OrderItem {
	private int orderItemId;
	private int orderId;
	private int menuid;
	private int quantity;
	private double price;
	private double itemTotal;
	private Menu menuItem;
	public OrderItem() {
		// TODO Auto-generated constructor stub
	}
	
	
	public OrderItem(int orderId, int menuid, int quantity, double price, double itemTotal) {
		super();
		this.orderId = orderId;
		this.menuid = menuid;
		this.quantity = quantity;
		this.price = price;
		this.itemTotal = itemTotal;
	}


	public OrderItem(int orderItemId, int orderId, int menuid, int quantity, double price, double itemTotal) {
		super();
		this.orderItemId = orderItemId;
		this.orderId = orderId;
		this.menuid = menuid;
		this.quantity = quantity;
		this.price = price;
		this.itemTotal = itemTotal;
	}


	public int getOrderItemId() {
		return orderItemId;
	}
	public void setOrderItemId(int orderItemId) {
		this.orderItemId = orderItemId;
	}
	public int getOrderId() {
		return orderId;
	}
	public double getPrice() {
		return price;
	}
	
	public void setPrice(double price) {
		this.price = price;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public int getMenuid() {
		return menuid;
	}
	public void setMenuid(int menuid) {
		this.menuid = menuid;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getItemTotal() {
		return itemTotal;
	}
	public void setItemTotal(double itemTotal) {
		this.itemTotal = itemTotal;
	}
	public Menu getMenuItem() {
		return menuItem;
	}
	public void setMenuItem(Menu menuItem) {
		this.menuItem = menuItem;
	}
	public OrderItem(int orderItemId, int orderId, int menuid, int quantity, double itemTotal, Menu menuItem) {
		super();
		this.orderItemId = orderItemId;
		this.orderId = orderId;
		this.menuid = menuid;
		this.quantity = quantity;
		this.itemTotal = itemTotal;
		this.menuItem = menuItem;
	}
	@Override
	public String toString() {
		return "OrderItem [orderItemId=" + orderItemId + ", orderId=" + orderId + ", menuid=" + menuid + ", quantity="
				+ quantity + ", itemTotal=" + itemTotal + ", menuItem=" + menuItem + "]";
	}
}
