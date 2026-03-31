<%-- 
    Document   : bill
    Created on : 25-Feb-2026, 9:03:55 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Bill</title>
    </head>
    <body>
        <h2>Final Bill</h2>

<%
Double total = (Double) request.getAttribute("total");
%>

<h3>Total Amount Paid: ₹<%= total %></h3>

<br>
<b>Thank You For Shopping!</b>

<br><br>
<a href="CartServlet?action=list">Shop Again</a>

    </body>
</html>
