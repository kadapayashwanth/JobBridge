package com.jobbridge.dao;

import com.jobbridge.model.Job;
import com.jobbridge.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * JobDAO.java
 * Handles all database operations for the jobs table.
 */
public class JobDAO {

    // ──────────────────────────────────────────────
    // POST a new job
    // ──────────────────────────────────────────────
    public boolean postJob(Job job) {
        String sql = "INSERT INTO jobs (company_id, posted_by, title, description, location, job_type, salary_range, skills) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, job.getCompanyId());
            ps.setInt(2, job.getPostedBy());
            ps.setString(3, job.getTitle());
            ps.setString(4, job.getDescription());
            ps.setString(5, job.getLocation());
            ps.setString(6, job.getJobType());
            ps.setString(7, job.getSalaryRange());
            ps.setString(8, job.getSkills());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ──────────────────────────────────────────────
    // GET all active jobs (with company name)
    // ──────────────────────────────────────────────
    public List<Job> getAllJobs() {
        List<Job> jobs = new ArrayList<>();
        String sql = "SELECT j.*, c.name AS company_name, u.full_name AS recruiter_name " +
                     "FROM jobs j " +
                     "JOIN companies c ON j.company_id = c.company_id " +
                     "JOIN users u ON j.posted_by = u.user_id " +
                     "WHERE j.is_active = 1 ORDER BY j.posted_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                jobs.add(mapJob(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return jobs;
    }

    // ──────────────────────────────────────────────
    // SEARCH jobs by keyword and/or location
    // ──────────────────────────────────────────────
    public List<Job> searchJobs(String keyword, String location, String jobType) {
        List<Job> jobs = new ArrayList<>();

        StringBuilder sql = new StringBuilder(
            "SELECT j.*, c.name AS company_name, u.full_name AS recruiter_name " +
            "FROM jobs j " +
            "JOIN companies c ON j.company_id = c.company_id " +
            "JOIN users u ON j.posted_by = u.user_id " +
            "WHERE j.is_active = 1 "
        );

        List<Object> params = new ArrayList<>();

        if (keyword != null && !keyword.isEmpty()) {
            sql.append("AND (j.title LIKE ? OR j.skills LIKE ? OR c.name LIKE ?) ");
            params.add("%" + keyword + "%");
            params.add("%" + keyword + "%");
            params.add("%" + keyword + "%");
        }
        if (location != null && !location.isEmpty()) {
            sql.append("AND j.location LIKE ? ");
            params.add("%" + location + "%");
        }
        if (jobType != null && !jobType.isEmpty()) {
            sql.append("AND j.job_type = ? ");
            params.add(jobType);
        }

        sql.append("ORDER BY j.posted_at DESC");

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                jobs.add(mapJob(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return jobs;
    }

    // ──────────────────────────────────────────────
    // GET single job by ID
    // ──────────────────────────────────────────────
    public Job getJobById(int jobId) {
        String sql = "SELECT j.*, c.name AS company_name, u.full_name AS recruiter_name " +
                     "FROM jobs j " +
                     "JOIN companies c ON j.company_id = c.company_id " +
                     "JOIN users u ON j.posted_by = u.user_id " +
                     "WHERE j.job_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, jobId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapJob(rs);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // ──────────────────────────────────────────────
    // GET total jobs count (for admin dashboard)
    // ──────────────────────────────────────────────
    public int getTotalJobs() {
        String sql = "SELECT COUNT(*) FROM jobs WHERE is_active = 1";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    // ──────────────────────────────────────────────
    // HELPER: Map ResultSet → Job object
    // ──────────────────────────────────────────────
    private Job mapJob(ResultSet rs) throws SQLException {
        Job job = new Job();
        job.setJobId(rs.getInt("job_id"));
        job.setCompanyId(rs.getInt("company_id"));
        job.setPostedBy(rs.getInt("posted_by"));
        job.setTitle(rs.getString("title"));
        job.setDescription(rs.getString("description"));
        job.setLocation(rs.getString("location"));
        job.setJobType(rs.getString("job_type"));
        job.setSalaryRange(rs.getString("salary_range"));
        job.setSkills(rs.getString("skills"));
        job.setActive(rs.getBoolean("is_active"));
        job.setPostedAt(rs.getTimestamp("posted_at"));
        job.setCompanyName(rs.getString("company_name"));
        job.setRecruiterName(rs.getString("recruiter_name"));
        return job;
    }
}
