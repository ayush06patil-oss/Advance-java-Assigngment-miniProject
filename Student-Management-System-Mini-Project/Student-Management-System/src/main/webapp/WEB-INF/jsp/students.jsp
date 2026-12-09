<%@ page contentType="text/html;charset=UTF-8" %><%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html><head><title>Students | CampusDesk</title><link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"></head><body>
<%@ include file="_header.jsp" %><main class="container">
<div class="hero"><div><p class="eyebrow">ACADEMIC OVERVIEW</p><h1>Student directory</h1><p class="muted">Manage student records, academic departments and course enrollment.</p></div><a class="btn primary" href="${pageContext.request.contextPath}/students/new">＋ Add student</a></div>
<c:if test="${not empty message}"><div class="alert success">${message}</div></c:if>
<div class="stats"><div class="stat"><span>Total students</span><strong>${studentCount}</strong></div><div class="stat"><span>Departments</span><strong>${departments.size()}</strong></div><div class="stat"><span>Courses</span><strong>${courses.size()}</strong></div></div>
<section class="panel"><div class="panel-head"><div><h2>All students</h2><p class="muted">Search by name or email address.</p></div>
<form class="search" method="get" action="${pageContext.request.contextPath}/students"><input name="q" value="${q}" placeholder="Search students..."><button class="btn secondary">Search</button></form></div>
<div class="table-wrap"><table><thead><tr><th>Student</th><th>Email</th><th>Phone</th><th>Department</th><th>CGPA</th><th>Actions</th></tr></thead><tbody>
<c:forEach var="s" items="${students.content}"><tr><td><strong>${s.name}</strong><small>STU-${s.id}</small></td><td>${s.email}</td><td>${s.phone}</td><td><c:out value="${s.department.name}" default="Not assigned"/></td><td>${s.cgpa}</td><td class="actions"><a href="${pageContext.request.contextPath}/students/edit/${s.id}">Edit</a><form method="post" action="${pageContext.request.contextPath}/students/delete/${s.id}" onsubmit="return confirm('Delete this student?')"><button class="link danger">Delete</button></form></td></tr></c:forEach>
<c:if test="${empty students.content}"><tr><td colspan="6" class="empty">No students found. Add your first student.</td></tr></c:if>
</tbody></table></div>
<div class="pagination"><span>Page ${students.number+1} of ${students.totalPages==0?1:students.totalPages} · ${students.totalElements} records</span><div><c:if test="${students.hasPrevious()}"><a class="btn secondary" href="?q=${q}&page=${students.number-1}">← Previous</a></c:if><c:if test="${students.hasNext()}"><a class="btn secondary" href="?q=${q}&page=${students.number+1}">Next →</a></c:if></div></div>
</section></main></body></html>
