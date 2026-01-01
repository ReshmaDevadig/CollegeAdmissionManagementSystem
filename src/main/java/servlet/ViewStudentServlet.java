package servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import dao.StudentDAO;

@WebServlet("/viewStudents")
public class ViewStudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
            throws ServletException, IOException {

        req.setAttribute("students",
            new StudentDAO().getAllStudents());

        RequestDispatcher rd =
            req.getRequestDispatcher("viewStudents.jsp");
        rd.forward(req, res);
    }
}
