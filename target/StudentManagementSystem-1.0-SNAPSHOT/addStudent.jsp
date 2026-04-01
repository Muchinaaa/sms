<%-- 
    Document   : addStudent
    Created on : Dec 17, 2025, 1:08:01 PM
    Author     : MG
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Student</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>

<div class="container">
    <h2>Add New Student</h2>

    <% String error = (String) request.getAttribute("error");
       if(error != null){ %>
       <p class="error"><%= error %></p>
    <% } %>

    <<form action="addStudent" method="post">
    <!-- User login fields -->
    <input type="text" name="username" placeholder="Username" required>
    <input type="password" name="password" placeholder="Password" required>

    <!-- Student profile fields -->
    <input type="text" name="regNo" placeholder="Registration Number" required>
    <input type="text" name="fullName" placeholder="Full Name" required>
    <input type="text" name="course" placeholder="Course" required>
    <input type="number" name="year" placeholder="Year" required>

    <button type="submit" class="btn">Add Student</button>
</form>


    <p><a href="students">Back to Student List</a></p>
</div>

</body>
</html>


