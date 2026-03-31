/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */
package com.mycompany.q3.ejb;

import com.mycompany.q3.util.DBConnection;
import jakarta.ejb.Stateless;
import jakarta.ejb.LocalBean;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author root
 */
@Stateless
@LocalBean
public class ProductBean {
     public void addProduct(String name, double price, int stock, int categoryId) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO product_master(product_name, price, stock, category_id) VALUES(?,?,?,?)"
        );
        ps.setString(1, name);
        ps.setDouble(2, price);
        ps.setInt(3, stock);
        ps.setInt(4, categoryId);
        ps.executeUpdate();
        con.close();
    }

    public List<String[]> getAllProducts() throws Exception {
        List<String[]> list = new ArrayList<>();
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(
            "SELECT p.*, c.category_name FROM product_master p JOIN category_master c ON p.category_id=c.category_id"
        );

        while (rs.next()) {
            list.add(new String[]{
                rs.getString("product_id"),
                rs.getString("product_name"),
                rs.getString("price"),
                rs.getString("stock"),
                rs.getString("category_name")
            });
        }
        con.close();
        return list;
    }

    public void deleteProduct(int id) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps =
            con.prepareStatement("DELETE FROM product_master WHERE product_id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }
}
