/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.ejb.EJB;
import ejb.GreetingBeanLocal;
import java.io.IOException;

public class GreetingServlet extends HttpServlet {

    @EJB
    GreetingBeanLocal bean;

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        bean.sendMessage("Hello Subscribers!");

        res.getWriter().println("Message Sent!");
    }
}