<%-- 
    Document   : index
    Created on : 03-Feb-2026, 11:34:33 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Currency Converter</title>
</head>
<body>

<h2>Currency Converter (EJB)</h2>

<form action="CurrencyServlet" method="post">
    Amount:
    <input type="text" name="amount" required /><br><br>

    From Currency:
   <select name="from">
    <option value="USD" <%= "USD".equals(request.getParameter("from")) ? "selected" : "" %>>USD</option>
    <option value="INR" <%= "INR".equals(request.getParameter("from")) ? "selected" : "" %>>INR</option>
    <option value="EUR" <%= "EUR".equals(request.getParameter("from")) ? "selected" : "" %>>EUR</option>
</select>

    To Currency:
   <select name="to">
    <option value="INR" <%= "INR".equals(request.getParameter("to")) ? "selected" : "" %>>INR</option>
    <option value="USD" <%= "USD".equals(request.getParameter("to")) ? "selected" : "" %>>USD</option>
    <option value="EUR" <%= "EUR".equals(request.getParameter("to")) ? "selected" : "" %>>EUR</option>
</select>


    <input type="submit" value="Convert" />
</form>

<%
    if (request.getAttribute("result") != null) {
        String toCurrency = request.getParameter("to");
        String symbol = "";

        if ("USD".equals(toCurrency)) {
            symbol = "$";
        } else if ("INR".equals(toCurrency)) {
            symbol = "₹";
        } else if ("EUR".equals(toCurrency)) {
            symbol = "€";
        }
%>
    <h3>Converted Amount: <%= symbol %> <%= request.getAttribute("result") %></h3>
<%
    }
%>

</body>
</html>

