package servlet;

import java.io.*;
import java.time.LocalDateTime;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.UserDAO;
import model.User;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");

        User user = new User(username, password, email);

        UserDAO dao = new UserDAO();

        if (dao.register(user)) {

            out.println("<h2>Registration Successful!</h2>");
            out.println("<p>Welcome " + username + "</p>");

        } else {

            out.println("<h2>Registration Failed!</h2>");
        }

        out.println("<a href='login1.html'>Go to Login</a>");
        out.println("<p>Register Number: YOUR REGISTER NUMBER</p>");
        out.println("<p>Server Time: " + LocalDateTime.now() + "</p>");
    }
}