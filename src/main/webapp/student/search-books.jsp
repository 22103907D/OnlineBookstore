<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, bookstore.Book" %>
<html>
<head>
    <title>Advanced Search</title>
</head>
<body>
    <h3>Advanced Book Search</h3>
    
    <!-- Search form with various criteria -->
    <form action="${pageContext.request.contextPath}/SearchBooksServlet" method="get">
        Title: <input type="text" name="title" placeholder="Enter title"><br>
        Author: <input type="text" name="author" placeholder="Enter author"><br>
        Price Min: <input type="number" name="minPrice" step="0.01" min="0" placeholder="Minimum price"><br>
        Price Max: <input type="number" name="maxPrice" step="0.01" min="0" placeholder="Maximum price"><br>
        
        Sort By: 
        <select name="sortBy">
            <option value="title">Title</option>
            <option value="author">Author</option>
            <option value="price">Price</option>
        </select>
        
        <select name="order">
            <option value="asc">Ascending</option>
            <option value="desc">Descending</option>
        </select><br>
        
        <input type="submit" value="Search">
    </form>

    <% 
        // Display operation messages (e.g., wishlist addition results)
        String message = request.getParameter("message");
        if (message != null && !message.trim().isEmpty()) {
            out.println("<p style='color: red;'>" + message + "</p>");
        }
        
        // Retrieve and display search results
        List<Book> books = (List<Book>) request.getAttribute("books");
        if (books != null) {
            if (books.isEmpty()) { 
    %>
                <p>No books found matching your criteria.</p>
    <%      } else { 
    %>
                <table border="1" style="margin-top: 10px;">
                    <tr>
                        <th>Title</th>
                        <th>Author</th>
                        <th>Edition</th>
                        <th>Publisher</th>
                        <th>Price</th>
                        <th>Action</th>
                    </tr>
                    
                    <% for (Book book : books) { %>
                    <tr>
                        <td><%= book.getTitle() %></td>
                        <td><%= book.getAuthor() %></td>
                        <td><%= book.getEditionNumber() %></td>
                        <td><%= book.getPublisher() %></td>
                        <td>$<%= String.format("%.2f", book.getPrice()) %></td>
                        <td>
                            <!-- Add to cart link -->
                            <a href="${pageContext.request.contextPath}/PurchaseBookServlet?isbn=<%= book.getIsbn() %>">
                                Add to Cart
                            </a>
                            
                            <!-- New: Add to wishlist button -->
                            <form action="${pageContext.request.contextPath}/WishlistServlet" method="post" style="display: inline; margin-left: 10px;">
                                <input type="hidden" name="action" value="add">
                                <input type="hidden" name="isbn" value="<%= book.getIsbn() %>">
                                <input type="submit" value="Save to Wishlist">
                            </form>
                        </td>
                    </tr>
                    <% } %>
                </table>
    <%      } 
        } 
    %>
    
    <p style="margin-top: 10px;">
        <a href="${pageContext.request.contextPath}/student/dashboard.jsp">Back to Dashboard</a>
    </p>
</body>
</html>