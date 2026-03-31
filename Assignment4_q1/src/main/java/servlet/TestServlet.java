/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.ejb.EJB;
import ejb.OperationBeanLocal;
import java.io.IOException;

public class TestServlet extends HttpServlet {

    @EJB
    OperationBeanLocal bean;

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // Try different operations
        String msg1 = "I:emp:ename,sal,phone:'prakash',3400,234567:";
        String msg2 = "U:emp:sal:5000:where empid=1";
        String msg3 = "D:emp:: :where empid=1";

        bean.executeOperation(msg1);

        res.getWriter().println("Operation Done!");
    }
}