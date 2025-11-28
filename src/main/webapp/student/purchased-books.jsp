<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, java.util.Date, java.text.SimpleDateFormat, 
                bookstore.Order, bookstore.OrderItem, bookstore.OrderDAO, 
                bookstore.User, bookstore.Book, java.util.ArrayList" %>
<html>
<head>
    <title>Purchased Books</title>
    <style>
        .order-box {
            border: 1px solid #ccc;
            padding: 15px;
            margin-bottom: 20px;
            border-radius: 4px;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 10px;
        }
        th, td {
            border: 1px solid #ddd;
            padding: 8px;
            text-align: left;
        }
        th {
            background-color: #f2f2f2;
        }
        .message {
            color: #dc3545;
            margin: 10px 0;
        }
        .action-btn {
            margin-bottom: 15px;
        }
    </style>
</head>
<body>
    <h3>Your Purchase History</h3>
    
    <% 
        // Check if user is logged in
        User user = (User) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect("${pageContext.request.contextPath}/login.jsp?message=Please login to view your purchase history");
            return;
        }
        
        // Fetch user's orders
        OrderDAO orderDAO = new OrderDAO();
        List<Order> orders = orderDAO.getOrdersByUsername(user.getUsername());
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        
        // Display status messages
        String message = request.getParameter("message");
        if (message != null && !message.trim().isEmpty()) {
    %>
        <p class="message"><%= message %></p>
    <% } %>
    
    <% if (orders == null || orders.isEmpty()) { %>
        <p>No purchased books found. <a href="${pageContext.request.contextPath}/student/search-books.jsp">Start shopping</a></p>
    <% } else { %>
        <!-- Clear history button with confirmation -->
        <form action="${pageContext.request.contextPath}/ClearOrdersServlet" method="post" class="action-btn">
            <input type="submit" value="Clear Purchase History" 
                   onclick="return confirm('Are you sure you want to clear all purchase records? This action cannot be undone.');"
                   style="background-color: #dc3545; color: white; border: none; padding: 6px 12px; cursor: pointer; border-radius: 3px;">
        </form>
        
        <% for (Order order : orders) { 
            List<OrderItem> orderItems = order.getItems();
            if (orderItems == null) orderItems = new ArrayList<>();
        %>
            <div class="order-box">
                <p><strong>Order ID:</strong> <%= order.getId() %></p>
                <p><strong>Order Date:</strong> <%= sdf.format(order.getOrderDate()) %></p>
                <p><strong>Total Price:</strong> $<%= String.format("%.2f", order.getTotalPrice()) %></p>
                
                <table>
                    <tr>
                        <th>Title</th>
                        <th>Author</th>
                        <th>Unit Price</th>
                        <th>Quantity</th>
                        <th>Subtotal</th>
                    </tr>
                    <% for (OrderItem item : orderItems) { 
                        Book book = new Book();
                        book.setTitle(item.getTitle());
                        book.setAuthor(item.getAuthor());
                        book.setPrice(item.getPrice());
                    %>
                    <tr>
                        <td><%= book.getTitle() %></td>
                        <td><%= book.getAuthor() %></td>
                        <td>$<%= String.format("%.2f", book.getPrice()) %></td>
                        <td><%= item.getQuantity() %></td>
                        <td>$<%= String.format("%.2f", book.getPrice() * item.getQuantity()) %></td>
                    </tr>
                    <% } %>
                </table>
            </div>
        <% } %>
    <% } %>
    
    <p><a href="${pageContext.request.contextPath}/student/dashboard.jsp">← Back to Dashboard</a></p>
</body>
</html>