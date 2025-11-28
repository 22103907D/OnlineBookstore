<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Login</title></head>
<body>
    <h3>Login</h3>
    <% String message = request.getParameter("message");
       if (message != null) { %>
        <p style="color: red;"><%= message %></p>
    <% } %>
    <form action="LoginServlet" method="post">
        Username: <input type="text" name="username" required><br>
        Password: <input type="password" name="password" required><br>
        <input type="submit" value="Login">
    </form>
</body>
</html>