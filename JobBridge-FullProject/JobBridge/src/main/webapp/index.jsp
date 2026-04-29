<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>JobBridge – Find Your Dream Job</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<%-- NAVBAR --%>
<nav class="navbar">
    <a href="index.jsp" class="logo">Job<span>Bridge</span></a>
    <div class="nav-links">
        <a href="jobs">Browse Jobs</a>
        <c:choose>
            <c:when test="${not empty sessionScope.loggedInUser}">
                <a href="profile.jsp">Profile</a>
                <a href="logout">Logout (${sessionScope.userName})</a>
            </c:when>
            <c:otherwise>
                <a href="login.jsp">Login</a>
                <a href="register" class="btn-nav">Register Free</a>
            </c:otherwise>
        </c:choose>
    </div>
</nav>

<%-- HERO --%>
<section class="hero">
    <h1>Find Your Dream Job Today</h1>
    <p>Over 10,000+ jobs from top companies across India</p>
    <form action="jobs" method="get" class="search-bar">
        <input type="text"   name="keyword"  placeholder="Job title, skill, or company..." />
        <input type="text"   name="location" placeholder="City or Remote..." />
        <select name="type">
            <option value="">All Types</option>
            <option>Full-Time</option>
            <option>Remote</option>
            <option>Internship</option>
            <option>Part-Time</option>
        </select>
        <button type="submit">Search Jobs</button>
    </form>
</section>

<%-- STATS --%>
<section class="stats-row">
    <div class="stat"><span class="num">12,480</span><span class="lbl">Jobs Live</span></div>
    <div class="stat"><span class="num">3,200+</span><span class="lbl">Companies</span></div>
    <div class="stat"><span class="num">85,000+</span><span class="lbl">Candidates</span></div>
    <div class="stat"><span class="num">9,400</span><span class="lbl">Hired This Month</span></div>
</section>

<%-- CATEGORIES --%>
<section class="content">
    <h2 class="section-title">Browse by Category</h2>
    <div class="categories">
        <a href="jobs?keyword=java"    class="cat-card">💻 Software Dev<br><small>2,840 Jobs</small></a>
        <a href="jobs?keyword=data"    class="cat-card">📊 Data & Analytics<br><small>1,560 Jobs</small></a>
        <a href="jobs?keyword=design"  class="cat-card">🎨 UI/UX Design<br><small>980 Jobs</small></a>
        <a href="jobs?keyword=android" class="cat-card">📱 Mobile Dev<br><small>740 Jobs</small></a>
    </div>
</section>

<footer class="footer">
    <p>© 2026 JobBridge. Built with Java Servlets + JSP + MySQL.</p>
</footer>

</body>
</html>
