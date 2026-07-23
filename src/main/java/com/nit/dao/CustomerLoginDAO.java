package com.nit.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.nit.beans.AdminBean;
import com.nit.beans.CustomerBean;

public class CustomerLoginDAO {
	CustomerBean cb=null;
		public CustomerBean loginCustomer(String username,String password) {
			try {
				Connection conn = DBConnect.getConnection();
				PreparedStatement ps= conn.prepareStatement("SELECT * FROM customer WHERE username = ? AND password = ?");
				ps.setString(1, username);
				ps.setString(2, password);
				
						ResultSet rs = ps.executeQuery();
						
						while(rs.next()) {
							 cb = new CustomerBean();
								cb.setUsername(rs.getString(1));
								cb.setPassword(rs.getString(2));
								cb.setFname(rs.getString(3));
								cb.setLname(rs.getString(4));
								cb.setAddress(rs.getString(5));
								cb.setEmail(rs.getString(6));
								cb.setMobile(rs.getString(7));
						}
				
				
			}
			catch (Exception e) {
				e.printStackTrace();
			}
			return cb;
		}
}
