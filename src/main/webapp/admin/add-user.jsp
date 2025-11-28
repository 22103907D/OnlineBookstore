<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="bookstore.User" %>
<html>
<head><title>Add User</title></head>
<body>
    <% 
        // Admin role validation
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            response.sendRedirect("${pageContext.request.contextPath}/login.jsp?message=Access denied: Admin only");
            return;
        }
    %>
    <h3>Add New User</h3>
    <form action="${pageContext.request.contextPath}/admin/add-user-servlet" method="post">
        Username: <input type="text" name="username" required><br>
        Password: <input type="password" name="password" required><br>
        Role: 
        <select name="role" required>
            <option value="student">Student</option>
            <option value="admin">Admin</option>
        </select><br>
        <input type="submit" value="Add User">
        <a href="${pageContext.request.contextPath}/admin/manage-users.jsp">Cancel</a>
    </form>
</body>
</html>