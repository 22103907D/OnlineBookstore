package bookstore;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

// Fix: Import OrderDAO
import bookstore.OrderDAO;

/**
 * Handles purchase history clearing
 */
@WebServlet("/ClearOrdersServlet")
public class ClearOrdersServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        // Redirect if user not logged in
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp?message=Please login first");
            return;
        }

        // Fix: Use OrderDAO to clear orders
        OrderDAO orderDAO = new OrderDAO();
        boolean success = orderDAO.clearUserOrders(user.getUsername());
        
        String message = success ? "Purchase history cleared successfully" : "Failed to clear purchase history";
        response.sendRedirect(request.getContextPath() + "/student/purchased-books.jsp?message=" + message);
    }
}