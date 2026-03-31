/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fashionstore.listener;

import com.mycompany.fashionstore.util.DBConnection;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Types;

@WebListener
public class SessionListener implements HttpSessionListener {

    public void sessionCreated(HttpSessionEvent se) {
        HttpSession session = se.getSession();

        try (Connection con = DBConnection.getConnection()) {

            Integer userId = (Integer) session.getAttribute("user_id");

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO session_log(session_id, user_id) VALUES(?, ?)"
            );

            ps.setString(1, session.getId());
            if(userId != null)
                ps.setInt(2, userId);
            else
                ps.setNull(2, Types.INTEGER);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
