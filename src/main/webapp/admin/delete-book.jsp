<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="bookstore.Book, bookstore.BookDAO" %>
<html>
<head>
    <title>Delete Book</title>
</head>
<body>
    <h3>Delete Book Confirmation</h3>
    <% 
        // Get ISBN parameter and handle null/format issues
        String isbn = request.getParameter("isbn");
        if (isbn == null || isbn.trim().isEmpty()) {
            out.println("<p style='color: red;'>ISBN cannot be empty</p>");
            out.println("<a href='${pageContext.request.contextPath}/admin/manage-books.jsp'>Return to Book Management</a>");
            return;
        }
        isbn = isbn.trim(); // Remove leading/trailing whitespace
        
        BookDAO bookDAO = new BookDAO();
        Book book = bookDAO.getBookByIsbn(isbn);
    %>

    <% if (book == null) { %>
        <p style='color: red;'>No book found with ISBN: <%= isbn %></p>
        <a href="${pageContext.request.contextPath}/admin/manage-books.jsp">Return to Book Management</a>
    <% } else { %>
        <p>Are you sure you want to delete the following book?</p>
        <p><strong>ISBN：</strong> <%= book.getIsbn() %></p>
        <p><strong>Title：</strong> <%= book.getTitle() %></p>
        <p><strong>Author：</strong> <%= book.getAuthor() %></p>
        <p><strong>Price：</strong> $<%= book.getPrice() %></p>
        
        <!-- Form uses absolute path and includes deletion confirmation popup -->
        <form action="${pageContext.request.contextPath}/admin/delete-book-confirm" method="post">
            <input type="hidden" name="isbn" value="<%= book.getIsbn() %>">
            <input type="submit" value="Confirm Deletion" 
                   onclick="return confirm('This action cannot be undone. Are you sure you want to delete this book?');">
            <a href="${pageContext.request.contextPath}/admin/manage-books.jsp">Cancel</a>
        </form>
    <% } %>
</body>
</html>