/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.sms.studentmanagementsystem.controller;

import com.sms.studentmanagementsystem.dao.StudentDao;
import com.sms.studentmanagementsystem.dao.UserDAO;
import com.sms.studentmanagementsystem.model.Student;
import com.sms.studentmanagementsystem.model.User;
import com.sms.studentmanagementsystem.util.PasswordUtil;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author MG
 */
@WebServlet("/registerStudent")
public class RegisterStudentServlet extends HttpServlet {

    private UserDAO userDao = new UserDAO();
    private StudentDao studentDao = new StudentDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String username = request.getParameter("username");
              username = username.trim().replaceAll("\\s+", "");

            if (username.contains(" ")) {
    request.setAttribute("error", "Username must not contain spaces");
    request.getRequestDispatcher("registration.jsp").forward(request, response);
    return;
}

              String password = request.getParameter("password");
            String regNo = request.getParameter("regNo");
            String fullName = request.getParameter("fullName");
            String course = request.getParameter("course");
            int year = Integer.parseInt(request.getParameter("year"));

            // Hash password
            String hashedPassword = PasswordUtil.hashPassword(password);

            // Create user
            User user = new User();
            user.setUsername(username);
            user.setPassword(hashedPassword);
            user.setRole("student");

            int userId = userDao.createUser(user);

            // Create student profile
            Student student = new Student();
            student.setRegNo(regNo);
            student.setFullName(fullName);
            student.setCourse(course);
            student.setYear(year);
            student.setUserId(userId);

            studentDao.addStudent(student);

            // Redirect to login
            response.sendRedirect("login.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Registration failed");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }
}

