package bookstore;

/**
 * Represents a book in a bookstore system, containing detailed information about the book.
 */
public class Book {
    private String isbn;           // International Standard Book Number, unique identifier for the book
    private String title;          // Title of the book
    private String author;         // Author(s) of the book
    private int editionNumber;     // Edition number of the book
    private String publisher;      // Publisher of the book
    private String copyright;      // Copyright information (usually year)
    private double price;          // Selling price of the book

    /**
     * No-argument constructor (must be retained for ORM and Servlet data encapsulation)
     */
    public Book() {}

    /**
     * Multi-parameter constructor (parameter order matches the call in QueryServlet)
     * 
     * @param isbn           International Standard Book Number
     * @param title          Book title
     * @param author         Book author(s)
     * @param price          Book price
     * @param editionNumber  Edition number
     * @param publisher      Book publisher
     * @param copyright      Copyright information
     */
    public Book(String isbn, String title, String author, double price, 
                int editionNumber, String publisher, String copyright) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.price = price;
        this.editionNumber = editionNumber;
        this.publisher = publisher;
        this.copyright = copyright;
    }

    /**
     * Gets the International Standard Book Number (ISBN)
     * @return The book's ISBN
     */
    public String getIsbn() { return isbn; }

    /**
     * Sets the International Standard Book Number (ISBN)
     * @param isbn The book's ISBN to set
     */
    public void setIsbn(String isbn) { this.isbn = isbn; }

    /**
     * Gets the book's title
     * @return The book's title
     */
    public String getTitle() { return title; }

    /**
     * Sets the book's title
     * @param title The book's title to set
     */
    public void setTitle(String title) { this.title = title; }

    /**
     * Gets the book's author(s)
     * @return The book's author(s)
     */
    public String getAuthor() { return author; }

    /**
     * Sets the book's author(s)
     * @param author The book's author(s) to set
     */
    public void setAuthor(String author) { this.author = author; }

    /**
     * Gets the book's edition number
     * @return The book's edition number
     */
    public int getEditionNumber() { return editionNumber; }

    /**
     * Sets the book's edition number
     * @param editionNumber The book's edition number to set
     */
    public void setEditionNumber(int editionNumber) { this.editionNumber = editionNumber; }

    /**
     * Gets the book's publisher
     * @return The book's publisher
     */
    public String getPublisher() { return publisher; }

    /**
     * Sets the book's publisher
     * @param publisher The book's publisher to set
     */
    public void setPublisher(String publisher) { this.publisher = publisher; }

    /**
     * Gets the book's copyright information
     * @return The book's copyright information
     */
    public String getCopyright() { return copyright; }

    /**
     * Sets the book's copyright information
     * @param copyright The book's copyright information to set
     */
    public void setCopyright(String copyright) { this.copyright = copyright; }

    /**
     * Gets the book's price
     * @return The book's price
     */
    public double getPrice() { return price; }

    /**
     * Sets the book's price
     * @param price The book's price to set
     */
    public void setPrice(double price) { this.price = price; }
}