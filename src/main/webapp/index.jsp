<%-- 
    Document   : index
    Created on : Dec 16, 2025, 4:11:29 PM
    Author     : MG
--%>

<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.sms.studentmanagementsystem.model.User" %>

<!DOCTYPE html>
<html>
<head>
    <title>Student Management System</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>

<div class="container center">
    <h1>Student Management System</h1>

    <%
        User currentUser = (User) session.getAttribute("currentUser");
    %>

    <div class="home-links">

        <% if (currentUser == null) { %>
            <!-- Not logged in -->
            <a href="login.jsp" class="btn">Login</a>
            <a href="register.jsp" class="btn">Student Registration</a>

        <% } else { %>
            <!-- Logged in -->
            <p>Welcome, <strong><%= currentUser.getUsername() %></strong></p>

            <% if ("admin".equals(currentUser.getRole())) { %>
                <a href="adminDashboard.jsp" class="btn">Admin Dashboard</a>
            <% } %>

            <% if ("student".equals(currentUser.getRole())) { %>
                <a href="studentDashboard.jsp" class="btn">Student Dashboard</a>
            <% } %>

            <% if ("lecturer".equals(currentUser.getRole())) { %>
                <a href="lecturerDashboard.jsp" class="btn">Lecturer Dashboard</a>
            <% } %>

            <a href="logout" class="btn danger">Logout</a>
        <% } %>

    </div>
</div>

</body>
</html>

