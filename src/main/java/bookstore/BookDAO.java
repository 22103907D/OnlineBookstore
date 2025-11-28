package bookstore;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object (DAO) for handling database operations related to Book entities.
 * Provides CRUD (Create, Read, Update, Delete) functionality for books.
 */
public class BookDAO {

    /**
     * Constructs a Book object from a ResultSet.
     * Maps database columns to Book object fields.
     * 
     * @param rs ResultSet containing book data from the database
     * @return Book object populated with data from the ResultSet
     * @throws SQLException if a database access error occurs
     */
    private Book buildBookFromResultSet(ResultSet rs) throws SQLException {
        Book book = new Book();
        book.setIsbn(rs.getString("ISBN"));
        book.setTitle(rs.getString("Title"));
        book.setAuthor(rs.getString("Author"));
        book.setEditionNumber(rs.getInt("EditionNumber"));
        book.setPublisher(rs.getString("Publisher"));
        book.setCopyright(rs.getString("Copyright"));
        book.setPrice(rs.getDouble("Price"));
        return book;
    }

    /**
     * Retrieves all books from the database, sorted by title in ascending order.
     * Used primarily for admin management pages.
     * 
     * @return List of all Book objects, empty list if no books exist or on error
     */
    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM BookInfo ORDER BY Title ASC"; // Sort by title ascending

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                books.add(buildBookFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Failed to retrieve all books: " + e.getMessage());
            e.printStackTrace();
        }
        return books;
    }

    /**
     * Searches books based on various criteria with sorting capabilities.
     * Supports filtering by title, author, and price range, with customizable sorting.
     * 
     * @param title     Book title to search (partial matches allowed)
     * @param author    Book author to search (partial matches allowed)
     * @param minPrice  Minimum price threshold
     * @param maxPrice  Maximum price threshold
     * @param sortBy    Field to sort results by (must be one of valid fields)
     * @param order     Sort order ("asc" for ascending, "desc" for descending)
     * @return List of matching Book objects, empty list if no matches or on error
     */
    public List<Book> searchBooks(String title, String author, Double minPrice, Double maxPrice, String sortBy, String order) {
        List<Book> books = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM BookInfo WHERE 1=1");

        // Add search conditions dynamically
        if (title != null && !title.trim().isEmpty()) {
            sql.append(" AND Title LIKE ?");
        }
        if (author != null && !author.trim().isEmpty()) {
            sql.append(" AND Author LIKE ?");
        }
        if (minPrice != null) {
            sql.append(" AND Price >= ?");
        }
        if (maxPrice != null) {
            sql.append(" AND Price <= ?");
        }

        // Validate sort field to prevent SQL injection
        String[] validSortFields = {"Title", "Author", "Price", "EditionNumber", "Publisher"};
        String validSortBy = "Title"; // Default sort field
        for (String field : validSortFields) {
            if (field.equalsIgnoreCase(sortBy)) {
                validSortBy = field;
                break;
            }
        }
        
        // Validate sort order
        String validOrder = (order != null && order.trim().equalsIgnoreCase("desc")) ? "DESC" : "ASC";
        sql.append(" ORDER BY ").append(validSortBy).append(" ").append(validOrder);

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            int paramIndex = 1;
            // Set parameters based on search criteria
            if (title != null && !title.trim().isEmpty()) {
                ps.setString(paramIndex++, "%" + title.trim() + "%");
            }
            if (author != null && !author.trim().isEmpty()) {
                ps.setString(paramIndex++, "%" + author.trim() + "%");
            }
            if (minPrice != null) {
                ps.setDouble(paramIndex++, minPrice);
            }
            if (maxPrice != null) {
                ps.setDouble(paramIndex++, maxPrice);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    books.add(buildBookFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Failed to search books: " + e.getMessage());
            e.printStackTrace();
        }
        return books;
    }

    /**
     * Retrieves a book by its ISBN (International Standard Book Number).
     * 
     * @param isbn The ISBN of the book to retrieve
     * @return Book object with matching ISBN, or null if not found/error
     */
    public Book getBookByIsbn(String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) {
            System.err.println("ISBN cannot be empty");
            return null;
        }

        Book book = null;
        String sql = "SELECT * FROM BookInfo WHERE ISBN=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, isbn.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    book = buildBookFromResultSet(rs);
                } else {
                    System.out.println("No book found with ISBN: " + isbn);
                }
            }
        } catch (SQLException e) {
            System.err.println("Failed to retrieve book (ISBN: " + isbn + "): " + e.getMessage());
            e.printStackTrace();
        }
        return book;
    }

    /**
     * Adds a new book to the database.
     * Performs validation checks for required fields and data integrity.
     * 
     * @param book The Book object to be added
     * @return true if the book was successfully added, false otherwise
     */
    public boolean addBook(Book book) {
        // Validation checks
        if (book == null || book.getIsbn() == null || book.getIsbn().trim().isEmpty()) {
            System.err.println("Book ISBN cannot be empty");
            return false;
        }
        if (isIsbnExists(book.getIsbn())) {
            System.err.println("ISBN already exists: " + book.getIsbn());
            return false;
        }
        if (book.getPrice() < 0) {
            System.err.println("Book price cannot be negative");
            return false;
        }

        String sql = "INSERT INTO BookInfo (ISBN, Title, Author, EditionNumber, Publisher, Copyright, Price) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            // Set parameters with null handling and trimming
            ps.setString(1, book.getIsbn().trim());
            ps.setString(2, book.getTitle() != null ? book.getTitle().trim() : "");
            ps.setString(3, book.getAuthor() != null ? book.getAuthor().trim() : "");
            ps.setInt(4, book.getEditionNumber());
            ps.setString(5, book.getPublisher() != null ? book.getPublisher().trim() : "");
            ps.setString(6, book.getCopyright() != null ? book.getCopyright().trim() : "");
            ps.setDouble(7, book.getPrice());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Failed to add book (ISBN: " + book.getIsbn() + "): " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Deletes a book from the database by its ISBN.
     * 
     * @param isbn The ISBN of the book to delete
     * @return true if the book was successfully deleted, false otherwise
     */
    public boolean deleteBook(String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) {
            System.err.println("ISBN cannot be empty");
            return false;
        }

        String sql = "DELETE FROM BookInfo WHERE ISBN=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, isbn.trim());
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected == 0) {
                System.out.println("Deletion failed: No book found with ISBN: " + isbn);
            }
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Failed to delete book (ISBN: " + isbn + "): " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Updates an existing book in the database.
     * Updates all fields of the book identified by its ISBN.
     * 
     * @param book The Book object containing updated data
     * @return true if the book was successfully updated, false otherwise
     */
    public boolean updateBook(Book book) {
        // Validation checks
        if (book == null || book.getIsbn() == null || book.getIsbn().trim().isEmpty()) {
            System.err.println("Update failed: Book ISBN cannot be empty");
            return false;
        }
        if (book.getPrice() < 0) {
            System.err.println("Update failed: Book price cannot be negative");
            return false;
        }

        String sql = "UPDATE BookInfo SET Title=?, Author=?, EditionNumber=?, " +
                     "Publisher=?, Copyright=?, Price=? WHERE ISBN=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            // Set parameters with null handling and trimming
            ps.setString(1, book.getTitle() != null ? book.getTitle().trim() : "");
            ps.setString(2, book.getAuthor() != null ? book.getAuthor().trim() : "");
            ps.setInt(3, book.getEditionNumber());
            ps.setString(4, book.getPublisher() != null ? book.getPublisher().trim() : "");
            ps.setString(5, book.getCopyright() != null ? book.getCopyright().trim() : "");
            ps.setDouble(6, book.getPrice());
            ps.setString(7, book.getIsbn().trim());

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected == 0) {
                System.out.println("Update failed: No book found with ISBN: " + book.getIsbn());
            }
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Failed to update book (ISBN: " + book.getIsbn() + "): " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Checks if a book with the given ISBN already exists in the database.
     * 
     * @param isbn The ISBN to check
     * @return true if the ISBN exists, false otherwise (or on error)
     */
    private boolean isIsbnExists(String isbn) {
        String sql = "SELECT COUNT(*) FROM BookInfo WHERE ISBN=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, isbn.trim());
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("Failed to check ISBN existence: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}