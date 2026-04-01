<%-- 
    Document   : editUser
    Created on : Dec 17, 2025, 8:35:37 PM
    Author     : MG
--%>

<%@page import="com.sms.studentmanagementsystem.model.User"%>

<!DOCTYPE html>
<html>
<head>
    <title>Edit User</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>

<%
    User user = (User) request.getAttribute("user");
%>

<div class="container">
    <h2>Edit User</h2>

    <form method="post" action="editUser">
        <input type="hidden" name="id" value="<%= user.getId() %>">

        <label>Username</label>
        <input type="text" name="username" value="<%= user.getUsername() %>" required>

        <label>Role</label>
        <select name="role">
            <option value="admin" <%= "admin".equals(user.getRole())?"selected":"" %>>Admin</option>
            <option value="student" <%= "student".equals(user.getRole())?"selected":"" %>>Student</option>
            <option value="lecturer" <%= "lecturer".equals(user.getRole())?"selected":"" %>>Lecturer</option>
        </select>

        <button class="btn">Update</button>
    </form>
</div>

</body>
</html>

