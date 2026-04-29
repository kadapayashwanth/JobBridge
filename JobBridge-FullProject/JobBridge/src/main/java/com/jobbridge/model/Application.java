package com.jobbridge.model;

import java.sql.Timestamp;

/**
 * Application.java - Model class for applications table
 */
public class Application {

    private int       appId;
    private int       jobId;
    private int       candidateId;
    private String    coverLetter;
    private String    resumePath;
    private String    status;   // Applied | Review | Interview | Hired | Rejected
    private Timestamp appliedAt;

    // Joined fields
    private String    jobTitle;
    private String    companyName;
    private String    candidateName;
    private String    candidateEmail;

    public Application() {}

    // Getters and Setters
    public int       getAppId()                  { return appId; }
    public void      setAppId(int id)            { this.appId = id; }
    public int       getJobId()                  { return jobId; }
    public void      setJobId(int id)            { this.jobId = id; }
    public int       getCandidateId()            { return candidateId; }
    public void      setCandidateId(int id)      { this.candidateId = id; }
    public String    getCoverLetter()            { return coverLetter; }
    public void      setCoverLetter(String c)    { this.coverLetter = c; }
    public String    getResumePath()             { return resumePath; }
    public void      setResumePath(String r)     { this.resumePath = r; }
    public String    getStatus()                 { return status; }
    public void      setStatus(String s)         { this.status = s; }
    public Timestamp getAppliedAt()              { return appliedAt; }
    public void      setAppliedAt(Timestamp t)   { this.appliedAt = t; }
    public String    getJobTitle()               { return jobTitle; }
    public void      setJobTitle(String t)       { this.jobTitle = t; }
    public String    getCompanyName()            { return companyName; }
    public void      setCompanyName(String n)    { this.companyName = n; }
    public String    getCandidateName()          { return candidateName; }
    public void      setCandidateName(String n)  { this.candidateName = n; }
    public String    getCandidateEmail()         { return candidateEmail; }
    public void      setCandidateEmail(String e) { this.candidateEmail = e; }
}
