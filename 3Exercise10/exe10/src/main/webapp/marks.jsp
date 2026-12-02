
<html>
<head>
    <title>Student Marks Management</title>
</head>
<body>

    <h2>Student Marks Management</h2>

    <form action="marks" method="post">

        <input type="hidden" name="action" value="add">

        Student Name:
        <input type="text" name="name" required>
        <br><br>

        Roll Number:
        <input type="text" name="roll" required>
        <br><br>

        Subject 1:
        <input type="number" name="m1" min="0" max="100" required>
        <br><br>

        Subject 2:
        <input type="number" name="m2" min="0" max="100" required>
        <br><br>

        Subject 3:
        <input type="number" name="m3" min="0" max="100" required>
        <br><br>

        <button type="submit">Add Student</button>

    </form>

    <br>
    <a href="marks?action=list">View All Students</a>

</body>
</html>
