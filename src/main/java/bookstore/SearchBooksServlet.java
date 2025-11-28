package bookstore;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/SearchBooksServlet")
public class SearchBooksServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        Double minPrice = parseDouble(request.getParameter("minPrice"));
        Double maxPrice = parseDouble(request.getParameter("maxPrice"));
        String sortBy = request.getParameter("sortBy");
        String order = request.getParameter("order");

        BookDAO bookDAO = new BookDAO();
        List<Book> books = bookDAO.searchBooks(title, author, minPrice, maxPrice, sortBy, order);

        request.setAttribute("books", books);
        request.getRequestDispatcher("/student/search-books.jsp").forward(request, response);
    }

    private Double parseDouble(String param) {
        if (param == null || param.trim().isEmpty()) return null;
        try {
            return Double.parseDouble(param.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}