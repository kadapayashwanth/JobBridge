package com.jobbridge.dao;

import com.jobbridge.model.Application;
import com.jobbridge.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * ApplicationDAO.java
 * Handles all database operations for job applications.
 */
public class ApplicationDAO {

    // ──────────────────────────────────────────────
    // APPLY for a job
    // ──────────────────────────────────────────────
    public boolean applyForJob(Application app) {
        String sql = "INSERT INTO applications (job_id, candidate_id, cover_letter, resume_path) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, app.getJobId());
            ps.setInt(2, app.getCandidateId());
            ps.setString(3, app.getCoverLetter());
            ps.setString(4, app.getResumePath());

            return ps.executeUpdate() > 0;

        } catch (SQLIntegrityConstraintViolationException e) {
            // Duplicate application (same user + same job)
            return false;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ──────────────────────────────────────────────
    // GET all applications of a candidate
    // ──────────────────────────────────────────────
    public List<Application> getApplicationsByCandidate(int candidateId) {
        List<Application> list = new ArrayList<>();
        String sql = "SELECT a.*, j.title AS job_title, c.name AS company_name " +
                     "FROM applications a " +
                     "JOIN jobs j ON a.job_id = j.job_id " +
                     "JOIN companies c ON j.company_id = c.company_id " +
                     "WHERE a.candidate_id = ? ORDER BY a.applied_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, candidateId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapApplication(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ──────────────────────────────────────────────
    // GET all applications for a specific job (recruiter view)
    // ──────────────────────────────────────────────
    public List<Application> getApplicationsByJob(int jobId) {
        List<Application> list = new ArrayList<>();
        String sql = "SELECT a.*, j.title AS job_title, c.name AS company_name, " +
                     "u.full_name AS candidate_name, u.email AS candidate_email " +
                     "FROM applications a " +
                     "JOIN jobs j ON a.job_id = j.job_id " +
                     "JOIN companies c ON j.company_id = c.company_id " +
                     "JOIN users u ON a.candidate_id = u.user_id " +
                     "WHERE a.job_id = ? ORDER BY a.applied_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, jobId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapApplication(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ──────────────────────────────────────────────
    // UPDATE application status (admin/recruiter)
    // ──────────────────────────────────────────────
    public boolean updateStatus(int appId, String status) {
        String sql = "UPDATE applications SET status = ? WHERE app_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, appId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ──────────────────────────────────────────────
    // GET total applications count (admin dashboard)
    // ──────────────────────────────────────────────
    public int getTotalApplications() {
        String sql = "SELECT COUNT(*) FROM applications";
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
    // HELPER: Map ResultSet → Application object
    // ──────────────────────────────────────────────
    private Application mapApplication(ResultSet rs) throws SQLException {
        Application a = new Application();
        a.setAppId(rs.getInt("app_id"));
        a.setJobId(rs.getInt("job_id"));
        a.setCandidateId(rs.getInt("candidate_id"));
        a.setCoverLetter(rs.getString("cover_letter"));
        a.setResumePath(rs.getString("resume_path"));
        a.setStatus(rs.getString("status"));
        a.setAppliedAt(rs.getTimestamp("applied_at"));
        a.setJobTitle(rs.getString("job_title"));
        a.setCompanyName(rs.getString("company_name"));
        try { a.setCandidateName(rs.getString("candidate_name")); } catch (SQLException ignored) {}
        try { a.setCandidateEmail(rs.getString("candidate_email")); } catch (SQLException ignored) {}
        return a;
    }
}
