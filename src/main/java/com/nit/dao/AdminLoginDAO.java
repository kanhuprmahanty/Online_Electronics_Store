package com.nit.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.nit.beans.AdminBean;

public class AdminLoginDAO {
	
	AdminBean ab;
	public AdminBean checkLogin(String username, String password) {
		
		try {	
		Connection con= DBConnect.getConnection();
		System.out.println(username);
		System.out.println(password);
				PreparedStatement ps=con.prepareStatement("SELECT * FROM Admin WHERE username = ? AND password = ?");
				ps.setString(1, username);
				ps.setString(2, password);
				
				ResultSet rs=ps.executeQuery();
				
				while(rs.next()) {
					  ab = new AdminBean();
					ab.setUsername(rs.getString(1));
					ab.setPassword(rs.getString(2));
					ab.setFname(rs.getString(3));
					ab.setLname(rs.getString(4));
					ab.setAddress(rs.getString(5));
					ab.setMobile(rs.getString(6));
				}

		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return ab;
	}
	
}
