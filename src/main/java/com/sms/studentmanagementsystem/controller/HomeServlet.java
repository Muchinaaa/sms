package com.sms.studentmanagementsystem.controller;

import com.sms.studentmanagementsystem.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("currentUser") : null;

        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        switch (user.getRole()) {
            case "admin":
                response.sendRedirect("adminDashboard.jsp");
                break;
            case "lecturer":
                response.sendRedirect("lecturerDashboard.jsp");
                break;
            case "student":
                response.sendRedirect("studentDashboard.jsp");
                break;
            default:
                response.sendRedirect("login.jsp");
        }
    }
}
