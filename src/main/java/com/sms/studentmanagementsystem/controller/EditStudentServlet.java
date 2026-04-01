/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.sms.studentmanagementsystem.controller;
import com.sms.studentmanagementsystem.dao.StudentDao;
import com.sms.studentmanagementsystem.dao.UserDAO;
import com.sms.studentmanagementsystem.model.Student;
import com.sms.studentmanagementsystem.model.User;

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
@WebServlet("/editStudent")
public class EditStudentServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int studentId = Integer.parseInt(request.getParameter("id"));

        StudentDao studentDao = new StudentDao();
        Student student = studentDao.getStudentById(studentId);

        UserDAO userDao = new UserDAO();
        User user = userDao.getUserById(student.getUserId());

        request.setAttribute("student", student);
        request.setAttribute("user", user);

        request.getRequestDispatcher("editStudent.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int studentId = Integer.parseInt(request.getParameter("studentId"));
        int userId = Integer.parseInt(request.getParameter("userId"));

        Student student = new Student();
        student.setId(studentId);
        student.setRegNo(request.getParameter("regNo"));
        student.setFullName(request.getParameter("fullName"));
        student.setCourse(request.getParameter("course"));
        student.setYear(Integer.parseInt(request.getParameter("year")));

        User user = new User();
        user.setId(userId);
        user.setUsername(request.getParameter("username"));
        user.setRole(request.getParameter("role"));

        StudentDao studentDao = new StudentDao();
        UserDAO userDao = new UserDAO();

        studentDao.updateStudent(student);
        userDao.updateUser(user);

        response.sendRedirect("students");
    }
}

