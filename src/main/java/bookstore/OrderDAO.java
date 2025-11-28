package bookstore;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

// Fix: Remove duplicate DBUtil definition (ensure DBUtil is in its own file)

/**
 * Data access object for order management
 */
public class OrderDAO {
    private static final ConcurrentHashMap<Integer, Order> orders = new ConcurrentHashMap<>();
    private static int nextOrderId = 1;

    /**
     * Creates a new order from shopping cart
     */
    public Order createOrder(String username, Cart cart) {
        if (username == null || cart == null || cart.getItems().isEmpty()) return null;

        Order order = new Order();
        order.setId(nextOrderId++);
        order.setUsername(username);
        order.setOrderDate(new Date());

        List<OrderItem> items = new ArrayList<>();
        double total = 0.0;

        for (Map.Entry<String, Cart.CartItem> entry : cart.getItems().entrySet()) {
            Cart.CartItem cartItem = entry.getValue();
            Book book = cartItem.getBook();

            OrderItem item = new OrderItem();
            item.setIsbn(book.getIsbn());
            item.setTitle(book.getTitle());
            item.setAuthor(book.getAuthor());
            item.setPrice(book.getPrice());
            item.setQuantity(cartItem.getQuantity());
            
            items.add(item);
            total += book.getPrice() * cartItem.getQuantity();
        }

        order.setItems(items);
        order.setTotalPrice(total);
        orders.put(order.getId(), order);
        return order;
    }

    /**
     * Gets all orders for a specific user
     */
    public List<Order> getOrdersByUsername(String username) {
        List<Order> userOrders = new ArrayList<>();
        for (Order order : orders.values()) {
            if (username.equals(order.getUsername())) {
                userOrders.add(order);
            }
        }
        return userOrders;
    }

    /**
     * Clears all orders for a specific user
     */
    public boolean clearUserOrders(String username) {
        List<Integer> toRemove = new ArrayList<>();
        for (Order order : orders.values()) {
            if (username.equals(order.getUsername())) {
                toRemove.add(order.getId());
            }
        }
        toRemove.forEach(orders::remove);
        return !toRemove.isEmpty();
    }
}