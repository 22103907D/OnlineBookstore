package bookstore;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/PurchaseBookServlet")
public class PurchaseBookServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        // Check if user is logged in
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp?message=Please login to add books to cart");
            return;
        }
        
        // Get ISBN from request parameter
        String isbn = request.getParameter("isbn");
        if (isbn == null || isbn.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/student/search-books.jsp?message=Invalid book ISBN");
            return;
        }
        
        // Get book details from BookDAO
        BookDAO bookDAO = new BookDAO();
        Book book = bookDAO.getBookByIsbn(isbn.trim());
        if (book == null) {
            response.sendRedirect(request.getContextPath() + "/student/search-books.jsp?message=Book not found");
            return;
        }
        
        // Get or initialize cart
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }
        
        // Fix: Use addItem() instead of addBook() (matches Cart class method)
        cart.addItem(book, 1); // Add 1 quantity of the book
        
        // Redirect back to search page with success message
        response.sendRedirect(request.getContextPath() + "/student/search-books.jsp?message=Book added to cart: " + book.getTitle());
    }
}