package bookstore;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/CartServlet")
public class CartServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        Cart cart = (Cart) session.getAttribute("cart");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp?message=Please login to access cart");
            return;
        }

        // Initialize cart if null
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }

        String action = request.getParameter("action");
        if (action == null) {
            response.sendRedirect(request.getContextPath() + "/student/cart.jsp?message=Invalid action");
            return;
        }

        // Remove item from cart (now uses the new removeItem() method)
        if ("remove".equals(action)) {
            String isbn = request.getParameter("isbn");
            if (isbn != null && !isbn.trim().isEmpty()) {
                cart.removeItem(isbn.trim()); // Call the new method
            }
            response.sendRedirect(request.getContextPath() + "/student/cart.jsp");
        }
        // Checkout process (now uses the new clear() method)
        else if ("checkout".equals(action)) {
            if (cart.getItems().isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/student/cart.jsp?message=Your cart is empty");
                return;
            }

            OrderDAO orderDAO = new OrderDAO();
            Order order = orderDAO.createOrder(user.getUsername(), cart);

            if (order != null) {
                cart.clear(); // Call the new method to empty cart
                response.sendRedirect(request.getContextPath() + "/student/order-confirmation.jsp");
            } else {
                response.sendRedirect(request.getContextPath() + "/student/cart.jsp?message=Checkout failed");
            }
        }
    }
}