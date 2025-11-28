<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="bookstore.Book" %>
<html>
<head>
    <title>Book Information</title>
    <style>
        /* Simple table and page layout styling */
        table { border-collapse: collapse; margin: 20px auto; }
        th, td { padding: 8px 12px; text-align: left; }
        th { background-color: #f0f0f0; }
        .header { margin: 10px 0; }
        .center { text-align: center; }
    </style>
</head>
<body>
    <!-- Student information -->
    <div class="header">
        <span>Student Name: Chris and Awwab</span><br>
        <span>Student ID: 22100647D</span>
    </div>

    <!-- Current time -->
    <div class="center">
        The time now is: <%= new java.util.Date() %>
    </div>

    <% 
        // Get the list of found books from the Session (set by the previous Servlet)
        ArrayList<Book> books = (ArrayList<Book>) session.getAttribute("foundBooks");
        int bookCount = (books != null) ? books.size() : 0;
    %>

    <!-- Book list table -->
    <% if (books == null || bookCount == 0) { %>
        <!-- Display message when no books are found -->
        <div class="center">
            <p>No books found. Please try another search.</p>
        </div>
    <% } else { %>
        <!-- Display table when books are found -->
        <table border="1">
            <tr>
                <th>ISBN</th>
                <th>Title</th>
                <th>Author</th>
                <th>Edition</th>
                <th>Publisher</th>
                <th>Copyright</th>
                <th>Action</th>
            </tr>

            <% for (int i = 0; i < bookCount; i++) { 
                Book currentBook = books.get(i);
                // Skip null elements to avoid null pointer exceptions
                if (currentBook == null) continue;
            %>
            <tr>
                <td><%= currentBook.getIsbn() %></td>
                <td><%= currentBook.getTitle() %></td>
                <td><%= currentBook.getAuthor() %></td>
                <td><%= currentBook.getEditionNumber() %></td>
                <td><%= currentBook.getPublisher() %></td>
                <td><%= currentBook.getCopyright() %></td>
                <!-- Pass the book index to OrderServlet, ensuring the parameter name matches the Servlet -->
                <td><a href="OrderServlet?bookIndex=<%= i %>">Add to Cart</a></td>
            </tr>
            <% } %>
        </table>
    <% } %>

    <!-- Link to return to homepage -->
    <div class="center" style="margin-top: 20px;">
        <a href="SearchBook.html">Return to Home</a>
    </div>
</body>
</html>