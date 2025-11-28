package bookstore;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object (DAO) for handling database operations related to user wishlists.
 * Manages adding, removing, and retrieving books from user wishlists.
 */
public class WishlistDAO {

    /**
     * Adds a book to a user's wishlist.
     * 
     * @param userId The ID of the user
     * @param isbn The ISBN of the book to add
     * @return true if the book was successfully added, false otherwise (including duplicates)
     */
    public boolean addToWishlist(int userId, String isbn) {
        String sql = "INSERT INTO wishlist (user_id, isbn) VALUES (?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setString(2, isbn);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            // Handle unique constraint violation (duplicate entry)
            if (e.getErrorCode() == 1062) {
                System.out.println("Book is already in wishlist");
            } else {
                e.printStackTrace();
            }
            return false;
        }
    }

    /**
     * Removes a book from a user's wishlist.
     * 
     * @param userId The ID of the user
     * @param isbn The ISBN of the book to remove
     * @return true if the book was successfully removed, false otherwise
     */
    public boolean removeFromWishlist(int userId, String isbn) {
        String sql = "DELETE FROM wishlist WHERE user_id = ? AND isbn = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setString(2, isbn);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Retrieves all books in a user's wishlist, sorted by addition date (newest first).
     * 
     * @param userId The ID of the user
     * @return List of WishlistItem objects containing book details and wishlist info
     */
    public List<WishlistItem> getUserWishlist(int userId) {
        List<WishlistItem> wishlist = new ArrayList<>();
        String sql = "SELECT w.*, b.* FROM wishlist w " +
                     "JOIN BookInfo b ON w.isbn = b.ISBN " +
                     "WHERE w.user_id = ? " +
                     "ORDER BY w.added_date DESC";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                WishlistItem item = new WishlistItem();
                item.setId(rs.getInt("w.id"));
                item.setUserId(userId);
                item.setIsbn(rs.getString("w.isbn"));
                item.setAddedDate(rs.getTimestamp("w.added_date"));

                // Populate book information
                Book book = new Book();
                book.setIsbn(rs.getString("b.ISBN"));
                book.setTitle(rs.getString("b.Title"));
                book.setAuthor(rs.getString("b.Author"));
                book.setPrice(rs.getDouble("b.Price"));
                item.setBook(book);

                wishlist.add(item);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return wishlist;
    }
}