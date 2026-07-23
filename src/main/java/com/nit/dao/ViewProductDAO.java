package com.nit.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.nit.beans.ProductBean;

public class ViewProductDAO {
		
	ArrayList<ProductBean> al= new ArrayList<ProductBean>();
	
	public ArrayList<ProductBean> retrieveProduct(){
		try {
			
			Connection conn = DBConnect.getConnection();
			PreparedStatement ps = conn.prepareStatement("SELECT * FROM Product");
					ResultSet rs = ps.executeQuery();
					
					while(rs.next()) {
						ProductBean pb= new ProductBean();
						pb.setCode(rs.getString(1));
						pb.setName(rs.getString(2));
						pb.setCompany(rs.getString(3));
						pb.setPrice(rs.getString(4));
						pb.setQuantity(rs.getString(5));
						al.add(pb);
					}
			
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return al;
	}
	
}
