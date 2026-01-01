<%@ page import="java.util.*, dao.CourseDAO, model.Course" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Register Student</title>
    <style>
        /* Orange Theme */
        body {
            font-family: Arial, sans-serif;
            background-color: #fff4e6;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
            margin: 0;
        }

        .container {
            background-color: #fff8f0;
            padding: 30px 40px;
            border-radius: 12px;
            box-shadow: 0 4px 12px rgba(0,0,0,0.1);
            max-width: 400px;
            width: 100%;
        }

        h2 {
            background-color: #ff6600;
            color: white;
            text-align: center;
            padding: 15px 0;
            border-radius: 10px;
            margin-top: 0;
            margin-bottom: 25px;
        }

        label { display: block; font-weight: bold; margin-bottom: 5px; }
        input[type="text"], input[type="email"], input[type="number"], select {
            width: 100%; padding: 10px; margin-bottom: 20px; border: 1px solid #ffcc99; border-radius: 5px; font-size: 16px;
        }

        button {
            width: 100%; padding: 12px; background-color: #ff6600; color: white; border: none; border-radius: 5px; font-size: 16px; cursor: pointer; font-weight: bold;
            transition: background-color 0.3s ease;
        }

        button:hover { background-color: #e65c00; }
        a { display: block; text-align: center; margin-top: 20px; text-decoration: none; color: #ff6600; font-weight: bold; }
        a:hover { color: #e65c00; }
    </style>
</head>
<body>
    <div class="container">
        <h2>Register Student</h2>
        <form action="registerStudent" method="post">
            <label for="name">Student Name:</label>
            <input type="text" name="name" id="name" required>

            <label for="email">Email:</label>
            <input type="email" name="email" id="email" required>

            <label for="marks">Marks:</label>
            <input type="number" name="marks" id="marks" required>

            <label for="course">Preferred Course:</label>
            <select name="course" id="course" required>
                <option value="">-- Select Course --</option>
                <%
                    List<Course> courses = new ArrayList<>();
                    try {
                        courses = new CourseDAO().getAllCourses();
                    } catch (Exception e) {
                        out.println("<option value=''>Error loading courses</option>");
                        e.printStackTrace();
                    }
                    if (courses.isEmpty()) {
                        out.println("<option value=''>No courses available</option>");
                    } else {
                        for (Course c : courses) {
                %>
                    <option value="<%= c.getName() %>"><%= c.getName() %> (Cutoff: <%= c.getCutoff() %>)</option>
                <%
                        }
                    }
                %>
            </select>

            <button type="submit">Register Student</button>
        </form>
        <a href="index.html">Back to Home</a>
    </div>
</body>
</html>
