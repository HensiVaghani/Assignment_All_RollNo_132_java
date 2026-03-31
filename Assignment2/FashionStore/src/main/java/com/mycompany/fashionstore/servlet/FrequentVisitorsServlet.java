/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fashionstore.servlet;

import com.mycompany.fashionstore.util.DBConnection;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;

@WebServlet("/FrequentVisitorsServlet")
public class FrequentVisitorsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        try(Connection con = DBConnection.getConnection()) {
            ResultSet rs = con.createStatement().executeQuery(
                "SELECT session_id, COUNT(*) visits FROM session_log GROUP BY session_id HAVING visits > 5"
            );

            res.getWriter().println("<h2>Frequent Visitors</h2>");
            while(rs.next()) {
                res.getWriter().println("Session: " + rs.getString("session_id") +
                        " Visits: " + rs.getInt("visits") + "<br>");
            }
        } catch(Exception e){ e.printStackTrace(res.getWriter()); }
    }
}

