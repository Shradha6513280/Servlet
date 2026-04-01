package Redirect;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class RedirectServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get form data
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // HARD-CODED credentials
        String validEmail = "user@gmail.com";
        String validPassword = "12345";

        // Check credentials
        if (email.equals(validEmail) && password.equals(validPassword)) {
            // Redirect to YouTube
            response.sendRedirect("https://www.youtube.com");
        } else {
            // If login fails
            response.getWriter().println("<h3>Invalid Email or Password</h3>");
        }
    }
}
