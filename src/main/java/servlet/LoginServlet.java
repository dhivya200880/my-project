package servlet;

import java.io.*;
import java.time.LocalDateTime;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.UserDAO;
import model.User;

@WebServlet("/LibraryLoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        User user = dao.login(username, password);

        if (user != null) {

            HttpSession session = request.getSession();

            session.setAttribute("user", user);

            out.println("<h2>Login Successful!</h2>");
            out.println("<a href='LibraryWelcomeServlet'>Continue</a>");

        } else {

            out.println("<h2>Invalid Username or Password!</h2>");
            out.println("<a href='login1.html'>Try Again</a>");
        }

        out.println("<p>Register Number: YOUR REGISTER NUMBER</p>");
        out.println("<p>Server Time: " + LocalDateTime.now() + "</p>");
    }
}