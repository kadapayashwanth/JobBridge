<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core"      prefix="c"   %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"  %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Browse Jobs – JobBridge</title>
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>

<jsp:include page="/navbar.jsp" />

<div class="content">
    <h2 class="section-title">
        <c:choose>
            <c:when test="${not empty keyword}">Results for "<strong>${keyword}</strong>"</c:when>
            <c:otherwise>All Jobs</c:otherwise>
        </c:choose>
        <span style="font-size:14px;color:#6b7280;font-weight:400">(${fn:length(jobs)} found)</span>
    </h2>

    <%-- Filter bar --%>
    <form action="jobs" method="get" class="filter-form">
        <input type="text"   name="keyword"  value="${keyword}"  placeholder="Search keyword..." />
        <input type="text"   name="location" value="${location}" placeholder="Location..." />
        <select name="type">
            <option value="">All Types</option>
            <option ${param.type == 'Full-Time'  ? 'selected' : ''}>Full-Time</option>
            <option ${param.type == 'Remote'     ? 'selected' : ''}>Remote</option>
            <option ${param.type == 'Internship' ? 'selected' : ''}>Internship</option>
            <option ${param.type == 'Part-Time'  ? 'selected' : ''}>Part-Time</option>
        </select>
        <button type="submit">Filter</button>
        <a href="jobs" class="btn-outline">Clear</a>
    </form>

    <%-- Job Cards --%>
    <div class="jobs-grid">
        <c:forEach var="job" items="${jobs}">
            <div class="job-card">
                <div class="company-row">
                    <div class="company-logo">${fn:substring(job.companyName, 0, 2)}</div>
                    <div>
                        <div class="job-title">${job.title}</div>
                        <div class="company-name">${job.companyName} · ${job.location}</div>
                    </div>
                </div>
                <div class="job-meta">
                    <span class="badge badge-blue">${job.jobType}</span>
                    <c:forEach var="skill" items="${fn:split(job.skills, ',')}">
                        <span class="badge badge-amber">${fn:trim(skill)}</span>
                    </c:forEach>
                </div>
                <div class="salary">${job.salaryRange}</div>
                <div class="card-actions">
                    <a href="jobs?id=${job.jobId}" class="btn-primary">View & Apply</a>
                </div>
            </div>
        </c:forEach>

        <c:if test="${empty jobs}">
            <div style="grid-column:1/-1;text-align:center;padding:3rem;color:#6b7280">
                No jobs found. Try different keywords.
            </div>
        </c:if>
    </div>
</div>

<jsp:include page="/footer.jsp" />
</body>
</html>
