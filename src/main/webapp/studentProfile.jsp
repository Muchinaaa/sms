<%@page import="com.sms.studentmanagementsystem.model.Student"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page session="true" %>

<%
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);

    Student student = (Student) request.getAttribute("student");
%>

<!DOCTYPE html>
<html>
<head>
    <title>My Profile</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>
<div class="container">
    <h2>My Profile</h2>

    <form action="updateStudentProfile" method="post">
        <input type="hidden" name="userId" value="<%= student.getUserId() %>">

        <label>Registration No:</label>
        <input type="text" name="regNo" value="<%= student.getRegNo() %>" readonly>

        <label>Full Name:</label>
        <input type="text" name="fullName" value="<%= student.getFullName() %>" readonly>

        <label>Course:</label>
        <input type="text" name="course" value="<%= student.getCourse() %>">

        <label>Year:</label>
        <input type="number" name="year" value="<%= student.getYear() %>">

        <label>Phone:</label>
        <input type="text" name="phone" value="<%= student.getPhone() != null ? student.getPhone() : "" %>">

        <label>Email:</label>
        <input type="email" name="email" value="<%= student.getEmail() != null ? student.getEmail() : "" %>">

        <label>Address:</label>
        <textarea name="address"><%= student.getAddress() != null ? student.getAddress() : "" %></textarea>

        <button type="submit" class="btn success">Update Profile</button>
    </form>
</div>
</body>
</html>
