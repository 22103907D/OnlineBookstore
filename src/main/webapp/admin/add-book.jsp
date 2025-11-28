<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="bookstore.User" %>
<html>
<head><title>Add Book</title></head>
<body>
    <% 
        // Admin role validation
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            response.sendRedirect("${pageContext.request.contextPath}/login.jsp?message=Access denied: Admin only");
            return;
        }
    %>
    <h3>Add New Book</h3>
    <form action="${pageContext.request.contextPath}/admin/add-book-servlet" method="post">
        ISBN: <input type="text" name="isbn" required><br>
        Title: <input type="text" name="title" required><br>
        Author: <input type="text" name="author" required><br>
        Edition: <input type="number" name="edition" required><br>
        Publisher: <input type="text" name="publisher" required><br>
        Copyright: <input type="text" name="copyright" required><br>
        Price: <input type="number" name="price" step="0.01" required><br>
        <input type="submit" value="Add Book">
        <a href="${pageContext.request.contextPath}/admin/manage-books.jsp">Cancel</a>
    </form>
</body>
</html>