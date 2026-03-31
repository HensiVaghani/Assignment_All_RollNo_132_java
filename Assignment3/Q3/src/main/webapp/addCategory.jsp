<%-- 
    Document   : addcategory
    Created on : 10-Feb-2026, 11:31:10 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <form action="CategoryServlet" method="post">
            Category Name:
                <input type="text" name="categoryName" required>
                <input type="submit" value="Add">
        </form>

    </body>
</html>
