<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="bookstore.User, bookstore.UserDAO" %>
<html>
<head>
    <title>Delete User</title>
</head>
<body>
    <h3>Delete User Confirmation</h3>
    <% 
        // Handle potential null parameters and format errors
        String idParam = request.getParameter("id");
        if (idParam == null || idParam.trim().isEmpty()) {
            out.println("<p style='color:red;'>User ID cannot be empty</p>");
            out.println("<a href='${pageContext.request.contextPath}/admin/manage-users.jsp'>Return to User Management</a>");
            return;
        }

        int userId;
        try {
            userId = Integer.parseInt(idParam.trim());
        } catch (NumberFormatException e) {
            out.println("<p style='color:red;'>Invalid user ID format</p>");
            out.println("<a href='${pageContext.request.contextPath}/admin/manage-users.jsp'>Return to User Management</a>");
            return;
        }

        // Verify admin access
        User currentUser = (User) session.getAttribute("user");
        if (currentUser == null || !"admin".equals(currentUser.getRole())) {
            response.sendRedirect("${pageContext.request.contextPath}/login.jsp?message=Access denied: Admin privileges required");
            return;
        }

        // Prevent self-deletion
        if (userId == currentUser.getId()) {
            out.println("<p style='color:red;'>Cannot delete your own admin account</p>");
            out.println("<a href='${pageContext.request.contextPath}/admin/manage-users.jsp'>Return to User Management</a>");
            return;
        }

        UserDAO userDAO = new UserDAO();
        User targetUser = userDAO.getUserById(userId);
    %>

    <% if (targetUser == null) { %>
        <p style='color:red;'>No user found with ID: <%= userId %></p>
        <a href="${pageContext.request.contextPath}/admin/manage-users.jsp">Return to User Management</a>
    <% } else { %>
        <p>Are you sure you want to delete the following user?</p>
        <p><strong>Username:</strong> <%= targetUser.getUsername() %></p>
        <p><strong>Role:</strong> <%= targetUser.getRole() %></p>
        
        <!-- Form uses absolute path for proper Servlet mapping -->
        <form action="${pageContext.request.contextPath}/admin/delete-user-confirm" method="post">
            <input type="hidden" name="id" value="<%= userId %>">
            <input type="submit" value="Confirm Deletion" 
                   onclick="return confirm('This action cannot be undone. Are you sure you want to delete this user?');">
            <a href="${pageContext.request.contextPath}/admin/manage-users.jsp">Cancel</a>
        </form>
    <% } %>
</body>
</html>