<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="bookstore.Cart, bookstore.Cart.CartItem, bookstore.Book" %>
<html>
<head><title>My Cart</title></head>
<body>
    <h3>My Shopping Cart</h3>
    <% 
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null || cart.getItems().isEmpty()) {
    %>
        <p>Your cart is empty. <a href="${pageContext.request.contextPath}/student/search-books.jsp">Browse books</a></p>
    <% } else { %>
        <table border="1" cellpadding="5">
            <tr>
                <th>Title</th>
                <th>Author</th>
                <th>Price</th>
                <th>Quantity</th>
                <th>Subtotal</th>
                <th>Action</th>
            </tr>
            <% double total = 0.0;
               for (CartItem item : cart.getItems().values()) { 
                   Book book = item.getBook();
                   double subtotal = book.getPrice() * item.getQuantity();
                   total += subtotal;
            %>
            <tr>
                <td><%= book.getTitle() %></td>
                <td><%= book.getAuthor() %></td>
                <td>$<%= book.getPrice() %></td>
                <td><%= item.getQuantity() %></td>
                <td>$<%= subtotal %></td>
                <td>
                    <form action="${pageContext.request.contextPath}/CartServlet" method="post">
                        <input type="hidden" name="action" value="remove">
                        <input type="hidden" name="isbn" value="<%= book.getIsbn() %>">
                        <input type="submit" value="Remove">
                    </form>
                </td>
            </tr>
            <% } %>
            <tr>
                <td colspan="4" align="right"><strong>Total:</strong></td>
                <td colspan="2">$<%= total %></td>
            </tr>
        </table>
        <form action="${pageContext.request.contextPath}/CartServlet" method="post" style="margin-top: 10px;">
            <input type="hidden" name="action" value="checkout">
            <input type="submit" value="Checkout">
        </form>
    <% } %>
    <a href="${pageContext.request.contextPath}/student/dashboard.jsp">Back to Dashboard</a>
</body>
</html>