/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.q2.servlet;

import com.mycompany.q2.ejb.VisitCounterBean;
import jakarta.ejb.EJB;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/VisitServlet")
public class VisitServlet extends HttpServlet {

    @EJB
    VisitCounterBean visitBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String ipAddress = request.getRemoteAddr();
        int visits = visitBean.recordVisit(ipAddress);

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h2>Page Visit Counter</h2>");
        out.println("<p>Your IP Address: " + ipAddress + "</p>");
        out.println("<p>Number of Visits: " + visits + "</p>");
    }
}
