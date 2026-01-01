package servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.CourseDAO;
import model.Course;

@WebServlet("/addCourse")
public class AddCourseServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
            throws ServletException, IOException {

        Course c = new Course();
        c.setName(req.getParameter("name"));
        c.setCutoff(Integer.parseInt(req.getParameter("cutoff")));

        new CourseDAO().addCourse(c);

        res.sendRedirect("viewCourses");
    }
}
