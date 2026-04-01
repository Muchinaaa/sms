package com.sms.studentmanagementsystem.controller;

import com.sms.studentmanagementsystem.model.Student;
import com.sms.studentmanagementsystem.model.User;
import com.sms.studentmanagementsystem.dao.StudentDao;
import com.sms.studentmanagementsystem.dao.UserDAO;
import com.sms.studentmanagementsystem.util.PasswordUtil;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/addStudent")
public class AddStudentServlet extends HttpServlet {

    private UserDAO userDao = new UserDAO();
    private StudentDao studentDao = new StudentDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // --- 1️⃣ Get form data ---
            String username = request.getParameter("username");
            String password = request.getParameter("password");
            String fullName = request.getParameter("fullName");
            String regNo = request.getParameter("regNo");
            String course = request.getParameter("course");
            int year = Integer.parseInt(request.getParameter("year"));

            // --- 2️⃣ Hash password ---
            String hashedPassword = PasswordUtil.hashPassword(password);

            // --- 3️⃣ Create user ---
            User user = new User();
            user.setUsername(username);
            user.setPassword(hashedPassword);
            user.setRole("student");

            int userId = userDao.createUser(user);

            // --- 4️⃣ Create student profile linked to user ---
            Student student = new Student();
            student.setRegNo(regNo);
            student.setFullName(fullName);
            student.setCourse(course);
            student.setYear(year);
            student.setUserId(userId);

            studentDao.addStudent(student);

            // --- 5️⃣ Redirect to student list ---
            response.sendRedirect("students");

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Failed to add student");
            request.getRequestDispatcher("addStudent.jsp").forward(request, response);
        }
    }
}

