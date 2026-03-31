/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fashionstore.servlet;

import com.mycompany.fashionstore.util.DBConnection;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet("/CategoryServlet")
public class CategoryServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        String action = req.getParameter("action");

        try (Connection con = DBConnection.getConnection()) {

            if ("add".equals(action)) {
                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO category_master(category_name,parent_category_id) VALUES(?,?)"
                );
                ps.setString(1, req.getParameter("name"));
                ps.setInt(2, Integer.parseInt(req.getParameter("parent")));
                ps.executeUpdate();
                res.getWriter().println("Category Added");
            }

            else if ("delete".equals(action)) {
                PreparedStatement ps = con.prepareStatement(
                        "DELETE FROM category_master WHERE category_id=?"
                );
                ps.setInt(1, Integer.parseInt(req.getParameter("id")));
                ps.executeUpdate();
                res.getWriter().println("Category Deleted");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
