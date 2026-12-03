
<%@ page contentType="text/html;charset=UTF-8" isELIgnored="false" %>


<html>
<head>
    <title>Edit Student Marks</title>
</head>
<body>

    <h2>Edit Student Marks</h2>

    <form action="marks" method="post">

        <input type="hidden" name="action" value="update">

        <input type="hidden" name="roll" value="${student.roll}">

        Student Name: ${student.name}
        <br><br>

        Subject 1:
        <input type="number" name="m1"
               value="${student.m1}" min="0" max="100" required>
        <br><br>

        Subject 2:
        <input type="number" name="m2"
               value="${student.m2}" min="0" max="100" required>
        <br><br>

        Subject 3:
        <input type="number" name="m3"
               value="${student.m3}" min="0" max="100" required>
        <br><br>

        <button type="submit">Update Marks</button>

    </form>

</body>
</html>
