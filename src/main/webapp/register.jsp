<%-- 
    Document   : registration
    Created on : Dec 19, 2025, 9:09:06 PM
    Author     : MG
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student Registration</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>

<div class="container">
    <h2>Student Registration</h2>

    <% if (request.getAttribute("error") != null) { %>
        <p class="error"><%= request.getAttribute("error") %></p>
    <% } %>

    <form action="registerStudent" method="post">

        <!-- Login details -->
        <input type="text" name="username" placeholder="Username" required>
        <input type="password" name="password" placeholder="Password" required>

        <!-- Student profile -->
        <input type="text" name="regNo" placeholder="Registration Number" required>
        <input type="text" name="fullName" placeholder="Full Name" required>
        <input type="text" name="course" placeholder="Course" required>
        <input type="number" name="year" placeholder="Year of Study" required>

        <button type="submit" class="btn">Register</button>
    </form>

    <p>Already registered? <a href="login.jsp">Login</a></p>
</div>

</body>
</html>

