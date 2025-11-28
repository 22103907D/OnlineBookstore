package bookstore;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/admin/delete-user-confirm")
public class DeleteUserServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int userId = Integer.parseInt(request.getParameter("id"));
        UserDAO userDAO = new UserDAO();
        boolean isDeleted = userDAO.deleteUser(userId);
        
        if (isDeleted) {
            response.sendRedirect("manage-users.jsp?message=User deleted successfully");
        } else {
            response.sendRedirect("manage-users.jsp?message=Failed to delete user");
        }
    }
}