package bank;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TransactionDAO {

    public void logTransaction(Connection conn, int accountId, String type,
                               BigDecimal amount, String description) throws SQLException {
        String sql = "INSERT INTO transactions "
                + "(account_id, txn_type, amount, description) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, accountId);
            ps.setString(2, type);
            ps.setBigDecimal(3, amount);
            ps.setString(4, description);
            ps.executeUpdate();
        }
    }

    public void showMiniStatement(int accountId) {
        String sql = "SELECT txn_id, txn_type, amount, txn_date, description "
                + "FROM transactions WHERE account_id = ? ORDER BY txn_date DESC LIMIT 5";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, accountId);
            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("\n--- Last 5 Transactions ---");
                System.out.printf("%-8s %-10s %-12s %-22s %s%n",
                        "Txn ID", "Type", "Amount", "Date", "Description");
                boolean found = false;
                while (rs.next()) {
                    found = true;
                    System.out.printf("%-8d %-10s %-12s %-22s %s%n",
                            rs.getInt("txn_id"), rs.getString("txn_type"),
                            rs.getBigDecimal("amount"), rs.getTimestamp("txn_date"),
                            rs.getString("description"));
                }
                if (!found) System.out.println("No transactions found.");
            }
        } catch (SQLException e) {
            printSqlError(e);
        }
    }

    static void printSqlError(SQLException e) {
        System.out.println("Database error:");
        while (e != null) {
            System.out.println("Error Code: " + e.getErrorCode());
            System.out.println("SQL State : " + e.getSQLState());
            System.out.println("Message   : " + e.getMessage());
            e = e.getNextException();
        }
    }
}
