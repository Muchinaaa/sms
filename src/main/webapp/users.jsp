<%-- 
    Document   : users
    Created on : Dec 17, 2025
    Author     : MG
--%>

<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.sms.studentmanagementsystem.model.User" %>

<!DOCTYPE html>
<html>
<head>
    <title>User Management</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>

<div class="container">
    <h2>User Management</h2>

    <table>
        <tr>
            <th>Username</th>
            <th>Role</th>
            <th>Status</th>
            <th>Actions</th>
        </tr>

        <%
            List<User> users = (List<User>) request.getAttribute("users");
            if (users != null) {
                for (User u : users) {
        %>
        <tr>
            <td><%= u.getUsername() %></td>
            <td><%= u.getRole() %></td>
            <td><%= u.isActive() ? "Active" : "Inactive" %></td>

            <td>
                <form action="request.getContextPath() %>/toggleUserStatus" method="post" style="display:inline;">
                    <input type="hidden" name="id" value="<%= u.getId() %>">
                    <input type="hidden" name="active" value="<%= !u.isActive() %>">

                    <button type="submit"
                            class="btn <%= u.isActive() ? "danger" : "success" %>">
                        <%= u.isActive() ? "Deactivate" : "Activate" %>
                    </button>
                </form>
            </td>
        </tr>
        <%
                }
            }
        %>
    </table>
</div>

</body>
</html>
