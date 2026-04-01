<%-- 
    Document   : students
    Created on : Dec 17, 2025
    Author     : MG
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.sms.studentmanagementsystem.model.Student" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student List</title>
    <link rel="stylesheet" type="text/css" href="css/styles.css">

    
</head>
<body>
<h2 style="text-align:center;">STUDENT LIST</h2>

<%
    List<Student> students = (List<Student>) request.getAttribute("students");
    if (students == null || students.isEmpty()) {
%>
    <p style="text-align:center;">No students found.</p>
<%
    } else {
%>
<div class="search-form">
    <form action="students" method="get">
        <input type="text" name="query" placeholder="Search by Name, Reg No, or Course" 
               value="<%= request.getParameter("query") != null ? request.getParameter("query") : "" %>">
        <input type="submit" value="Search">
        <a href="students">Reset</a>
    </form>
</div>

<div class="add-student">
    <a href="addStudent.jsp">Add New Student</a>
</div>



    <table>
        <tr>
            <th>Reg No</th>
            <th>Full Name</th>
            <th>Course</th>
            <th>Year</th>
            <th>Actions</th>
        </tr>
<%
        for (Student s : students) {
%>
        <tr>
            <td><%= s.getRegNo() %></td>
            <td><%= s.getFullName() %></td>
            <td><%= s.getCourse() %></td>
            <td><%= s.getYear() %></td>
            
            <td>
                <a href="editStudent?id=<%= s.getId() %>">Edit</a> |
                <a href="deleteStudent?id=<%= s.getId() %>"
   onclick="return confirm('Are you sure you want to delete this student?');">
   Delete
</a>

            </td>
        </tr>
<%
        }
%>
    </table>
<%
    }
%>

<br>
<div style="text-align:center;">
    <a href="addStudent.jsp">Add New Student</a>
</div>

</body>
</html>
