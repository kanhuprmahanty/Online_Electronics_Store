package com.nit.dao;



import java.sql.Connection;
import java.sql.PreparedStatement;



public class BuyProductDAO {

    public int updateQuantity(String code,int qty) {

        int k=0;

        try {

            Connection con =
                    DBConnect.getConnection();

            PreparedStatement ps =
            con.prepareStatement(
            "update Product set pqty=? where pcode=?");

            ps.setInt(1, qty);
            ps.setString(2, code);

            k=ps.executeUpdate();

        }catch(Exception e) {
            e.printStackTrace();
        }

        return k;
    }

}
