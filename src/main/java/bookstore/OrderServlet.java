package bookstore;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;

@WebServlet("/OrderServlet")
public class OrderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // 1. Get request parameter: selected book index (passed from BookInfo.jsp)
        String bookIndexStr = request.getParameter("bookIndex");
        if (bookIndexStr == null || bookIndexStr.isEmpty()) {
            // If no book is selected, redirect back to BookInfo.jsp
            response.sendRedirect("BookInfo.jsp");
            return;
        }

        // 2. Convert index to integer
        int bookIndex;
        try {
            bookIndex = Integer.parseInt(bookIndexStr);
        } catch (NumberFormatException e) {
            // Invalid index format, redirect back to BookInfo.jsp
            response.sendRedirect("BookInfo.jsp");
            return;
        }

        // 3. Get the queried book list from Session (data source from BookInfo.jsp)
        HttpSession session = request.getSession();
        ArrayList<Book> foundBooks = (ArrayList<Book>) session.getAttribute("foundBooks");

        // Validate the book list and index validity
        if (foundBooks == null || bookIndex < 0 || bookIndex >= foundBooks.size()) {
            response.sendRedirect("BookInfo.jsp");
            return;
        }

        // 4. Get or create shopping cart object (stored in Session to maintain session state)
        ShoppingCart cart = (ShoppingCart) session.getAttribute("shoppingCart");
        if (cart == null) {
            cart = new ShoppingCart(); // Create if shopping cart doesn't exist
            session.setAttribute("shoppingCart", cart); // Store in Session
        }

        // 5. Add the selected book to the shopping cart
        Book selectedBook = foundBooks.get(bookIndex);
        cart.addItem(selectedBook.getTitle(), selectedBook.getPrice()); 

        // 6. Forward to show-order.jsp to display the shopping cart
        request.getRequestDispatcher("show-order.jsp").forward(request, response);
    }

    // Handle POST requests (can reuse GET logic if forms are submitted using POST)
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}