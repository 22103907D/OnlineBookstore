<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="bookstore.User, bookstore.WishlistDAO, bookstore.WishlistItem, java.util.List" %>
<html>
<head>
    <title>My Wishlist</title>
</head>
<body>
    <h3>My Wishlist</h3>
    
    <% 
        // Check if user is logged in
        User user = (User) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect("${pageContext.request.contextPath}/login.jsp?message=Please login first");
            return;
        }

        // Retrieve user's wishlist items
        WishlistDAO wishlistDAO = new WishlistDAO();
        List<WishlistItem> wishlist = wishlistDAO.getUserWishlist(user.getId());
        
        // Display status message if available
        String message = request.getParameter("message");
        if (message != null) {
            out.println("<p style='color: red;'>" + message + "</p>");
        }
    %>

    <% if (wishlist.isEmpty()) { %>
        <p>Your wishlist is empty. <a href="${pageContext.request.contextPath}/student/search-books.jsp">Browse books</a></p>
    <% } else { %>
        <table border="1" cellpadding="5">
            <tr>
                <th>Title</th>
                <th>Author</th>
                <th>Price</th>
                <th>Added Date</th>
                <th>Actions</th>
            </tr>
            
            <% for (WishlistItem item : wishlist) { %>
            <tr>
                <td><%= item.getBook().getTitle() %></td>
                <td><%= item.getBook().getAuthor() %></td>
                <td>$<%= item.getBook().getPrice() %></td>
                <td><%= new java.text.SimpleDateFormat("yyyy-MM-dd").format(item.getAddedDate()) %></td>
                <td>
                    <!-- 1. Add to shopping cart -->
                    <a href="${pageContext.request.contextPath}/PurchaseBookServlet?isbn=<%= item.getIsbn() %>">
                        Add to Cart
                    </a>
                    
                    <!-- 2. Remove from wishlist -->
                    <form action="${pageContext.request.contextPath}/WishlistServlet" method="post" style="display: inline;">
                        <input type="hidden" name="action" value="remove">
                        <input type="hidden" name="isbn" value="<%= item.getIsbn() %>">
                        <input type="submit" value="Remove" onclick="return confirm('Remove from wishlist?');">
                    </form>
                </td>
            </tr>
            <% } %>
        </table>
    <% } %>
    
    <p><a href="${pageContext.request.contextPath}/student/dashboard.jsp">Back to Dashboard</a></p>
</body>
</html>