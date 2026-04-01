package com.sms.studentmanagementsystem.controller;

import com.sms.studentmanagementsystem.dao.StudentDao;
import com.sms.studentmanagementsystem.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/updateStudentProfile")
public class UpdateStudentProfileServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int userId = Integer.parseInt(request.getParameter("userId"));
        String course = request.getParameter("course");
        int year = Integer.parseInt(request.getParameter("year"));
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");
        String address = request.getParameter("address");

        StudentDao studentDao = new StudentDao();
        studentDao.updateStudentProfile(userId, course, year, phone, email, address);

        // Redirect back to profile page
        response.sendRedirect("studentProfile");
    }
}
