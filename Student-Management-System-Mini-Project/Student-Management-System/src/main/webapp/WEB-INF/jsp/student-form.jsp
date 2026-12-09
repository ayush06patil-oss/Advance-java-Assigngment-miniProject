<%@ page contentType="text/html;charset=UTF-8" %><%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html><head><title>Student form | CampusDesk</title><link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"></head><body><%@ include file="_header.jsp" %>
<main class="container narrow"><div class="hero"><div><p class="eyebrow">STUDENT RECORD</p><h1>${student.id==null?'Add student':'Edit student'}</h1><p class="muted">Enter student details and academic enrollment.</p></div><a class="btn secondary" href="${pageContext.request.contextPath}/students">← Back</a></div>
<section class="panel"><form method="post" action="${pageContext.request.contextPath}/students/save" class="form-grid"><input type="hidden" name="id" value="${student.id}">
<div class="field"><label>Full name</label><input name="name" value="${student.name}" required maxlength="100"></div>
<div class="field"><label>Email</label><input type="email" name="email" value="${student.email}" required></div>
<div class="field"><label>Phone</label><input name="phone" value="${student.phone}" required></div>
<div class="field"><label>CGPA (0–10)</label><input type="number" step="0.01" min="0" max="10" name="cgpa" value="${student.cgpa}"></div>
<div class="field"><label>Department</label><select name="departmentId"><option value="">Select department</option><c:forEach var="d" items="${departments}"><option value="${d.id}" ${student.department.id==d.id?'selected':''}>${d.name}</option></c:forEach></select></div>
<div class="field full-width"><label>Enroll in courses</label><div class="course-options"><c:forEach var="c" items="${courses}"><label class="check"><input type="checkbox" name="courseIds" value="${c.id}">${c.title}</label></c:forEach></div></div>
<div class="field full-width form-actions"><button class="btn primary">Save student</button><a class="btn secondary" href="${pageContext.request.contextPath}/students">Cancel</a></div></form></section></main></body></html>
