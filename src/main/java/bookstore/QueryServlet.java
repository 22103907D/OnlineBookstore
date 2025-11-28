package bookstore;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.RequestDispatcher;

@WebServlet("/QueryServlet") 
public class QueryServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final String DB_URL = "jdbc:mysql://localhost:3306/books?useSSL=false&serverTimezone=UTC";
    private final String DB_USER = "root"; 
    private final String DB_PASS = ""; 

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        ArrayList<Book> foundBooks = new ArrayList<>();
        HttpSession session = request.getSession(true);
        
        // Handle null parameters
        String isbn = request.getParameter("isbn");
        String author = request.getParameter("author");
        isbn = (isbn == null) ? "" : isbn.trim();
        author = (author == null) ? "" : author.trim();

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);

            // Build query statement
            StringBuilder query = new StringBuilder("SELECT * FROM bookinfo WHERE 1=1");
            if (!isbn.isEmpty()) query.append(" AND isbn = ?");
            if (!author.isEmpty()) query.append(" AND author LIKE ?");

            pstmt = conn.prepareStatement(query.toString());
            int paramIndex = 1;
            if (!isbn.isEmpty()) pstmt.setString(paramIndex++, isbn);
            if (!author.isEmpty()) pstmt.setString(paramIndex++, "%" + author + "%");

            rs = pstmt.executeQuery();
            while (rs.next()) {
                String bookIsbn = rs.getString("isbn");
                String title = rs.getString("title");
                String bookAuthor = rs.getString("author");
                int edition = rs.getInt("EditionNumber");
                String publisher = rs.getString("Publisher");
                String copyright = rs.getString("Copyright");
                double price = rs.getDouble("Price");

                foundBooks.add(new Book(bookIsbn, title, bookAuthor, price, edition, publisher, copyright));
            }

            // Print result
            System.out.println(foundBooks.size() + " books found");
            session.setAttribute("foundBooks", foundBooks);
            RequestDispatcher dispatcher = request.getRequestDispatcher("/BookInfo.jsp");
            dispatcher.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error details: " + e.getMessage()); // Print error information
            request.setAttribute("error", "Operation failed. Please check database configuration or input.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("/SearchBook.html");
            dispatcher.forward(request, response);
        } finally {
            // Close resources
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (pstmt != null) pstmt.close(); } catch (Exception e) {}
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }
    }
}