package bookstore;

import java.util.HashMap;
import java.util.Map;

public class Cart {
    // Inner class to represent cart items
    public static class CartItem {
        private Book book;
        private int quantity;

        public CartItem(Book book, int quantity) {
            this.book = book;
            this.quantity = quantity;
        }

        // Getters
        public Book getBook() { return book; }
        public int getQuantity() { return quantity; }
        
        // Setter for quantity (if needed)
        public void setQuantity(int quantity) { this.quantity = quantity; }
    }

    // Map to store cart items (key: ISBN, value: CartItem)
    private Map<String, CartItem> items = new HashMap<>();

    // Add item to cart (or update quantity if already exists)
    public void addItem(Book book, int quantity) {
        String isbn = book.getIsbn();
        if (items.containsKey(isbn)) {
            // Update existing item quantity
            items.get(isbn).setQuantity(items.get(isbn).getQuantity() + quantity);
        } else {
            // Add new item
            items.put(isbn, new CartItem(book, quantity));
        }
    }

    // Fix 1: Remove item from cart by ISBN
    public void removeItem(String isbn) {
        items.remove(isbn);
    }

    // Fix 2: Clear all items from cart
    public void clear() {
        items.clear();
    }

    // Calculate total price of all items
    public double getTotalPrice() {
        double total = 0.0;
        for (CartItem item : items.values()) {
            total += item.getBook().getPrice() * item.getQuantity();
        }
        return total;
    }

    // Get all cart items
    public Map<String, CartItem> getItems() {
        return items;
    }
}