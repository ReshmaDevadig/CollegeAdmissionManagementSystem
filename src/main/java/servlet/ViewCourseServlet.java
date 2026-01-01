package servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import dao.CourseDAO;

@WebServlet("/viewCourses")
public class ViewCourseServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
            throws ServletException, IOException {

        req.setAttribute("courses",
            new CourseDAO().getAllCourses());

        RequestDispatcher rd =
            req.getRequestDispatcher("viewCourses.jsp");
        rd.forward(req, res);
    }
}
