package servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.StudentDAO;
import model.Student;

@WebServlet("/registerStudent")
public class RegisterStudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
            throws ServletException, IOException {

        Student s = new Student();
        s.setName(req.getParameter("name"));
        s.setEmail(req.getParameter("email"));
        s.setMarks(Integer.parseInt(req.getParameter("marks")));
        s.setCoursePref(req.getParameter("course"));

        new StudentDAO().addStudent(s);

        res.sendRedirect("success.html");
    }
}
