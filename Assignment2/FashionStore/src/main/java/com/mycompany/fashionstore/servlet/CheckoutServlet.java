/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fashionstore.servlet;

import com.mycompany.fashionstore.util.DBConnection;
import com.mycompany.fashionstore.model.CartItem;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;

@WebServlet("/CheckoutServlet")
public class CheckoutServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        process(req, res);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        process(req, res);
    }

    private void process(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        HttpSession session = req.getSession();
        ArrayList<CartItem> cart = (ArrayList<CartItem>) session.getAttribute("cart");

        res.setContentType("text/html");

        if (cart == null || cart.isEmpty()) {
            res.getWriter().println("<h3>Cart is empty!</h3>");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {

            double totalAmount = 0;

            PreparedStatement priceStmt = con.prepareStatement(
                "SELECT price, discount FROM product_master WHERE product_id=?"
            );

            // Calculate total with quantity
            for (CartItem item : cart) {
                priceStmt.setInt(1, item.getProductId());
                ResultSet prs = priceStmt.executeQuery();

                if (prs.next()) {
                    double price = prs.getDouble("price");
                    double discount = prs.getDouble("discount");
                    double finalPrice = price - (price * discount / 100);
                    totalAmount += finalPrice * item.getQuantity();
                }
            }

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO order_master(order_datetime, session_id, payment_mode, tax, total_amount, order_status) VALUES(NOW(),?,?,?,?,?)",
                Statement.RETURN_GENERATED_KEYS
            );

            ps.setString(1, session.getId());
            ps.setString(2, "COD");
            ps.setDouble(3, 0);
            ps.setDouble(4, totalAmount);
            ps.setString(5, "Pending");
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            rs.next();
            int orderId = rs.getInt(1);

            PreparedStatement ps2 = con.prepareStatement(
                "INSERT INTO order_details(order_id, product_id, product_price, discount) VALUES(?,?,?,?)"
            );

            for (CartItem item : cart) {
                priceStmt.setInt(1, item.getProductId());
                ResultSet prs = priceStmt.executeQuery();

                if (prs.next()) {
                    ps2.setInt(1, orderId);
                    ps2.setInt(2, item.getProductId());
                    ps2.setDouble(3, prs.getDouble("price"));
                    ps2.setDouble(4, prs.getDouble("discount"));
                    ps2.addBatch();
                }
            }
            ps2.executeBatch();

            session.removeAttribute("cart");

            res.getWriter().println("<h2>Order Placed Successfully</h2>");
            res.getWriter().println("<h3>Total Bill: ₹"+ totalAmount + "</h3>");
            res.getWriter().println("<a href='shop.jsp'>Continue Shopping</a>");

        } catch (Exception e) {
            e.printStackTrace(res.getWriter());
        }
    }
}
