<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Order Confirmation</title>
</head>
<body>
    <h3>Order Confirmed!</h3>
    <p>Thank you for your purchase. Your order has been placed successfully.</p>
    
    <!-- Link using absolute path to student dashboard -->
    <a href="${pageContext.request.contextPath}/student/dashboard.jsp">Back to Dashboard</a>
</body>
</html>