<%@ page import="java.util.*, model.Student" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registered Students</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #fff8f0; /* light orange background */
            margin: 0;
            padding: 0;
        }

        .container {
            max-width: 800px;
            margin: 50px auto;
            background-color: #ffedae; /* soft orange card */
            padding: 30px;
            border-radius: 15px;
            box-shadow: 0 6px 20px rgba(255, 165, 0, 0.4);
        }

        h2 {
            text-align: center;
            color: #ff6600;
            margin-bottom: 30px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        th, td {
            padding: 12px 15px;
            border: 1px solid #ffa500;
            text-align: left;
        }

        th {
            background-color: #ff6600;
            color: white;
        }

        tr:nth-child(even) {
            background-color: #fff2e6; /* lighter row color */
        }

        tr:hover {
            background-color: #ffd9b3; /* highlight row on hover */
        }
    </style>
</head>
<body>

<div class="container">
    <h2>Registered Students</h2>

    <%
    List<Student> list = (List<Student>) request.getAttribute("students");
    if (list == null || list.isEmpty()) {
    %>
        <p style="text-align:center; color:#ff6600;">No students found.</p>
    <%
    } else {
    %>

    <table>
        <tr>
            <th>Name</th>
            <th>Email</th>
            <th>Marks</th>
            <th>Course Preference</th>
        </tr>
        <%
        for(Student s : list) {
        %>
        <tr>
            <td><%= s.getName() %></td>
            <td><%= s.getEmail() %></td>
            <td><%= s.getMarks() %></td>
            <td><%= s.getCoursePref() %></td>
        </tr>
        <%
        }
        %>
    </table>

    <%
    }
    %>
</div>

</body>
</html>
