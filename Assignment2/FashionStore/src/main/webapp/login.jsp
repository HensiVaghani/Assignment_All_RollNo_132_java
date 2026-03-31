<%-- 
    Document   : login
    Created on : 28-Jan-2026, 8:23:38 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Login - Fashion Store</title>
</head>
<body>
    <h2>User Login</h2>

    <form action="LoginServlet" method="post">
        Login ID: <input type="text" name="login" required><br><br>
        Password: <input type="password" name="password" required><br><br>
        <input type="submit" value="Login">
    </form>

    <br>
    <a href="register.jsp">New User? Register Here</a>
</body>
</html>
