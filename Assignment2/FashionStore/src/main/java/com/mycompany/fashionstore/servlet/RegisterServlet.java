/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.fashionstore.servlet;

import com.mycompany.fashionstore.util.DBConnection;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        try {
            if (!"1234".equals(req.getParameter("captcha"))) {
                res.getWriter().print("Invalid Captcha");
                return;
            }

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO user_master(username,login_id,password,email) VALUES(?,?,?,?)"
            );

            ps.setString(1, req.getParameter("username"));
            ps.setString(2, req.getParameter("login"));
            ps.setString(3, req.getParameter("password"));
            ps.setString(4, req.getParameter("email"));

            ps.executeUpdate();
            res.sendRedirect("login.jsp");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
