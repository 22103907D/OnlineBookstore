package bookstore;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet that handles book update operations
 */
@WebServlet("/admin/update-book") // Updated mapping to match form action
public class UpdateBookServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private BookDAO bookDAO = new BookDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Get book details from form parameters
        String isbn = request.getParameter("isbn");
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String publisher = request.getParameter("publisher");
        String copyright = request.getParameter("copyright");
        
        // Parse numeric fields with validation
        int editionNumber;
        double price;
        try {
            editionNumber = Integer.parseInt(request.getParameter("edition"));
            price = Double.parseDouble(request.getParameter("price"));
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/admin/manage-books.jsp?message=Invalid number format");
            return;
        }

        // Create book object with updated data
        Book book = new Book();
        book.setIsbn(isbn);
        book.setTitle(title);
        book.setAuthor(author);
        book.setEditionNumber(editionNumber);
        book.setPublisher(publisher);
        book.setCopyright(copyright);
        book.setPrice(price);

        // Update book in database
        boolean success = bookDAO.updateBook(book);
        String message = success ? "Book updated successfully" : "Failed to update book";
        
        // Redirect back to manage books page
        response.sendRedirect(request.getContextPath() + "/admin/manage-books.jsp?message=" + message);
    }
}