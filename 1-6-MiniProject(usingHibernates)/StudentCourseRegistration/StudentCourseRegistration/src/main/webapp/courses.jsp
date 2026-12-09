<%@ page contentType="text/html;charset=UTF-8" %>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
        <!DOCTYPE html>
        <html>

        <head>
            <title>Explore courses | CourseHub</title>
            <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
            <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
            <script src="${pageContext.request.contextPath}/js/app.js" defer></script>
        </head>

        <body>
            <header class="topbar">
                <a class="brand" href="${pageContext.request.contextPath}/courses">
                    <span class="brand-mark">C</span>
                    CourseHub
                </a>
                <nav>
                    <a class="active" href="${pageContext.request.contextPath}/courses">Explore courses</a>
                    <a href="${pageContext.request.contextPath}/my-courses">My courses</a>
                </nav>
                <div class="user-menu">
                    <span class="avatar">${sessionScope.user.name.substring(0,1)}</span>
                    <span>${sessionScope.user.name}</span><a class="logout"
                        href="${pageContext.request.contextPath}/logout">Log out</a>
                </div>
            </header>
            <main class="container">
                <section class="hero">
                    <div>
                        <p class="eyebrow">YOUR NEXT SKILL STARTS HERE</p>
                        <h1>Find a course.<br><span>Build your future.</span></h1>
                        <p class="hero-copy">Explore the courses available at your college and reserve your seat in a
                            few clicks.</p>
                    </div>
                    <div class="hero-art">
                        <div class="art-circle">✦</div>
                        <div class="art-card"><span>LEARNING PATH</span><strong>One course<br>at a
                                time.</strong><small>Keep moving forward →</small>
                        </div>
                    </div>
                </section>
                <c:if test="${not empty sessionScope.flash}">
                    <div class="alert success">${sessionScope.flash}
                        <c:remove var="flash" scope="session" />
                    </div>
                </c:if>
                <div class="section-heading">
                    <div>
                        <p class="eyebrow">COURSE CATALOGUE</p>
                        <h2>Available courses</h2>
                        <p class="subtext">Choose what you want to learn next.</p>
                    </div>
                    <form class="search-form" method="get"><input name="search" value="${param.search}"
                            placeholder="Search courses or instructor"><select name="sort">
                            <option value="name">Sort: A–Z</option>
                            <option value="duration" ${param.sort=='duration' ?'selected':''}>Duration</option>
                        </select><button class="btn btn-dark">Search</button></form>
                </div>
                <div class="course-grid">
                    <c:forEach items="${courses}" var="course">
                        <article class="course-card">
                            <div class="course-top"><span class="course-icon">✧</span><span
                                    class="seat-pill ${course.availableSeats==0?'sold-out':''}">${course.availableSeats}
                                    seats left</span></div>
                            <p class="course-label">COLLEGE COURSE</p>
                            <h3>${course.name}</h3>
                            <p class="instructor">Instructor · ${course.instructor}</p>
                            <div class="course-meta"><span>◷ ${course.duration} weeks</span><span>♧ ${course.totalSeats}
                                    total seats</span></div>
                            <form method="post" action="${pageContext.request.contextPath}/courses"><input type="hidden"
                                    name="courseId" value="${course.id}"><button
                                    class="btn ${course.availableSeats==0?'btn-disabled':'btn-primary'} full"
                                    ${course.availableSeats==0?'disabled':''}>${course.availableSeats==0?'Fully
                                    booked':'Register for course'}</button></form>
                        </article>
                    </c:forEach>
                </div>
                <c:if test="${empty courses}">
                    <div class="empty-state">
                        <h3>No courses found</h3>
                        <p>Try another search term.</p>
                    </div>
                </c:if>
            </main>
            <footer class="footer">© 2026 CourseHub · Student Course Registration System</footer>
        </body>

        </html>