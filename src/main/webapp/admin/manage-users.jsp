<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, bookstore.User, bookstore.UserDAO" %>
<html>
<head>
    <title>Manage Users</title>
</head>
<body>
    <% 
        User currentUser = (User) session.getAttribute("user");
        // Restrict access to admin users only
        if (currentUser == null || !"admin".equals(currentUser.getRole())) {
            response.sendRedirect("${pageContext.request.contextPath}/login.jsp?message=Access denied: Admin privileges required");
            return;
        }
    %>
    <h3>Manage Users</h3>
    
    <% 
        // Display status message if available
        String message = request.getParameter("message");
        if (message != null && !message.trim().isEmpty()) {
            out.println("<p style='color: blue;'>" + message + "</p>");
        }
    %>
    
    <a href="${pageContext.request.contextPath}/admin/add-user.jsp">Add New User</a><br><br>
    
    <% 
        UserDAO userDAO = new UserDAO();
        List<User> originalUsers = userDAO.getAllUsers(); // Original users with database IDs
        List<User> displayUsers = userDAO.getAllUsersWithSequentialDisplayIds(); // Users with sequential display IDs
    %>
    
    <table border="1" cellpadding="5" cellspacing="0">
        <tr>
            <th>Display ID</th>
            <th>Username</th>
            <th>Role</th>
            <th>Action</th>
        </tr>
        
        <% if (displayUsers.isEmpty()) { %>
            <tr>
                <td colspan="4">No users found in the system.</td>
            </tr>
        <% } else { 
            for (int i = 0; i < displayUsers.size(); i++) { 
                User displayUser = displayUsers.get(i);
                User originalUser = originalUsers.get(i); // Get matching original user
                boolean isCurrentAdmin = (originalUser.getId() == currentUser.getId());
        %>
            <tr>
                <td><%= displayUser.getId() %></td> <!-- Show sequential ID (1, 2, 3, 4...) -->
                <td><%= displayUser.getUsername() %></td>
                <td><%= displayUser.getRole() %></td>
                <td>
                    <% if (isCurrentAdmin) { %>
                        <span style="color: #999;">Cannot delete self</span>
                    <% } else { %>
                        <!-- Use original database ID for deletion -->
                        <a href="${pageContext.request.contextPath}/admin/delete-user.jsp?id=<%= originalUser.getId() %>"
                           onclick="return confirm('Are you sure you want to delete this user? This action cannot be undone.');">
                            Delete
                        </a>
                    <% } %>
                </td>
            </tr>
        <% } } %>
    </table>
    
    <br>
    <a href="${pageContext.request.contextPath}/admin/dashboard.jsp">Back to Dashboard</a>
</body>
</html>