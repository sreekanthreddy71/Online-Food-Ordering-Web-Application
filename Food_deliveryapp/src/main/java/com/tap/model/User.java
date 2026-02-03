package com.tap.model;

import java.sql.Timestamp;

public class User {
    
	private int userId;
	private String userName;
	private String email;
	private String phoneNumber;
	private String password;
	private String address;
	private String role;
	private Timestamp created_Date;
	private Timestamp lastLoginDate;
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public Timestamp getCreated_Date() {
		return created_Date;
	}
	public void setCreated_Date(Timestamp created_Date) {
		this.created_Date = created_Date;
	}
	public Timestamp getLastLoginDate() {
		return lastLoginDate;
	}
	public void setLastLoginDate(Timestamp lastLoginDate) {
		this.lastLoginDate = lastLoginDate;
	}
	public User(String userName, String email, String phoneNumber, String password, String address,
			String role) {
		
		
		this.userName = userName;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.password = password;
		this.address = address;
		this.role = role;
		
		
	}
	@Override
	public String toString() {
		return "User [userId=" + userId + ", userName=" + userName + ", email=" + email + ", phoneNumber=" + phoneNumber
				+ ", password=" + password + ", address=" + address + ", role=" + role + ", created_Date="
				+ created_Date + ", lastLoginDate=" + lastLoginDate + "]";
	}
	public User(int userId, String userName, String email, String phoneNumber, String password, String address,
			String role, Timestamp created_Date, Timestamp lastLoginDate) {
		super();
		this.userId = userId;
		this.userName = userName;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.password = password;
		this.address = address;
		this.role = role;
		this.created_Date = created_Date;
		this.lastLoginDate = lastLoginDate;
	}
	public User(int userId, String userName, String password, String address, String role) {
		super();
		this.userId = userId;
		this.userName = userName;
		this.password = password;
		this.address = address;
		this.role = role;
	}
	
	
	
	
	
}
