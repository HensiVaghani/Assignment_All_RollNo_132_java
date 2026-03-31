<%-- 
    Document   : Book
    Created on : 25-Feb-2026, 8:55:36 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, model.Book" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Book list</title>
    </head>
    <body>
        <h2>Available Books</h2>

<%
List<Book> books = (List<Book>) request.getAttribute("books");

if (books != null) {
    for (Book b : books) {
%>

    <p>
        <b><%= b.getBookName() %></b><br>
        Author: <%= b.getAuthor() %><br>
        Price: ₹<%= b.getPrice() %><br>
        <a href="CartServlet?action=add&id=<%= b.getBookId() %>">
            Add to Cart
        </a>
    </p>
    <hr>

<%
    }
}
%>

<a href="CartServlet?action=view">View Cart</a>

        
    </body>
</html>
