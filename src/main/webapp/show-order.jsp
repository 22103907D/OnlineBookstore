<%-- show-order.jsp --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="bookstore.ShoppingCart" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title>Show Order</title>
</head>
<body>
    <% 
        // Get shopping cart from Session
        ShoppingCart cart = (ShoppingCart) session.getAttribute("shoppingCart");
        int itemCount = (cart != null) ? cart.getCount() : 0;
    %>

    <h3>Your Shopping Cart</h3>
    <p>Total items: <%= itemCount %></p>

    <table border="1">
        <tr>
            <th>Title</th>
            <th>Price</th>
        </tr>
        <% 
            if (cart != null && itemCount > 0) {
                // Correctly reference inner class: ShoppingCart.CartItem
                List<ShoppingCart.CartItem> items = cart.getItems();
                for (ShoppingCart.CartItem item : items) { 
        %>
        <tr>
            <td><%= item.getTitle() %></td>
            <td><%= item.getPrice() %></td>
        </tr>
        <% 
                }
            }
        %>
        <tr>
            <td><strong>Total</strong></td>
            <td><%= (cart != null) ? cart.getTotalPrice() : 0 %></td>
        </tr>
    </table>

    <!-- Button section -->
    <br>
    <input type="button" value="Back" onclick="history.back()">
    <a href="check-out.jsp"><input type="button" value="Check Out"></a>
    <form action="remove-all.jsp" method="post">
        <input type="submit" value="Remove All">
    </form>
</body>
</html>