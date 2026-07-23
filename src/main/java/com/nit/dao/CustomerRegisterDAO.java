package com.nit.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.nit.beans.CustomerBean;

public class CustomerRegisterDAO {
	int rowCount=0;
	public int registerCustomer(CustomerBean cb) {
		try {
			Connection conn = DBConnect.getConnection();
			PreparedStatement ps=conn.prepareStatement("insert into customer values(?, ?, ?, ?, ?, ?, ?)");
			ps.setString(1, cb.getUsername());
			ps.setString(2, cb.getPassword());
			ps.setString(3,cb.getFname());
			ps.setString(4, cb.getLname());
			ps.setString(5, cb.getAddress());
			ps.setString(6, cb.getEmail());
			ps.setString(7, cb.getMobile());
			
			 rowCount =ps.executeUpdate();
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return rowCount;
	}
	
}
