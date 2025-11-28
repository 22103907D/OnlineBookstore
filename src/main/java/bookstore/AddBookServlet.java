package bookstore;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/add-book-servlet")
public class AddBookServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String isbn = request.getParameter("isbn");
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        int edition = Integer.parseInt(request.getParameter("edition"));
        String publisher = request.getParameter("publisher");
        String copyright = request.getParameter("copyright");
        double price = Double.parseDouble(request.getParameter("price"));

        Book book = new Book();
        book.setIsbn(isbn);
        book.setTitle(title);
        book.setAuthor(author);
        book.setEditionNumber(edition);
        book.setPublisher(publisher);
        book.setCopyright(copyright);
        book.setPrice(price);

        BookDAO bookDAO = new BookDAO();
        boolean isAdded = bookDAO.addBook(book);

        if (isAdded) {
            response.sendRedirect("manage-books.jsp?message=Book added successfully");
        } else {
            response.sendRedirect("manage-books.jsp?message=Failed to add book");
        }
    }
}