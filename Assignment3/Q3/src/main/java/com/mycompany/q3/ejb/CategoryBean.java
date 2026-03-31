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
public class CategoryBean {
    public void addCategory(String name) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps =
            con.prepareStatement("INSERT INTO category_master(category_name) VALUES(?)");
        ps.setString(1, name);
        ps.executeUpdate();
        con.close();
    }

    public List<String[]> getAllCategories() throws Exception {
        List<String[]> list = new ArrayList<>();
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM category_master");

        while (rs.next()) {
            list.add(new String[]{
                rs.getString("category_id"),
                rs.getString("category_name")
            });
        }
        con.close();
        return list;
    }

    public void deleteCategory(int id) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps =
            con.prepareStatement("DELETE FROM category_master WHERE category_id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }
}
