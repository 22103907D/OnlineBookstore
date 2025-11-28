<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, bookstore.Book, bookstore.BookDAO, bookstore.User" %>
<html>
<head>
    <title>Manage Books</title>
</head>
<body>
    <% 
        // Admin role validation
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            response.sendRedirect("${pageContext.request.contextPath}/login.jsp?message=Access denied: Admin only");
            return;
        }
    %>
    <h3>Manage Books</h3>
    
    <% 
        // Display status message if available
        String message = request.getParameter("message");
        if (message != null && !message.isEmpty()) {
            out.println("<p style='color: blue;'>" + message + "</p>");
        }
    %>
    
    <!-- Link to add new book -->
    <a href="${pageContext.request.contextPath}/admin/add-book.jsp">Add New Book</a><br><br>
    
    <!-- Book listing logic -->
    <% 
        BookDAO bookDAO = new BookDAO();
        List<Book> books = bookDAO.getAllBooks();
    %>
    
    <table border="1">
        <tr>
            <th>ISBN</th>
            <th>Title</th>
            <th>Author</th>
            <th>Price</th>
            <th>Action</th>
        </tr>
        
        <% if (books.isEmpty()) { %>
            <tr>
                <td colspan="5">No books found in the system.</td>
            </tr>
        <% } else { 
            for (Book book : books) { 
        %>
            <tr>
                <td><%= book.getIsbn() %></td>
                <td><%= book.getTitle() %></td>
                <td><%= book.getAuthor() %></td>
                <td>$<%= String.format("%.2f", book.getPrice()) %></td>
                <td>
                    <a href="${pageContext.request.contextPath}/admin/edit-book.jsp?isbn=<%= book.getIsbn() %>">Edit</a> |
                    <a href="${pageContext.request.contextPath}/admin/delete-book.jsp?isbn=<%= book.getIsbn() %>" 
                       onclick="return confirm('Are you sure you want to delete this book?');">Delete</a>
                </td>
            </tr>
        <% } } %>
    </table>
    
    <br>
    <a href="${pageContext.request.contextPath}/admin/dashboard.jsp">Back to Dashboard</a>
</body>
</html>