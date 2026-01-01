package service;

import java.util.*;
import dao.*;
import model.*;

public class AdmissionService {

    private StudentDAO studentDAO = new StudentDAO();
    private CourseDAO courseDAO = new CourseDAO();
    private ApplicationDAO appDAO = new ApplicationDAO();

    public void generateAdmissions() {

        List<Student> students = studentDAO.getAllStudents();
        List<Course> courses = courseDAO.getAllCourses();

        if (students.isEmpty()) {
            System.out.println("No students found. Cannot generate admissions.");
            return;
        }
        if (courses.isEmpty()) {
            System.out.println("No courses found. Cannot generate admissions.");
            return;
        }

        // Sort students by marks descending
        students.sort((a, b) -> b.getMarks() - a.getMarks());

        for (Student s : students) {
            boolean admitted = false;

            String pref = s.getCoursePref();
            if (pref == null) pref = ""; // Null-safe

            for (Course c : courses) {
                // Null-safe check for preference
                if (!pref.isEmpty() && pref.equalsIgnoreCase(c.getName()) && s.getMarks() >= c.getCutoff()) {

                    Application app = new Application();
                    app.setStudentId(s.getId());
                    app.setCourseId(c.getId());
                    app.setStatus("APPROVED");
                    appDAO.addApplication(app);

                    admitted = true;
                    break;
                }
            }

            if (!admitted) {
                // If no course matched, reject student
                Application app = new Application();
                app.setStudentId(s.getId());
                app.setCourseId(0); // No course assigned
                app.setStatus("REJECTED");
                appDAO.addApplication(app);
            }
        }

        System.out.println("Admissions generated successfully!");
    }
}
