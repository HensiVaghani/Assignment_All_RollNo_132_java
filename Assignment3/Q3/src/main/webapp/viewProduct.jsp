<%-- 
    Document   : viewProduct
    Created on : 10-Feb-2026, 11:40:57 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="com.mycompany.q3.ejb.ProductBean,java.util.*" %>
<jsp:useBean id="prod" class="com.mycompany.q3.ejb.ProductBean" />
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <table border="1">
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Price</th>
                <th>Stock</th>
                <th>Category</th>
            </tr>
            <%
                List<String[]> list = prod.getAllProducts();
    for(String[] p : list){
            %>
            <tr>
                <td><%= p[0] %></td>
                <td><%= p[1] %></td>
                <td><%= p[2] %></td>
                <td><%= p[3] %></td>
                <td><%= p[4] %></td>
            </tr>
            <% } %>
        </table>
    </body>
</html>
