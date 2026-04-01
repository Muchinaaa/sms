<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page session="true" %>

<%@ page import="com.sms.studentmanagementsystem.model.User" %>
<%@ page import="com.sms.studentmanagementsystem.model.Admin" %>
<%@ page import="com.sms.studentmanagementsystem.dao.AdminDAO" %>

<%
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);

    User currentUser = (User) session.getAttribute("currentUser");

    Admin adminProfile = null;
    if (currentUser != null) {
        AdminDAO adminDao = new AdminDAO();
        adminProfile = adminDao.getAdminByUserId(currentUser.getId());
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <link rel="stylesheet" href="css/styles.css">
    <link rel="stylesheet" href="css/nav.css">
</head>
<body>
<jsp:include page="navbar.jsp" />



<!-- ================= CONTENT ================= -->
<div class="container">
    <h2>Admin Dashboard</h2>
    <p>Welcome, <strong><%= currentUser.getUsername() %></strong></p>

    <div class="dashboard-cards">
        <div class="card">
            <h3>Manage Students</h3>
            <a href="students" class="btn">Open</a>
        </div>

        <div class="card">
            <h3>Manage Users</h3>
            <a href="users" class="btn">Open</a>
        </div>

        <div class="card">
            <h3>Create User</h3>
            <a href="addUser.jsp" class="btn">Open</a>
        </div>
    </div>
</div>

<!-- ================= SCRIPT ================= -->
<script>
    const icon = document.getElementById("profileIcon");
    const panel = document.getElementById("profilePanel");

    icon.addEventListener("click", () => {
        panel.classList.toggle("show");
    });

    document.addEventListener("click", (e) => {
        if (!icon.contains(e.target) && !panel.contains(e.target)) {
            panel.classList.remove("show");
        }
    });
</script>

</body>
</html>
