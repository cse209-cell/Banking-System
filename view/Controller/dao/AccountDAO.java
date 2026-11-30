// File: dao/AccountDAO.java
package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AccountDAO {
    private static final String DB_URL = "jdbc:sqlite:banking.db";

    public void saveAccountBalance(String accountNumber, double balance) {
        String sql = "UPDATE accounts SET balance = ? WHERE account_number = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDouble(1, balance);
            pstmt.setString(2, accountNumber);
            pstmt.executeUpdate();
            System.out.println("Database successfully updated!");

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
