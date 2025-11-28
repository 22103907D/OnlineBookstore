<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="bookstore.ShoppingCart" %>
<html>
<head>
    <title>Check Out</title>
</head>
<body>
    <% 
        ShoppingCart cart = (ShoppingCart) session.getAttribute("shoppingCart");
        double total = (cart != null) ? cart.getTotalPrice() : 0;
    %>
    <h3>Your total purchase is: <%= total %></h3>
    
    <p>To purchase the item in your shopping cart, please provide us the following information:</p>
    
    <form action="ReceiptServlet" method="post">
        <label for="name">Name:</label>
        <input type="text" id="name" name="name" value="Chris and Awwab" required><br><br>
        
        <label for="card">Credit Card Number:</label>
        <input type="text" id="card" name="card" value="22100647" required><br><br>
        
        <input type="submit" value="Submit Information">
        <input type="button" value="Cancel" onclick="location.href='show-order.jsp'">
    </form>
</body>
</html>