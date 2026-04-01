<%-- 
    Document   : login
    Created on : Dec 17, 2025, 3:35:29 PM
    Author     : MG
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" type="text/css" href="css/styles.css">
</head>
<body>
<h2 style="text-align:center;">Login</h2>

<form action="login" method="post" style="text-align:center;">
    <label>Username:</label><br>
    <input type="text" name="username" required><br><br>

    <label>Password:</label><br>
    <input type="password" name="password" required><br><br>

    <input type="submit" value="Login">
</form>

<%
    String error = (String) request.getAttribute("error");
    if (error != null) {
%>
<p style="color:red; text-align:center;"><%= error %></p>
<%
    }
%>

</body>
</html>

