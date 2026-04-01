<%@page import="com.sms.studentmanagementsystem.model.User"%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page session="true" %>

<%
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);

    User currentUser = (User) session.getAttribute("currentUser");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Lecturer Dashboard</title>
    <link rel="stylesheet" href="css/styles.css">
    <link rel="stylesheet" href="css/nav.css">
</head>
<body>

<!-- NAVBAR -->
<jsp:include page="navbar.jsp" />

<div class="container">
    <h2>Lecturer Dashboard</h2>

    <p>Welcome,
        <strong><%= currentUser.getUsername() %></strong>
    </p>

    <div class="dashboard-cards">

        <div class="card">
            <h3>View Students</h3>
            <p>Access student records and academic details</p>
            <a href="students" class="btn">View Students</a>
        </div>

        <div class="card">
            <h3>My Profile</h3>
            <p>View your lecturer profile</p>
            <a href="lecturerProfile" class="btn">My Profile</a>
        </div>

    </div>
</div>

</body>
</html>
