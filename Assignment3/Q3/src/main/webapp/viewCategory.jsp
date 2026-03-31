<%-- 
    Document   : viewcategory
    Created on : 10-Feb-2026, 11:35:32 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="com.mycompany.q3.ejb.CategoryBean,java.util.*" %>
<jsp:useBean id="cat" class="com.mycompany.q3.ejb.CategoryBean" />
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <table border="1">
            <tr><th>ID</th>
                <th>Name</th></tr>
            <%
                List<String[]> list = cat.getAllCategories();
    for(String[] c : list){
%>
<tr>
    <td><%= c[0] %></td>
    <td><%= c[1] %></td>
</tr>
<% } %>
</table>
    </body>
</html>
