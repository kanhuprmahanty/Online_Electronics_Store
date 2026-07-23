package com.nit.dao;

import java.lang.classfile.CodeBuilder.CatchBuilder;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeleteProductDAO {
	int rowCount=0;
	public int deleteProduct(String code) {
		
		try {
			Connection con= DBConnect.getConnection();
			PreparedStatement ps=con.prepareStatement("delete from product where pcode=?");
			ps.setString(1, code);
			
					rowCount = ps.executeUpdate();
			
		}
		catch(Exception e){
			e.printStackTrace();
		}
		return rowCount;
	}
}
