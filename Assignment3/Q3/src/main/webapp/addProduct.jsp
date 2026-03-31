<%-- 
    Document   : addproduct
    Created on : 10-Feb-2026, 11:39:47 am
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
        <form action="ProductServlet" method="post">
            Product Name: <input type="text" name="productName"><br><br>
            Price: <input type="text" name="price"><br><br>
            Stock: <input type="text" name="stock"><br><br>
            Category ID: <input type="text" name="categoryId"><br><br>
            <input type="submit" value="Add Product">
        </form>

    </body>
</html>
