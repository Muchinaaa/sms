package com.sms.studentmanagementsystem.controller;

import com.sms.studentmanagementsystem.dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/toggleUserStatus")
public class ToggleUserStatusServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Defensive logging
        System.out.println(">>> TOGGLE USER STATUS <<<");

        // ===== 1. VALIDATE PARAMETERS =====
        String idParam = request.getParameter("id");
        String activeParam = request.getParameter("active");

        if (idParam == null || activeParam == null ||
            idParam.isBlank() || activeParam.isBlank()) {

            response.sendRedirect(
                    response.encodeRedirectURL(
                            request.getContextPath() + "/users"
                    )
            );
            return;
        }

        int userId;
        boolean active;

        try {
            userId = Integer.parseInt(idParam.trim());
            active = Boolean.parseBoolean(activeParam.trim());
        } catch (NumberFormatException e) {
            response.sendRedirect(
                    response.encodeRedirectURL(
                            request.getContextPath() + "/users"
                    )
            );
            return;
        }

        // ===== 2. UPDATE STATUS =====
        UserDAO userDao = new UserDAO();
        userDao.updateUserStatus(userId, active);

        // ===== 3. SAFE REDIRECT (TOMCAT 10 FIX) =====
        response.sendRedirect(
                response.encodeRedirectURL(
                        request.getContextPath() + "/users"
                )
        );
    }
}
