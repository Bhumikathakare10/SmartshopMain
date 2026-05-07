package com.shop.dao;


import java.sql.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.shop.model.User;
import com.shop.util.DBConnection;

public class UserDao
{

	
	public boolean register(User user)
	{
	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "INSERT INTO users(username,password) VALUES(?,?)";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, user.getUsername().trim());
	        ps.setString(2, user.getPassword().trim());
	      
	        ps.executeUpdate();
	        return true;

	    } catch (Exception e) {
	        if(e.getMessage().contains("Duplicate")) {
	            System.out.println("Username already exists! Try different.");
	        } else {
	            System.out.println("Error: " + e.getMessage());
	        }
	        return false;
	    }
	}
	
	

public int login(String username,String password) throws Exception 
{
	Connection con=DBConnection.getConnection();
	
	String sql="select * FROM users WHERE username=? AND password=?";
	PreparedStatement ps=con.prepareStatement(sql);
	ps.setString(1, username.trim());
	ps.setString(2, password.trim());
	
	ResultSet rs =ps.executeQuery();
	if (rs.next())
	{
	return rs.getInt("id");
	}
	return -1;
}	
}


