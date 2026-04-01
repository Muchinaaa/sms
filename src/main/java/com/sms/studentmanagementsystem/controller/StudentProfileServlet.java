/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.sms.studentmanagementsystem.controller;

import com.sms.studentmanagementsystem.dao.StudentDao;
import com.sms.studentmanagementsystem.model.Student;
import com.sms.studentmanagementsystem.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/studentProfile")
public class StudentProfileServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        User currentUser = (User) request.getSession().getAttribute("currentUser");

        if (currentUser != null && "student".equals(currentUser.getRole())) {
            StudentDao studentDao = new StudentDao();
            Student student = studentDao.getStudentByUserId(currentUser.getId());

            request.setAttribute("student", student);
            request.getRequestDispatcher("studentProfile.jsp").forward(request, response);
        } else {
            response.sendRedirect("login.jsp");
        }
    }
}
