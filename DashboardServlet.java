package Controller;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/DashboardServlet")
public class DashboardServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        if (session != null &&
            session.getAttribute("user") != null) {

            out.println("<h2>Welcome " +
                        session.getAttribute("user") +
                        "</h2>");

            out.println("<a href='LogoutServlet'>Logout</a>");

        } else {
            response.sendRedirect("index.html");
        }
    }
}