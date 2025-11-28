package bookstore;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Servlet that handles user login authentication and role-based redirection
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Get user input from login form
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // Validate credentials using UserDAO
        UserDAO userDAO = new UserDAO();
        User user = userDAO.getUserByUsernameAndPwd(username, password);

        if (user != null) {
            // Authentication successful - store user in session
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            
            // Role-based redirection
            if ("admin".equals(user.getRole())) {
                // Redirect admins to admin dashboard
                response.sendRedirect(request.getContextPath() + "/admin/dashboard.jsp");
            } else {
                // Redirect regular users to student dashboard
                response.sendRedirect(request.getContextPath() + "/student/dashboard.jsp");
            }
        } else {
            // Authentication failed - redirect back to login with error
            response.sendRedirect(request.getContextPath() + "/login.jsp?message=Invalid username or password");
        }
    }
}