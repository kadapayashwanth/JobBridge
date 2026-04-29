package com.jobbridge.servlet;

import com.jobbridge.dao.ApplicationDAO;
import com.jobbridge.dao.JobDAO;
import com.jobbridge.dao.UserDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * DashboardServlet.java
 * GET /admin/dashboard → Admin overview with totals
 *
 * Also handles status update:
 * POST /admin/updateStatus → Recruiter changes application status
 */
@WebServlet({"/admin/dashboard", "/admin/updateStatus"})
public class DashboardServlet extends HttpServlet {

    private final UserDAO        userDAO = new UserDAO();
    private final JobDAO         jobDAO  = new JobDAO();
    private final ApplicationDAO appDAO  = new ApplicationDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // Auth check
        HttpSession session = req.getSession(false);
        if (session == null || !"admin".equals(session.getAttribute("userRole"))) {
            res.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        req.setAttribute("totalUsers",        userDAO.getTotalUsers());
        req.setAttribute("totalJobs",         jobDAO.getTotalJobs());
        req.setAttribute("totalApplications", appDAO.getTotalApplications());

        req.getRequestDispatcher("/jsp/adminDashboard.jsp").forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        String role = (session != null) ? (String) session.getAttribute("userRole") : "";

        if (!"admin".equals(role) && !"recruiter".equals(role)) {
            res.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        int    appId  = Integer.parseInt(req.getParameter("appId"));
        String status = req.getParameter("status");

        appDAO.updateStatus(appId, status);
        res.sendRedirect(req.getHeader("Referer")); // Go back to previous page
    }
}
