# 🚀 JobBridge – Online Job Portal System

A full-stack web application built with **Java Servlets**, **JSP**, **JDBC**, and **MySQL**.
Designed for resume projects — production-quality code that recruiters take seriously.

---

## 📌 Features

| Feature | Description |
|---|---|
| 🔐 User Auth | Register & Login with role-based access (Candidate / Recruiter / Admin) |
| 💼 Job Listings | Browse, search, and filter jobs by keyword, location, and type |
| 📝 Apply for Jobs | Submit applications with cover letter |
| 📊 Admin Dashboard | View total users, jobs, and applications in real time |
| 📋 Recruiter Panel | Post new jobs, view applicants, update application status |
| 👤 Candidate Profile | Track your applied jobs and saved listings |
| 🔍 Smart Search | Search by title, skill, company, location, and job type |

---

## 🛠 Tech Stack

- **Backend:** Java 11, Servlets, JSP, JDBC
- **Frontend:** HTML5, CSS3, JavaScript, JSTL
- **Database:** MySQL 8.0
- **Server:** Apache Tomcat 9
- **Build Tool:** Maven 3.x

---

## 📁 Project Structure

```
JobBridge/
├── src/main/
│   ├── java/com/jobbridge/
│   │   ├── dao/           ← Database Access Objects (JDBC queries)
│   │   │   ├── UserDAO.java
│   │   │   ├── JobDAO.java
│   │   │   └── ApplicationDAO.java
│   │   ├── model/         ← Plain Java model classes
│   │   │   ├── User.java
│   │   │   ├── Job.java
│   │   │   └── Application.java
│   │   ├── servlet/       ← HTTP request handlers
│   │   │   ├── RegisterServlet.java
│   │   │   ├── LoginServlet.java
│   │   │   ├── JobServlet.java
│   │   │   ├── ApplyServlet.java
│   │   │   └── DashboardServlet.java
│   │   └── util/
│   │       └── DBConnection.java  ← MySQL JDBC connection manager
│   └── webapp/
│       ├── css/style.css
│       ├── js/
│       ├── jsp/           ← JSP view pages
│       │   ├── jobList.jsp
│       │   ├── jobDetail.jsp
│       │   ├── postJob.jsp
│       │   └── adminDashboard.jsp
│       ├── WEB-INF/web.xml
│       ├── index.jsp      ← Homepage
│       ├── login.jsp
│       └── register.jsp
├── sql/
│   └── jobbridge_schema.sql   ← Complete database schema + sample data
└── pom.xml                    ← Maven dependencies
```

---

## ⚙️ Setup & Run Locally

### Prerequisites
- Java JDK 11+
- Apache Tomcat 9
- MySQL 8.0+
- Maven 3.x
- IDE: IntelliJ IDEA or Eclipse

### Step 1 — Clone the repo
```bash
git clone https://github.com/YOUR_USERNAME/JobBridge.git
cd JobBridge
```

### Step 2 — Set up the database
```bash
mysql -u root -p
```
```sql
SOURCE sql/jobbridge_schema.sql;
```

### Step 3 — Configure DB connection
Open `src/main/java/com/jobbridge/util/DBConnection.java` and update:
```java
private static final String PASSWORD = "your_mysql_password";
```

### Step 4 — Build with Maven
```bash
mvn clean package
```
This generates `target/JobBridge.war`

### Step 5 — Deploy to Tomcat
Copy `target/JobBridge.war` into Tomcat's `webapps/` folder, then start Tomcat:
```bash
# On Linux/Mac:
$CATALINA_HOME/bin/startup.sh

# On Windows:
%CATALINA_HOME%\bin\startup.bat
```

### Step 6 — Open in browser
```
http://localhost:8080/JobBridge/
```

---

## 🧑‍💼 Test Credentials

| Role | Email | Password |
|---|---|---|
| Admin | admin@jobbridge.com | admin123 |
| Recruiter | priya.hr@infosys.com | recruiter123 |
| Candidate | rahul@gmail.com | candidate123 |

---

## 🗄️ Database Schema (ERD Summary)

```
users ──< companies
users ──< jobs (posted_by)
jobs  ──< applications
users ──< applications (candidate_id)
users ──< saved_jobs
jobs  ──< saved_jobs
```

---

## 📸 Screenshots

> Add screenshots of homepage, job listing, apply modal, and admin dashboard here.

---

## 📄 License
MIT — free to use for personal and academic projects.
