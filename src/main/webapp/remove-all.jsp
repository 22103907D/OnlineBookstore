<%@ page import="bookstore.ShoppingCart" %>
<%
    ShoppingCart cart = (ShoppingCart) session.getAttribute("shoppingCart");
    
    if (cart != null) {
        cart.clear();
    }
    
    response.sendRedirect("show-order.jsp");
    return;
%>