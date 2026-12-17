package servlet;

import java.io.*;
import java.time.LocalDateTime;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/LibraryLogoutServlet")
public class LogoutServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<h2>Logged Out Successfully!</h2>");
        out.println("<a href='login1.html'>Login Again</a>");

        out.println("<p>Register Number: YOUR REGISTER NUMBER</p>");
        out.println("<p>Server Time: " + LocalDateTime.now() + "</p>");
    }
}