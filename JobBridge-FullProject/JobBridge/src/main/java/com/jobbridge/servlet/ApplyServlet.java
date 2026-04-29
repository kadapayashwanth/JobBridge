package com.jobbridge.servlet;

import com.jobbridge.dao.ApplicationDAO;
import com.jobbridge.model.Application;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * ApplyServlet.java
 * POST /apply → Candidate submits a job application
 */
@WebServlet("/apply")
public class ApplyServlet extends HttpServlet {

    private final ApplicationDAO appDAO = new ApplicationDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // Must be logged in as candidate
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            res.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        int candidateId = (int) session.getAttribute("userId");
        int jobId       = Integer.parseInt(req.getParameter("jobId"));
        String cover    = req.getParameter("coverLetter");

        Application app = new Application();
        app.setJobId(jobId);
        app.setCandidateId(candidateId);
        app.setCoverLetter(cover);
        app.setResumePath(""); // Resume upload can be added as enhancement

        boolean success = appDAO.applyForJob(app);

        if (success) {
            res.sendRedirect(req.getContextPath() + "/jobs?id=" + jobId + "&applied=true");
        } else {
            // Either already applied or DB error
            res.sendRedirect(req.getContextPath() + "/jobs?id=" + jobId + "&error=already_applied");
        }
    }
}
