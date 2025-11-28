package bookstore;

import java.util.Date;

/**
 * Represents an item in a user's wishlist, containing association between user, book, 
 * and metadata about when the book was added.
 */
public class WishlistItem {
    private int id;               // Unique identifier for the wishlist item
    private int userId;           // ID of the user who owns the wishlist
    private String isbn;          // ISBN of the book in the wishlist
    private Book book;            // Associated book information
    private Date addedDate;       // Date when the book was added to the wishlist

    // Getters and Setters
    /**
     * Gets the unique identifier of the wishlist item
     * @return The item's ID
     */
    public int getId() { return id; }
    
    /**
     * Sets the unique identifier of the wishlist item
     * @param id The item's ID to set
     */
    public void setId(int id) { this.id = id; }
    
    /**
     * Gets the ID of the user who owns this wishlist item
     * @return The user's ID
     */
    public int getUserId() { return userId; }
    
    /**
     * Sets the ID of the user who owns this wishlist item
     * @param userId The user's ID to set
     */
    public void setUserId(int userId) { this.userId = userId; }
    
    /**
     * Gets the ISBN of the book in this wishlist item
     * @return The book's ISBN
     */
    public String getIsbn() { return isbn; }
    
    /**
     * Sets the ISBN of the book in this wishlist item
     * @param isbn The book's ISBN to set
     */
    public void setIsbn(String isbn) { this.isbn = isbn; }
    
    /**
     * Gets the associated Book object
     * @return The Book in the wishlist
     */
    public Book getBook() { return book; }
    
    /**
     * Sets the associated Book object
     * @param book The Book to associate with this wishlist item
     */
    public void setBook(Book book) { this.book = book; }
    
    /**
     * Gets the date when the book was added to the wishlist
     * @return The addition date
     */
    public Date getAddedDate() { return addedDate; }
    
    /**
     * Sets the date when the book was added to the wishlist
     * @param addedDate The addition date to set
     */
    public void setAddedDate(Date addedDate) { this.addedDate = addedDate; }
}