-- =============================================
-- JobBridge - Online Job Portal Database Schema
-- Author: Your Name
-- Database: MySQL 8.0+
-- =============================================

CREATE DATABASE IF NOT EXISTS jobbridge_db;
USE jobbridge_db;

-- =============================================
-- TABLE: users
-- =============================================
CREATE TABLE users (
    user_id     INT AUTO_INCREMENT PRIMARY KEY,
    full_name   VARCHAR(100) NOT NULL,
    email       VARCHAR(150) NOT NULL UNIQUE,
    password    VARCHAR(255) NOT NULL,   -- BCrypt hashed
    phone       VARCHAR(15),
    role        ENUM('candidate','recruiter','admin') DEFAULT 'candidate',
    location    VARCHAR(100),
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- =============================================
-- TABLE: companies
-- =============================================
CREATE TABLE companies (
    company_id   INT AUTO_INCREMENT PRIMARY KEY,
    recruiter_id INT NOT NULL,
    name         VARCHAR(150) NOT NULL,
    website      VARCHAR(255),
    description  TEXT,
    logo_url     VARCHAR(255),
    created_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (recruiter_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- =============================================
-- TABLE: jobs
-- =============================================
CREATE TABLE jobs (
    job_id       INT AUTO_INCREMENT PRIMARY KEY,
    company_id   INT NOT NULL,
    posted_by    INT NOT NULL,
    title        VARCHAR(200) NOT NULL,
    description  TEXT NOT NULL,
    location     VARCHAR(100),
    job_type     ENUM('Full-Time','Part-Time','Remote','Internship') NOT NULL,
    salary_range VARCHAR(80),
    skills       VARCHAR(500),
    is_active    TINYINT(1) DEFAULT 1,
    posted_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (company_id) REFERENCES companies(company_id) ON DELETE CASCADE,
    FOREIGN KEY (posted_by)  REFERENCES users(user_id) ON DELETE CASCADE
);

-- =============================================
-- TABLE: applications
-- =============================================
CREATE TABLE applications (
    app_id       INT AUTO_INCREMENT PRIMARY KEY,
    job_id       INT NOT NULL,
    candidate_id INT NOT NULL,
    cover_letter TEXT,
    resume_path  VARCHAR(255),
    status       ENUM('Applied','Review','Interview','Hired','Rejected') DEFAULT 'Applied',
    applied_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (job_id)       REFERENCES jobs(job_id) ON DELETE CASCADE,
    FOREIGN KEY (candidate_id) REFERENCES users(user_id) ON DELETE CASCADE,
    UNIQUE KEY unique_application (job_id, candidate_id)
);

-- =============================================
-- TABLE: saved_jobs
-- =============================================
CREATE TABLE saved_jobs (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    user_id      INT NOT NULL,
    job_id       INT NOT NULL,
    saved_at     TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (job_id)  REFERENCES jobs(job_id)  ON DELETE CASCADE,
    UNIQUE KEY unique_saved (user_id, job_id)
);

-- =============================================
-- SAMPLE DATA
-- =============================================
INSERT INTO users (full_name, email, password, role, location) VALUES
('Admin User',    'admin@jobbridge.com',   '$2a$10$examplehash1', 'admin',     'Bengaluru'),
('Rahul Singh',   'rahul@gmail.com',       '$2a$10$examplehash2', 'candidate', 'Bengaluru'),
('Priya HR',      'priya.hr@infosys.com',  '$2a$10$examplehash3', 'recruiter', 'Bengaluru');

INSERT INTO companies (recruiter_id, name, website, description) VALUES
(3, 'Infosys', 'https://infosys.com', 'Global IT services company'),
(3, 'Wipro',   'https://wipro.com',   'Leading technology services company');

INSERT INTO jobs (company_id, posted_by, title, description, location, job_type, salary_range, skills) VALUES
(1, 3, 'Java Backend Developer',
 'We are looking for a Java developer with Spring Boot experience to join our Bengaluru team.',
 'Bengaluru', 'Full-Time', '8 - 14 LPA', 'Java,Spring Boot,MySQL,REST API'),
(2, 3, 'Frontend Engineer',
 'Build modern UIs using React and JavaScript for our digital banking platform.',
 'Remote', 'Remote', '6 - 10 LPA', 'React,JavaScript,HTML,CSS');
