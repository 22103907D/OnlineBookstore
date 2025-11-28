<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="bookstore.User" %>
<html>
<head><title>Student Dashboard</title></head>
<body>
    <% 
        User user = (User) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect("${pageContext.request.contextPath}/login.jsp?message=Please log in first");
            return;
        }
        // Prevent admin from accessing student dashboard
        if ("admin".equals(user.getRole())) {
            response.sendRedirect("${pageContext.request.contextPath}/admin/dashboard.jsp");
            return;
        }
    %>
    <h3>Welcome, <%= user.getUsername() %></h3>
    <a href="${pageContext.request.contextPath}/student/search-books.jsp">Advanced Book Search</a><br>
    <a href="${pageContext.request.contextPath}/student/purchased-books.jsp">Purchased Books</a><br>
    <a href="${pageContext.request.contextPath}/student/cart.jsp">My Cart</a><br>
    <a href="${pageContext.request.contextPath}/student/wishlist.jsp">My Wishlist</a><br>
    <form action="${pageContext.request.contextPath}/LogoutServlet" method="post">
        <input type="submit" value="Log Out">
    </form>
</body>
</html>