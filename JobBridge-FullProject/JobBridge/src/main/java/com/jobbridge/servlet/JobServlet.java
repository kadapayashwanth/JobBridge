package com.jobbridge.servlet;

import com.jobbridge.dao.JobDAO;
import com.jobbridge.model.Job;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * JobServlet.java
 * GET  /jobs          → List all / search jobs
 * GET  /jobs?id=X     → View single job detail
 * POST /jobs/post     → Recruiter posts a new job
 */
@WebServlet({"/jobs", "/jobs/post"})
public class JobServlet extends HttpServlet {

    private final JobDAO jobDAO = new JobDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String jobIdParam = req.getParameter("id");

        if (jobIdParam != null) {
            // Single job detail page
            int jobId = Integer.parseInt(jobIdParam);
            Job job   = jobDAO.getJobById(jobId);
            req.setAttribute("job", job);
            req.getRequestDispatcher("/jsp/jobDetail.jsp").forward(req, res);
        } else {
            // Search / list all
            String keyword = req.getParameter("keyword");
            String location = req.getParameter("location");
            String jobType  = req.getParameter("type");

            List<Job> jobs = (keyword != null || location != null || jobType != null)
                    ? jobDAO.searchJobs(keyword, location, jobType)
                    : jobDAO.getAllJobs();

            req.setAttribute("jobs",     jobs);
            req.setAttribute("keyword",  keyword);
            req.setAttribute("location", location);
            req.getRequestDispatcher("/jsp/jobList.jsp").forward(req, res);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // Only recruiters can post
        HttpSession session = req.getSession(false);
        if (session == null || !"recruiter".equals(session.getAttribute("userRole"))) {
            res.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        int postedBy = (int) session.getAttribute("userId");

        Job job = new Job();
        job.setCompanyId(Integer.parseInt(req.getParameter("companyId")));
        job.setPostedBy(postedBy);
        job.setTitle(req.getParameter("title").trim());
        job.setDescription(req.getParameter("description").trim());
        job.setLocation(req.getParameter("location").trim());
        job.setJobType(req.getParameter("jobType"));
        job.setSalaryRange(req.getParameter("salaryRange").trim());
        job.setSkills(req.getParameter("skills").trim());

        boolean success = jobDAO.postJob(job);

        if (success) {
            res.sendRedirect(req.getContextPath() + "/jobs?posted=true");
        } else {
            req.setAttribute("error", "Failed to post job. Please try again.");
            req.getRequestDispatcher("/jsp/postJob.jsp").forward(req, res);
        }
    }
}
