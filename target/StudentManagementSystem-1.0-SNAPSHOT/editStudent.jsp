<%-- 
    Document   : editStudent
    Created on : Dec 17, 2025, 1:42:09 PM
    Author     : MG
--%>

<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.sms.studentmanagementsystem.model.Student" %>
<%@ page import="com.sms.studentmanagementsystem.model.User" %>

<%
    Student student = (Student) request.getAttribute("student");
    User user = (User) request.getAttribute("user");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Edit Student</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>

<div class="container">
    <h2>Edit Student</h2>

    <form action="editStudent" method="post">
        <input type="hidden" name="studentId" value="<%= student.getId() %>">
        <input type="hidden" name="userId" value="<%= user.getId() %>">

        <label>Registration No</label>
        <input type="text" name="regNo" value="<%= student.getRegNo() %>" required>

        <label>Full Name</label>
        <input type="text" name="fullName" value="<%= student.getFullName() %>" required>

        <label>Course</label>
        <input type="text" name="course" value="<%= student.getCourse() %>" required>

        <label>Year</label>
        <input type="number" name="year" value="<%= student.getYear() %>" required>

        <label>Username</label>
        <input type="text" name="username" value="<%= user.getUsername() %>" required>

        <label>Role</label>
        <select name="role">
            <option value="student" <%= "student".equals(user.getRole()) ? "selected" : "" %>>Student</option>
            <option value="lecturer" <%= "lecturer".equals(user.getRole()) ? "selected" : "" %>>Lecturer</option>
            <option value="admin" <%= "admin".equals(user.getRole()) ? "selected" : "" %>>Admin</option>
        </select>

        <button type="submit" class="btn">Update</button>
        <a href="students" class="btn">Cancel</a>
    </form>
</div>

</body>
</html>

