package servlet;

import java.io.*;
import java.time.LocalDateTime;
import java.util.List;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.UserDAO;
import model.User;

@WebServlet("/LibraryWelcomeServlet")
public class WelcomeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login1.html");
            return;
        }

        User loggedUser = (User) session.getAttribute("user");

        out.println("<h2>Welcome " + loggedUser.getUsername() + "</h2>");

        out.println("<h3>Registered Library Users</h3>");

        UserDAO dao = new UserDAO();

        List<User> users = dao.getAllUsers();

        out.println("<table border='1'>");
        out.println("<tr><th>ID</th><th>Username</th><th>Email</th></tr>");

        for (User user : users) {

            out.println("<tr>");
            out.println("<td>" + user.getId() + "</td>");
            out.println("<td>" + user.getUsername() + "</td>");
            out.println("<td>" + user.getEmail() + "</td>");
            out.println("</tr>");
        }

        out.println("</table>");

        out.println("<br><a href='LibraryLogoutServlet'>Logout</a>");

        out.println("<p>Register Number: YOUR REGISTER NUMBER</p>");
        out.println("<p>Server Time: " + LocalDateTime.now() + "</p>");
    }
}