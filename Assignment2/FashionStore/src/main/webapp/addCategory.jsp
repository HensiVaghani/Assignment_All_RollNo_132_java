<%-- 
    Document   : addCategory
    Created on : 27-Jan-2026, 12:11:33 pm
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Category</title>
    </head>
    <body>
         <h2>Add Category</h2>
<form action="CategoryServlet" method="post">
    <input type="hidden" name="action" value="add">

    Category Name: <input type="text" name="name" required><br><br>
    Parent Category ID: <input type="number" name="parent" value="0"><br>

    <input type="submit" value="Add Category">
</form>
    </body>
</html>
