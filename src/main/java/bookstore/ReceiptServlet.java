package bookstore;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/ReceiptServlet")
public class ReceiptServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        // get parameter
        String name = request.getParameter("name").trim();
        String cardNum = request.getParameter("card").trim();
        
        // test not empty
        if (name.isEmpty() || cardNum.isEmpty()) {
            out.println("<h3>Error: Missing Name or Credit Card Number</h3>");
            out.println("<a href='check-out.jsp'>Go Back</a>");
            return;
        }
        
        // test card number is word
        try {
            Long.parseLong(cardNum); // try changing to number
        } catch (NumberFormatException e) {
            out.println("<h3>Error: Invalid Credit Card Number</h3>");
            out.println("<a href='check-out.jsp'>Go Back</a>");
            return;
        }
        
        // validation success
        HttpSession session = request.getSession();
        ShoppingCart cart = (ShoppingCart) session.getAttribute("shoppingCart");
        double total = (cart != null) ? cart.getTotalPrice() : 0;
        
        out.println("<h3>Receipt</h3>");
        out.println("<p>Name: " + name + "</p>");
        out.println("<p>Credit Card: " + cardNum + "</p>");
        out.println("<p>Total: " + total + "</p>");
        out.println("<p>Thank you for your purchase!</p>");
    }
}