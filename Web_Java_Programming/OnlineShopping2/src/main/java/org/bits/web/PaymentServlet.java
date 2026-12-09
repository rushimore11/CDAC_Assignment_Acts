package org.bits.web;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.bits.web.cart.Cart;

public class PaymentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userName") == null) {
            response.sendRedirect("login.html");
            return;
        }

        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null || cart.getTotalAmount() <= 0) {
            response.sendRedirect("Category");
            return;
        }

        String username = (String) session.getAttribute("userName");
        double totalAmount = cart.getTotalAmount();
        String cardNo = request.getParameter("card_no");
        String expiryDate = request.getParameter("expiry_date");
        String cvv = request.getParameter("cvv");

        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/onlineshop", "root", "root");
            con.setAutoCommit(false);

            // 1. Validate Card Details & Check Balance
            PreparedStatement psCheck = con.prepareStatement(
                "SELECT balance FROM credit_card WHERE card_no=? AND expiry_date=? AND cvv=?"
            );
            psCheck.setString(1, cardNo);
            psCheck.setString(2, expiryDate);
            psCheck.setString(3, cvv);
            ResultSet rs = psCheck.executeQuery();

            if (!rs.next()) {
                out.println("<h3 style='color:red;'>Payment Failed: Invalid Card Details!</h3>");
                out.println("<a href='payment.html'>Try Again</a>");
                return;
            }

            double currentBalance = rs.getDouble("balance");
            if (currentBalance < totalAmount) {
                PreparedStatement psFail = con.prepareStatement(
                    "INSERT INTO transactions (username, card_no, amount, status) VALUES (?, ?, ?, 'FAILED_LOW_BAL')"
                );
                psFail.setString(1, username);
                psFail.setString(2, cardNo);
                psFail.setDouble(3, totalAmount);
                psFail.executeUpdate();
                con.commit();

                out.println("<h3 style='color:red;'>Payment Failed: Insufficient Balance!</h3>");
                out.println("<a href='payment.html'>Use Another Card</a>");
                return;
            }

            // 2. Deduct Balance from Credit Card
            PreparedStatement psDeduct = con.prepareStatement(
                "UPDATE credit_card SET balance = balance - ? WHERE card_no = ?"
            );
            psDeduct.setDouble(1, totalAmount);
            psDeduct.setString(2, cardNo);
            psDeduct.executeUpdate();

            // 3. Record Successful Transaction
            PreparedStatement psTxn = con.prepareStatement(
                "INSERT INTO transactions (username, card_no, amount, status) VALUES (?, ?, ?, 'SUCCESS')",
                Statement.RETURN_GENERATED_KEYS
            );
            psTxn.setString(1, username);
            psTxn.setString(2, cardNo);
            psTxn.setDouble(3, totalAmount);
            psTxn.executeUpdate();

            ResultSet rsKeys = psTxn.getGeneratedKeys();
            int txnId = rsKeys.next() ? rsKeys.getInt(1) : 0;

            con.commit();
            cart.clearCart();

            out.println("<h2 style='color:green;'>Payment Successful!</h2>");
            out.println("<p>Transaction ID: <b>TXN-" + txnId + "</b></p>");
            out.println("<p>Amount Paid: <b>Rs. " + totalAmount + "</b></p>");
            out.println("<p>Remaining Card Balance: <b>Rs. " + (currentBalance - totalAmount) + "</b></p>");
            out.println("<a href='Category'>Continue Shopping</a> | <a href='Logout'>Logout</a>");

        } catch (Exception e) {
            try { if (con != null) con.rollback(); } catch (SQLException ex) {}
            e.printStackTrace(out);
        } finally {
            try { if (con != null) con.close(); } catch (SQLException ex) {}
        }
    }
}
