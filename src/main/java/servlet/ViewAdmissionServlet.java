package servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.ApplicationViewDAO;

@WebServlet("/viewAdmissions")
public class ViewAdmissionServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
            throws ServletException, IOException {

        req.setAttribute("admissions",
            new ApplicationViewDAO().getAdmissionList());

        RequestDispatcher rd =
            req.getRequestDispatcher("viewAdmissions.jsp");
        rd.forward(req, res);
    }
}
