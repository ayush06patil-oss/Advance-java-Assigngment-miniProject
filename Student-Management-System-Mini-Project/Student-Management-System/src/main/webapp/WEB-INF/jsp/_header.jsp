<%@ page contentType="text/html;charset=UTF-8" %>
<header class="topbar"><a class="brand" href="${pageContext.request.contextPath}/students"><span class="brand-mark small">C</span> CampusDesk</a>
<nav><a href="${pageContext.request.contextPath}/students">Students</a><a href="${pageContext.request.contextPath}/departments">Departments</a><a href="${pageContext.request.contextPath}/courses">Courses</a></nav>
<div class="user-area">Signed in as <strong>${sessionScope.loggedInUser}</strong><a class="logout" href="${pageContext.request.contextPath}/logout">Logout ↗</a></div></header>
