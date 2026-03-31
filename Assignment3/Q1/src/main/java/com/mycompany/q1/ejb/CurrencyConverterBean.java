/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */
package com.mycompany.q1.ejb;

import com.mycompany.q1.util.DBConnection;
import jakarta.ejb.Stateless;
import jakarta.ejb.LocalBean;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@Stateless
@LocalBean
public class CurrencyConverterBean {
     public double convert(String from, String to, double amount) {
        double rate = 0;

        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT rate FROM currency_rate WHERE from_currency=? AND to_currency=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, from);
            ps.setString(2, to);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                rate = rs.getDouble("rate");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return amount * rate;
    }

    
}
