package com.jobbridge.servlet;

import com.jobbridge.dao.UserDAO;
import com.jobbridge.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * RegisterServlet.java
 * Handles new user registration (POST /register)
 */
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String fullName = req.getParameter("fullName").trim();
        String email    = req.getParameter("email").trim().toLowerCase();
        String password = req.getParameter("password");
        String phone    = req.getParameter("phone").trim();
        String role     = req.getParameter("role");     // candidate | recruiter
        String location = req.getParameter("location").trim();

        // Basic validation
        if (fullName.isEmpty() || email.isEmpty() || password.isEmpty()) {
            req.setAttribute("error", "All fields are required.");
            req.getRequestDispatcher("/register.jsp").forward(req, res);
            return;
        }

        // Check duplicate email
        if (userDAO.emailExists(email)) {
            req.setAttribute("error", "This email is already registered. Please login.");
            req.getRequestDispatcher("/register.jsp").forward(req, res);
            return;
        }

        // Hash password (simple SHA-256 here; use BCrypt in production)
        String hashedPassword = hashPassword(password);

        User newUser = new User(fullName, email, hashedPassword, phone, role, location);
        boolean success = userDAO.registerUser(newUser);

        if (success) {
            res.sendRedirect(req.getContextPath() + "/login.jsp?registered=true");
        } else {
            req.setAttribute("error", "Registration failed. Please try again.");
            req.getRequestDispatcher("/register.jsp").forward(req, res);
        }
    }

    // Simple hash — replace with BCrypt in production
    private String hashPassword(String password) {
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            return password; // Fallback (never do this in real production!)
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.getRequestDispatcher("/register.jsp").forward(req, res);
    }
}
