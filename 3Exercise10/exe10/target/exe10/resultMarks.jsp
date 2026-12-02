<%@ page contentType="text/html;charset=UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>All Student Marks</title>
</head>
<body>

    <h2>Student Marks Records</h2>

    <table border="1" cellpadding="8">
        <tr>
            <th>Name</th>
            <th>Roll</th>
            <th>Subject 1</th>
            <th>Subject 2</th>
            <th>Subject 3</th>
            <th>Total</th>
            <th>Percentage</th>
            <th>Result</th>
            <th>Actions</th>
        </tr>

        <c:forEach var="s" items="${students}">
            <tr>
                <td>${s.name}</td>
                <td>${s.roll}</td>
                <td>${s.m1}</td>
                <td>${s.m2}</td>
                <td>${s.m3}</td>
                <td>${s.total}</td>
                <td>${s.percentage}</td>
                <td>${s.result}</td>
                <td>
                    <a href="marks?action=edit&roll=${s.roll}">Edit</a>
                    |
                    <a href="marks?action=delete&roll=${s.roll}">Delete</a>
                </td>
            </tr>
        </c:forEach>
    </table>

    <br>
    <a href="marks.jsp">Add Student</a>

</body>
</html>
