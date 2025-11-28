package bookstore;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/WishlistServlet")
public class WishlistServlet extends HttpServlet {
    private WishlistDAO wishlistDAO = new WishlistDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp?message=Please login first");
            return;
        }

        String action = request.getParameter("action");
        String isbn = request.getParameter("isbn");
        int userId = user.getId();

        if ("add".equals(action) && isbn != null) {
            // add to wishlist
            boolean success = wishlistDAO.addToWishlist(userId, isbn);
            String message = success ? "Book added to wishlist" : "Book is already in wishlist";
            response.sendRedirect(request.getContextPath() + "/student/search-books.jsp?message=" + message);
        } else if ("remove".equals(action) && isbn != null) {
            // remove from waitlist
            wishlistDAO.removeFromWishlist(userId, isbn);
            response.sendRedirect(request.getContextPath() + "/student/wishlist.jsp?message=Book removed from wishlist");
        }
    }
}