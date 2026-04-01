package com.sms.studentmanagementsystem.filter;

import com.sms.studentmanagementsystem.model.User;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter("/*")
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String uri = req.getRequestURI();

        /* =====================
           1. PUBLIC RESOURCES
           ===================== */
        boolean isPublic =
                uri.endsWith("/") ||
                uri.endsWith("index.jsp") ||
                uri.endsWith("login.jsp") ||
                uri.endsWith("login") ||
                uri.endsWith("register.jsp") ||
                uri.endsWith("registerStudent") ||
                uri.endsWith("logout") ||
                uri.contains("/css/");

        if (isPublic) {
            chain.doFilter(request, response);
            return;
        }

        /* =====================
           2. AUTH CHECK
           ===================== */
        HttpSession session = req.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("currentUser") : null;

        if (user == null) {
            res.sendRedirect(
                    res.encodeRedirectURL(
                            req.getContextPath() + "/login.jsp"
                    )
            );
            return;
        }

        /* =====================
           3. ROLE-BASED ACCESS
           ===================== */

        // Dashboards
        if (uri.endsWith("adminDashboard.jsp") && !"admin".equals(user.getRole())) {
            res.sendRedirect(
                    res.encodeRedirectURL(
                            req.getContextPath() + "/login.jsp"
                    )
            );
            return;
        }

        if (uri.endsWith("studentDashboard.jsp") && !"student".equals(user.getRole())) {
            res.sendRedirect(
                    res.encodeRedirectURL(
                            req.getContextPath() + "/login.jsp"
                    )
            );
            return;
        }

        if (uri.endsWith("lecturerDashboard.jsp") && !"lecturer".equals(user.getRole())) {
            res.sendRedirect(
                    res.encodeRedirectURL(
                            req.getContextPath() + "/login.jsp"
                    )
            );
            return;
        }

        // Student management (admin & lecturer only)
        if (uri.contains("/students") ||
            uri.contains("/addStudent") ||
            uri.contains("/editStudent") ||
            uri.contains("/deleteStudent")) {

            if (!("admin".equals(user.getRole()) || "lecturer".equals(user.getRole()))) {
                res.sendRedirect(
                        res.encodeRedirectURL(
                                req.getContextPath() + "/login.jsp"
                        )
                );
                return;
            }
        }

        // User management (admin only)
        if (uri.contains("/users") ||
            uri.contains("/addUser") ||
            uri.contains("/editUser") ||
            uri.contains("/deleteUser")) {

            if (!"admin".equals(user.getRole())) {
                res.sendRedirect(
                        res.encodeRedirectURL(
                                req.getContextPath() + "/login.jsp"
                        )
                );
                return;
            }
        }

        // Toggle user status (admin only)
        if (uri.contains("/toggleUserStatus")) {
            if (!"admin".equals(user.getRole())) {
                res.sendRedirect(
                        res.encodeRedirectURL(
                                req.getContextPath() + "/login.jsp"
                        )
                );
                return;
            }
        }

        // Student profile (student only)
        if (uri.contains("/studentProfile")) {
            if (!"student".equals(user.getRole())) {
                res.sendRedirect(
                        res.encodeRedirectURL(
                                req.getContextPath() + "/login.jsp"
                        )
                );
                return;
            }
        }

        /* =====================
           4. ALLOW REQUEST
           ===================== */
        chain.doFilter(request, response);
    }
}
