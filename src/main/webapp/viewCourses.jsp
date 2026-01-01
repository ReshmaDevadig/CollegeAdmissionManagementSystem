<%@ page import="java.util.*, model.Course" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Available Courses</title>
    <style>
        /* Orange Theme */
        body {
            font-family: Arial, sans-serif;
            background-color: #fff4e6; /* light orange background */
            color: #333;
            margin: 0;
            padding: 0;
        }

        h2 {
            background-color: #ff6600; /* bold orange header */
            color: white;
            text-align: center;
            padding: 20px 0;
            margin: 0;
        }

        .container {
            max-width: 700px;
            margin: 30px auto;
            padding: 20px;
            background-color: #fff8f0; /* slightly lighter orange */
            border-radius: 10px;
            box-shadow: 0 4px 8px rgba(0,0,0,0.1);
        }

        .course-card {
            padding: 15px 20px;
            margin: 10px 0;
            background-color: #fff1e0;
            border-left: 6px solid #ff6600;
            border-radius: 5px;
            font-size: 18px;
            transition: transform 0.2s ease;
        }

        .course-card:hover {
            transform: scale(1.02);
            background-color: #ffe3cc;
        }

        a {
            display: inline-block;
            margin-top: 20px;
            text-decoration: none;
            color: white;
            background-color: #ff6600;
            padding: 10px 20px;
            border-radius: 5px;
            transition: background-color 0.3s ease;
        }

        a:hover {
            background-color: #e65c00;
        }
    </style>
</head>
<body>
    <h2>Available Courses</h2>
    <div class="container">
        <%
        List<Course> list = (List<Course>) request.getAttribute("courses");

        if (list != null && !list.isEmpty()) {
            for (Course c : list) {
        %>
            <div class="course-card">
                <strong><%= c.getName() %></strong> | Cutoff: <%= c.getCutoff() %>
            </div>
        <%
            }
        } else {
        %>
            <p>No courses available at the moment.</p>
        <%
        }
        %>

        <a href="index.html">Back</a>
    </div>
</body>
</html>
