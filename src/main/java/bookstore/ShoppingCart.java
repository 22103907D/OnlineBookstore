// ShoppingCart.java
package bookstore;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    // List to store cart items (using CartItem type)
    private List<CartItem> items = new ArrayList<>();

    // 【Key】Declare as public static inner class to allow external access
    public static class CartItem {
        private String title;
        private double price;

        public CartItem(String title, double price) {
            this.title = title;
            this.price = price;
        }

        // Must provide getter methods for JSP page access
        public String getTitle() { return title; }
        public double getPrice() { return price; }
    }

    // Add product to cart (example: receive book title and price)
    public void addItem(String title, double price) {
        items.add(new CartItem(title, price));
    }

    // Get all cart items
    public List<CartItem> getItems() {
        return items;
    }

    // Other methods (quantity, total price, clear, etc.)
    public int getCount() { return items.size(); }
    public double getTotalPrice() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getPrice();
        }
        return total;
    }
    public void clear() { items.clear(); }
}