<%@page import="com.sms.studentmanagementsystem.model.User"%>
<%@page import="com.sms.studentmanagementsystem.model.Student"%>
<%@page import="com.sms.studentmanagementsystem.dao.StudentDao"%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page session="true" %>

<%
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);

    User currentUser = (User) session.getAttribute("currentUser");

    Student student = null;
    if (currentUser != null) {
        StudentDao studentDao = new StudentDao();
        student = studentDao.getStudentByUserId(currentUser.getId());
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Student Dashboard</title>
    <link rel="stylesheet" href="css/styles.css">
    <link rel="stylesheet" href="css/nav.css">
</head>
<body>

<!-- NAVBAR -->
<jsp:include page="navbar.jsp" />

<div class="container">
    <h2>Student Dashboard</h2>

    <p>Welcome,
        <strong><%= student != null ? student.getFullName() : currentUser.getUsername() %></strong>
    </p>

    <div class="dashboard-cards">

        <div class="card">
            <h3>My Profile</h3>
            <p>View and update your personal details</p>
            <a href="studentProfile" class="btn">View Profile</a>
        </div>

        <div class="card">
            <h3>My Course</h3>
            <p>
                <strong>Course:</strong> <%= student != null ? student.getCourse() : "-" %><br>
                <strong>Year:</strong> <%= student != null ? student.getYear() : "-" %>
            </p>
        </div>

    </div>
</div>

</body>
</html>
