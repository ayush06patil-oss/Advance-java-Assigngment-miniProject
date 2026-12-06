<%@ page contentType="text/html;charset=UTF-8" %>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
        <!DOCTYPE html>
        <html>

        <head>
            <title>Create account | CourseHub</title>
            <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
            <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
            <script src="${pageContext.request.contextPath}/js/app.js" defer></script>
        </head>

        <body class="auth-page">
            <main class="auth-layout">
                <section class="auth-aside">
                    <div class="brand"><span class="brand-mark">C</span> CourseHub</div>
                    <div>
                        <p class="eyebrow">YOUR LEARNING JOURNEY</p>
                        <h1>Make room for something new.</h1>
                        <p class="muted-light">Create your student account and discover courses that move you forward.
                        </p>
                    </div>
                    <div class="aside-foot">Simple registration. Smarter learning.</div>
                </section>
                <section class="auth-main">
                    <div class="auth-card">
                        <p class="eyebrow">GET STARTED</p>
                        <h2>Create your account</h2>
                        <p class="subtext">It takes less than a minute.</p>
                        <c:if test="${not empty error}">
                            <div class="alert error">${error}</div>
                        </c:if>
                        <form method="post" action="${pageContext.request.contextPath}/register"
                            class="stack-form validate-form"><label>Full name<input name="name" required minlength="2"
                                    placeholder="Your full name"></label><label>Email address<input type="email"
                                    name="email" required placeholder="you@college.edu"></label><label>Mobile
                                number<input name="mobile" required pattern="[0-9]{10}" maxlength="10"
                                    placeholder="10-digit mobile number"></label><label>Password<input type="password"
                                    name="password" required minlength="6"
                                    placeholder="At least 6 characters"></label><button
                                class="btn btn-primary full">Create account</button></form>
                        <p class="auth-switch">Already registered? <a
                                href="${pageContext.request.contextPath}/login.jsp">Sign in</a></p>
                    </div>
                </section>
            </main>
        </body>

        </html>