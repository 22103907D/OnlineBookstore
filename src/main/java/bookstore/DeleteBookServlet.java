package bookstore;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/admin/delete-book-confirm")
public class DeleteBookServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String isbn = request.getParameter("isbn");
        BookDAO bookDAO = new BookDAO();
        boolean isDeleted = bookDAO.deleteBook(isbn);
        
        if (isDeleted) {
            response.sendRedirect("manage-books.jsp?message=Book deleted successfully");
        } else {
            response.sendRedirect("manage-books.jsp?message=Failed to delete book");
        }
    }
}