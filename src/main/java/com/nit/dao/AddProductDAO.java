package com.nit.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.nit.beans.ProductBean;

public class AddProductDAO {
	
	

	public int addProduct(ProductBean pb) {
		
		int rowCount=0;
		try {
			Connection con= DBConnect.getConnection();
			PreparedStatement ps= con.prepareStatement("insert into product values(?,?,?,?,?)");
			
			ps.setString(1, pb.getCode());
			ps.setString(2, pb.getName());
			ps.setString(3, pb.getCompany());
			ps.setString(4, pb.getPrice());
			ps.setString(5, pb.getQuantity());
			
			 rowCount =ps.executeUpdate();
			
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return rowCount;
	}
}
