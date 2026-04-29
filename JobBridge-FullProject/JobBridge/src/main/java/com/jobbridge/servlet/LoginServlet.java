package com.jobbridge.servlet;

import com.jobbridge.dao.UserDAO;
import com.jobbridge.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * LoginServlet.java
 * Handles user login (POST /login)
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String email    = req.getParameter("email").trim().toLowerCase();
        String password = req.getParameter("password");

        User user = userDAO.getUserByEmail(email);

        if (user == null || !hashPassword(password).equals(user.getPassword())) {
            req.setAttribute("error", "Invalid email or password.");
            req.getRequestDispatcher("/login.jsp").forward(req, res);
            return;
        }

        // Create session
        HttpSession session = req.getSession();
        session.setAttribute("loggedInUser", user);
        session.setAttribute("userId",   user.getUserId());
        session.setAttribute("userRole", user.getRole());
        session.setAttribute("userName", user.getFullName());
        session.setMaxInactiveInterval(30 * 60); // 30 minutes

        // Redirect based on role
        switch (user.getRole()) {
            case "admin":
                res.sendRedirect(req.getContextPath() + "/admin/dashboard.jsp");
                break;
            case "recruiter":
                res.sendRedirect(req.getContextPath() + "/recruiter/dashboard.jsp");
                break;
            default:
                res.sendRedirect(req.getContextPath() + "/jobs");
                break;
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.getRequestDispatcher("/login.jsp").forward(req, res);
    }

    private String hashPassword(String password) {
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            return password;
        }
    }
}
