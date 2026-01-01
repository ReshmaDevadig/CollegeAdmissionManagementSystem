package servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import service.AdmissionService;

@WebServlet("/generateAdmissions")
public class GenerateAdmissionServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
            throws ServletException, IOException {

        new AdmissionService().generateAdmissions();

        res.sendRedirect("viewAdmissions");
    }
}
