<%@ page contentType="text/html;charset=UTF-8" %>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
        <!DOCTYPE html>
        <html>

        <head>
            <title>My courses | CourseHub</title>
            <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
        </head>

        <body>
            <header class="topbar"><a class="brand" href="${pageContext.request.contextPath}/courses"><span
                        class="brand-mark">C</span> CourseHub</a>
                <nav><a href="${pageContext.request.contextPath}/courses">Explore courses</a><a class="active"
                        href="${pageContext.request.contextPath}/my-courses">My courses</a></nav>
                <div class="user-menu"><span
                        class="avatar">${sessionScope.user.name.substring(0,1)}</span><span>${sessionScope.user.name}</span><a
                        class="logout" href="${pageContext.request.contextPath}/logout">Log out</a></div>
            </header>
            <main class="container page-content">
                <p class="eyebrow">YOUR LEARNING SPACE</p>
                <h1 class="page-title">My courses</h1>
                <p class="subtext">All the courses you have successfully registered for.</p>
                <div class="course-grid compact-grid">
                    <c:forEach items="${courses}" var="course">
                        <article class="course-card">
                            <div class="course-top"><span class="course-icon">✓</span><span
                                    class="seat-pill">REGISTERED</span></div>
                            <h3>${course.name}</h3>
                            <p class="instructor">Instructor · ${course.instructor}</p>
                            <div class="course-meta"><span>◷ ${course.duration}
                                    weeks</span><span>${course.availableSeats} seats remaining</span></div>
                        </article>
                    </c:forEach>
                </div>
                <c:if test="${empty courses}">
                    <div class="empty-state">
                        <h3>Your learning journey is waiting</h3>
                        <p>You have not registered for any courses yet.</p><a class="btn btn-primary"
                            href="${pageContext.request.contextPath}/courses">Explore courses</a>
                    </div>
                </c:if>
            </main>
        </body>

        </html>