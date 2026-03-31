<%-- 
    Document   : cart
    Created on : 25-Feb-2026, 9:02:56 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.*,model.Book" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>cart</title>
    </head>
    <body>
       <h2>Your Shopping Cart</h2>

<%
List<Book> cart = (List<Book>) request.getAttribute("cart");
Double total = (Double) request.getAttribute("total");

if (cart != null && !cart.isEmpty()) {
    for (Book b : cart) {
%>

    <p>
        <b><%= b.getBookName() %></b>
        - ₹<%= b.getPrice() %>
    </p>

<%
    }
%>

<h3>Total Amount: ₹<%= total %></h3>

<a href="CartServlet?action=checkout">Checkout</a>

<%
} else {
%>

    <p>Cart is empty.</p>

<%
}
%>

<br>
<a href="CartServlet?action=list">Back to Books</a>

    </body>
</html>
