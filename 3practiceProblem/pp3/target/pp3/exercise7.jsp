
<%@ page contentType="text/html;charset=UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<body>

    <h2>Student List</h2>

    <c:set var="students"
           value="${['Ayush', 'Rahul', 'Foram', 'Rohit', 'Priya']}" />

    <table border="1" cellpadding="8">

        <tr>
            <th>Sr. No.</th>
            <th>Student Name</th>
        </tr>

        <c:forEach var="student" items="${students}" varStatus="status">

            <tr>
                <td>${status.count}</td>
                <td><c:out value="${student}" /></td>
            </tr>

        </c:forEach>

    </table>

</body>
</html>
