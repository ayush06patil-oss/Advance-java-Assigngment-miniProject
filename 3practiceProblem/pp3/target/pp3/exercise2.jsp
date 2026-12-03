
<%@ page contentType="text/html;charset=UTF-8" isELIgnored="false" %>

<html>
<body>

    <h2>Square and Cube Calculator</h2>

    <form method="get">
        Enter Number:
        <input type="number" name="num" required>
        <input type="submit" value="Calculate">
    </form>

    <%
        String value = request.getParameter("num");

        if (value != null) {
            int n = Integer.parseInt(value);
    %>

        <h3>Number: <%= n %></h3>
        <p>Square: <%= n * n %></p>
        <p>Cube: <%= n * n * n %></p>

    <%
        }
    %>

</body>
</html>
