<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html><html><head><title>Login | CampusDesk</title><link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"></head>
<body class="login-page"><main class="login-card"><div class="brand-mark">C</div><p class="eyebrow">CAMPUSDESK • COLLEGE PORTAL</p><h1>Welcome back</h1><p class="muted">Sign in to manage students, departments and courses.</p>
<% if(request.getAttribute("error")!=null){ %><div class="alert error"><%= request.getAttribute("error") %></div><% } %>
<form method="post" action="${pageContext.request.contextPath}/login">
<label>Username</label><input name="username" value="${remembered}" required placeholder="Enter username">
<label>Password</label><input type="password" name="password" required placeholder="Enter password">
<label class="check"><input type="checkbox" name="remember" value="on"> Remember my username</label>
<button class="btn primary full">Sign in</button></form><p class="hint">Demo: student / java123</p></main></body></html>
