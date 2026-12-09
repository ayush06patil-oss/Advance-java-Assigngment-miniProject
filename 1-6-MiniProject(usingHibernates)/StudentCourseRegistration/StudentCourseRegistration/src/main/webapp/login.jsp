<%@ page contentType="text/html;charset=UTF-8" %>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
        <!DOCTYPE html>
        <html>

        <head>
            <title>Login | CourseHub</title>
            <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
        </head>

        <body class="auth-page">
            <main class="auth-layout">
                <section class="auth-aside">
                    <div class="brand"><span class="brand-mark">C</span> CourseHub</div>
                    <div>
                        <p class="eyebrow">LEARN. GROW. ACHIEVE.</p>
                        <h1>Your next chapter starts with the right course.</h1>
                        <p class="muted-light">Explore courses, reserve your seat and keep your learning journey
                            organised.</p>
                    </div>
                    <div class="aside-foot">Student Course Registration Portal</div>
                </section>
                <section class="auth-main">
                    <div class="auth-card">
                        <p class="eyebrow">WELCOME BACK</p>
                        <h2>Sign in to your account</h2>
                        <p class="subtext">Enter your details to continue.</p>
                        <c:if test="${not empty param.message}">
                            <div class="alert success">${param.message}</div>
                        </c:if>
                        <c:if test="${not empty error}">
                            <div class="alert error">${error}</div>
                        </c:if>
                        <form method="post" action="${pageContext.request.contextPath}/login" class="stack-form">
                            <label>Email address<input type="email" name="email" placeholder="you@college.edu"
                                    required></label><label>Password<input type="password" name="password"
                                    placeholder="Enter your password" required></label><button
                                class="btn btn-primary full">Sign in</button></form>
                        <p class="auth-switch">New to CourseHub? <a
                                href="${pageContext.request.contextPath}/register.jsp">Create an account</a></p>
                        <div class="demo-box"><strong>Admin demo</strong><span>Email:
                                admin@college.com</span><span>Password: admin123</span></div>
                    </div>
                </section>
            </main>
        </body>

        </html>