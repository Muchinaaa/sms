/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.sms.studentmanagementsystem.controller;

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
import com.sms.studentmanagementsystem.dao.UserDAO;
import com.sms.studentmanagementsystem.model.User;
import com.sms.studentmanagementsystem.util.PasswordUtil;
import jakarta.servlet.http.HttpSession;


import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        // 🔐 HASH PASSWORD
        String hashedPassword = PasswordUtil.hashPassword(password);

        // 🔍 AUTHENTICATE USER
        User user = userDAO.login(username, hashedPassword);

        if (user == null) {
            req.setAttribute("error", "Invalid username or password");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
            return;
        }

        // ✅ CREATE SESSION
        HttpSession session = req.getSession(true);
        session.setAttribute("currentUser", user);

        // 🔀 ROLE-BASED REDIRECT
        switch (user.getRole()) {
            case "admin":
                resp.sendRedirect("adminDashboard.jsp");
                break;
            case "student":
                resp.sendRedirect("studentDashboard.jsp");
                break;
            case "lecturer":
                resp.sendRedirect("lecturerDashboard.jsp");
                break;
            default:
                resp.sendRedirect("login.jsp");
        }
    }
}