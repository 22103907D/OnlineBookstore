<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="bookstore.Book, bookstore.BookDAO, bookstore.User" %>
<html>
<head><title>Edit Book</title></head>
<body>
    <% 
        // Admin role validation
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            response.sendRedirect("${pageContext.request.contextPath}/login.jsp?message=Access denied: Admin only");
            return;
        }
        
        String isbn = request.getParameter("isbn");
        if (isbn == null || isbn.trim().isEmpty()) {
            response.sendRedirect("${pageContext.request.contextPath}/admin/manage-books.jsp?message=Invalid ISBN");
            return;
        }
        
        BookDAO bookDAO = new BookDAO();
        Book book = bookDAO.getBookByIsbn(isbn.trim());
        if (book == null) {
            response.sendRedirect("${pageContext.request.contextPath}/admin/manage-books.jsp?message=Book not found");
            return;
        }
    %>
    <h3>Edit Book</h3>
    <form action="${pageContext.request.contextPath}/admin/update-book" method="post">
        <input type="hidden" name="isbn" value="<%= book.getIsbn() %>">
        Title: <input type="text" name="title" value="<%= book.getTitle() %>" required><br>
        Author: <input type="text" name="author" value="<%= book.getAuthor() %>" required><br>
        Edition: <input type="number" name="edition" value="<%= book.getEditionNumber() %>" required><br>
        Publisher: <input type="text" name="publisher" value="<%= book.getPublisher() %>" required><br>
        Copyright: <input type="text" name="copyright" value="<%= book.getCopyright() %>" required><br>
        Price: <input type="number" name="price" step="0.01" value="<%= book.getPrice() %>" required><br>
        <input type="submit" value="Update">
        <a href="${pageContext.request.contextPath}/admin/manage-books.jsp">Cancel</a>
    </form>
</body>
</html>