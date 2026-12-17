package Controller;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.sql.*;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String mobile = request.getParameter("mobile");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        String qry = "";

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/arul", "root", "Mahesh@123");

            qry = "SELECT * FROM users WHERE email=?";

            PreparedStatement check = con.prepareStatement(qry);

            check.setString(1, email);

            ResultSet rs = check.executeQuery();

            if (rs.next()) {

                out.println("Username already exists");

            } else {

                qry = "INSERT INTO users VALUES (?,?,?,?)";

                PreparedStatement ps = con.prepareStatement(qry);

                ps.setString(1, name);
                ps.setString(2, mobile);
                ps.setString(3, email);
                ps.setString(4, password);

                ps.executeUpdate();

                out.println("Registration Successful");

                out.println("<a href='login.html'>Login Here</a>");
            }

        } catch (Exception e) {
            out.println(e);
        }
    }
}