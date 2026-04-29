package com.jobbridge.model;

import java.sql.Timestamp;

/**
 * Job.java - Model class for jobs table
 */
public class Job {

    private int       jobId;
    private int       companyId;
    private int       postedBy;
    private String    title;
    private String    description;
    private String    location;
    private String    jobType;
    private String    salaryRange;
    private String    skills;
    private boolean   isActive;
    private Timestamp postedAt;

    // Extra fields joined from companies table
    private String    companyName;
    private String    recruiterName;

    public Job() {}

    // Getters and Setters
    public int       getJobId()               { return jobId; }
    public void      setJobId(int id)         { this.jobId = id; }
    public int       getCompanyId()           { return companyId; }
    public void      setCompanyId(int id)     { this.companyId = id; }
    public int       getPostedBy()            { return postedBy; }
    public void      setPostedBy(int id)      { this.postedBy = id; }
    public String    getTitle()               { return title; }
    public void      setTitle(String t)       { this.title = t; }
    public String    getDescription()         { return description; }
    public void      setDescription(String d) { this.description = d; }
    public String    getLocation()            { return location; }
    public void      setLocation(String l)    { this.location = l; }
    public String    getJobType()             { return jobType; }
    public void      setJobType(String t)     { this.jobType = t; }
    public String    getSalaryRange()         { return salaryRange; }
    public void      setSalaryRange(String s) { this.salaryRange = s; }
    public String    getSkills()              { return skills; }
    public void      setSkills(String s)      { this.skills = s; }
    public boolean   isActive()               { return isActive; }
    public void      setActive(boolean a)     { this.isActive = a; }
    public Timestamp getPostedAt()            { return postedAt; }
    public void      setPostedAt(Timestamp t) { this.postedAt = t; }
    public String    getCompanyName()         { return companyName; }
    public void      setCompanyName(String n) { this.companyName = n; }
    public String    getRecruiterName()       { return recruiterName; }
    public void      setRecruiterName(String n){ this.recruiterName = n; }
}
