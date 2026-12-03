
<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<body>

    <h2>Student Session Example</h2>

    <%
        String name = request.getParameter("name");

        if (name != null && !name.trim().isEmpty()) {
            session.setAttribute("studentName", name);
        }
    %>

    <form method="get">
        Enter Student Name:
        <input type="text" name="name" required>
        <input type="submit" value="Save in Session">
    </form>

    <h3>
        Student Name:
        <%= session.getAttribute("studentName") != null
            ? session.getAttribute("studentName") : "Not entered" %>
    </h3>

</body>
</html>
