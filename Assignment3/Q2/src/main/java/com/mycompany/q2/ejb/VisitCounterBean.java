/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatefulEjbClass.java to edit this template
 */
package com.mycompany.q2.ejb;

import com.mycompany.q2.util.DBConnection;
import jakarta.ejb.Stateful;
import jakarta.ejb.LocalBean;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author root
 */
@Stateful
@LocalBean
public class VisitCounterBean {
private int count = 0;

    public int recordVisit(String ip) {

        try {
            Connection con = DBConnection.getConnection();

            // Check if IP already exists
            PreparedStatement ps = con.prepareStatement(
                "SELECT visit_count FROM page_visit WHERE ip_address=?"
            );
            ps.setString(1, ip);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                count = rs.getInt("visit_count") + 1;

                PreparedStatement update = con.prepareStatement(
                    "UPDATE page_visit SET visit_count=? WHERE ip_address=?"
                );
                update.setInt(1, count);
                update.setString(2, ip);
                update.executeUpdate();

            } else {
                count = 1;

                PreparedStatement insert = con.prepareStatement(
                    "INSERT INTO page_visit VALUES (?, ?)"
                );
                insert.setString(1, ip);
                insert.setInt(2, count);
                insert.executeUpdate();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }

}
