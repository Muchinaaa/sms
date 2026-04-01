<%-- 
    Document   : navbar
    Created on : Dec 23, 2025, 2:40:30 PM
    Author     : MG
--%>

<%@ page import="com.sms.studentmanagementsystem.model.User" %>
<%@ page import="com.sms.studentmanagementsystem.model.Admin" %>
<%@ page import="com.sms.studentmanagementsystem.dao.AdminDAO" %>

<%
    User currentUser = (User) session.getAttribute("currentUser");

    Admin adminProfile = null;
    if (currentUser != null && "admin".equals(currentUser.getRole())) {
        AdminDAO adminDao = new AdminDAO();
        adminProfile = adminDao.getAdminByUserId(currentUser.getId());
    }
%>

<div class="navbar">

    <div class="nav-left">
        <a href="<%= request.getContextPath() %>/adminDashboard.jsp" class="nav-logo">SMS</a>
        <a href="<%= request.getContextPath() %>/adminDashboard.jsp" class="nav-btn">Home</a>

        <!-- SYSTEM DROPDOWN (ADMIN ONLY) -->
        <%
            if ("admin".equals(currentUser.getRole())) {
        %>
        <div class="nav-dropdown">
            <span class="nav-btn">System ?</span>
            <div class="dropdown-menu">
                <a href="<%= request.getContextPath() %>/users">Users</a>
                <a href="<%= request.getContextPath() %>/students">Students</a>
            </div>
        </div>
        <%
            }
        %>
    </div>

    <div class="nav-right">
        <div class="profile-wrapper">
            <span class="profile-icon" id="profileIcon">&#128100;</span>

            <div class="profile-panel" id="profilePanel">
                <h4>Profile</h4>

                <p><strong>Username:</strong> <%= currentUser.getUsername() %></p>
                <p><strong>Role:</strong> <%= currentUser.getRole() %></p>

                <% if (adminProfile != null) { %>
                    <p><strong>Email:</strong> <%= adminProfile.getEmail() %></p>
                    <p><strong>Phone:</strong> <%= adminProfile.getPhone() %></p>
                <% } %>

                <hr>
                <a href="<%= request.getContextPath() %>/logout" class="btn danger">Logout</a>
            </div>
        </div>
    </div>

</div>
           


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

