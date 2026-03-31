/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.ejb.EJB;
import java.io.IOException;
import java.util.List;

import ejb.BookBean;
import ejb.CartBean;
import model.Book;

/**
 *
 * @author root
 */
@WebServlet(name = "CartServlet", urlPatterns = {"/CartServlet"})
public class CartServlet extends HttpServlet {

    @EJB
    private BookBean bookBean;

    @EJB
    private CartBean cartBean;

   

      protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if ("list".equals(action)) {

            List<Book> books = bookBean.getAllBooks();
            req.setAttribute("books", books);
            req.getRequestDispatcher("books.jsp").forward(req, res);

        } else if ("add".equals(action)) {

            int id = Integer.parseInt(req.getParameter("id"));
            Book b = bookBean.getBookById(id);
            cartBean.addToCart(b);
            res.sendRedirect("CartServlet?action=view");

        } else if ("view".equals(action)) {

            req.setAttribute("cart", cartBean.getCartItems());
            req.setAttribute("total", cartBean.getTotal());
            req.getRequestDispatcher("cart.jsp").forward(req, res);

        } else if ("checkout".equals(action)) {

            req.setAttribute("total", cartBean.getTotal());
            cartBean.clearCart();
            req.getRequestDispatcher("bill.jsp").forward(req, res);
        }
    }

}
