<%-- 
    Document   : register
    Created on : 27-Jan-2026, 11:07:12 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Registration</title>
    </head>
    <body>
        <form action="RegisterServlet" method="post">
    Name: <input type="text" name="username"><br><br>
    Login ID: <input type="text" name="login"><br><br>
    Password: <input type="password" name="password"><br><br>
    Email: <input type="email" name="email"><br><br>
    Enter Code: 1234 <input type="text" name="captcha"><br><br>

    <input type="submit" value="Register">
</form>

    </body>
</html>
