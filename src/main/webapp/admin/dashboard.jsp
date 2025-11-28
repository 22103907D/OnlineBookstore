<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="bookstore.User" %>
<html>
<head><title>Admin Dashboard</title></head>
<body>
    <% 
        User user = (User) session.getAttribute("user");
        // Restrict access to admin only
        if (user == null || !"admin".equals(user.getRole())) {
            response.sendRedirect("${pageContext.request.contextPath}/login.jsp?message=Access denied: Admin privileges required");
            return;
        }
    %>
    <h3>Welcome, <%= user.getUsername() %> (Admin)</h3>
    <a href="${pageContext.request.contextPath}/admin/manage-books.jsp">Manage Books</a><br>
    <a href="${pageContext.request.contextPath}/admin/manage-users.jsp">Manage Users</a><br>
    <form action="${pageContext.request.contextPath}/LogoutServlet" method="post">
        <input type="submit" value="Log Out">
    </form>
</body>
</html>