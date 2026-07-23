package com.nit.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.nit.beans.ProductBean;

public class UpdateProductDAO {
		
	public int updateProduct(ProductBean pb) {
		int rowCount=0;
		try {
			Connection con= DBConnect.getConnection();
			PreparedStatement ps= con.prepareStatement("update product set pprice=? , pqty=? where pcode=?");
			
			ps.setString(1, pb.getPrice());
			ps.setString(2, pb.getQuantity());
			ps.setString(3, pb.getCode());
			rowCount= ps.executeUpdate();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return rowCount;
	}
}
