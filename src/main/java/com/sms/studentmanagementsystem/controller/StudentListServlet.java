/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.sms.studentmanagementsystem.controller;
import com.sms.studentmanagementsystem.dao.StudentDao;
import com.sms.studentmanagementsystem.model.Student;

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
import java.util.*;
@WebServlet("/students")
public class StudentListServlet extends HttpServlet {

    @Override
   protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    StudentDao dao = new StudentDao();
    String searchQuery = request.getParameter("query");

    List<Student> students;
    if (searchQuery != null && !searchQuery.trim().isEmpty()) {
        students = dao.searchStudents(searchQuery.trim());
    } else {
        students = dao.getAllStudents();
    }

    request.setAttribute("students", students);
    request.getRequestDispatcher("students.jsp").forward(request, response);
}
   

}
