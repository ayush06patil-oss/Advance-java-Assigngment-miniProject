package bank;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class AccountDAO {
    private final TransactionDAO transactionDAO = new TransactionDAO();

    public int createAccount(Account account) throws SQLException {
        String sql = "INSERT INTO accounts "
                + "(account_holder, email, balance, account_type, created_date) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, account.getAccountHolder());
            ps.setString(2, account.getEmail());
            ps.setBigDecimal(3, account.getBalance());
            ps.setString(4, account.getAccountType());
            ps.setDate(5, account.getCreatedDate());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int id = keys.getInt(1);
                    if (account.getBalance().compareTo(BigDecimal.ZERO) > 0) {
                        transactionDAO.logTransaction(conn, id, "CREDIT",
                                account.getBalance(), "Opening balance");
                    }
                    return id;
                }
            }
        }
        throw new SQLException("Account was created but its ID could not be retrieved.");
    }

    public void deposit(int accountId, BigDecimal amount) throws SQLException {
        validateAmount(amount);
        String sql = "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setBigDecimal(1, amount);
                ps.setInt(2, accountId);
                if (ps.executeUpdate() == 0) throw new SQLException("Account not found.");
                transactionDAO.logTransaction(conn, accountId, "CREDIT", amount, "Cash deposit");
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public void withdraw(int accountId, BigDecimal amount) throws SQLException {
        validateAmount(amount);
        String sql = "UPDATE accounts SET balance = balance - ? "
                + "WHERE account_id = ? AND balance >= ?";
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setBigDecimal(1, amount);
                ps.setInt(2, accountId);
                ps.setBigDecimal(3, amount);
                if (ps.executeUpdate() == 0) {
                    throw new SQLException("Account not found or insufficient balance.");
                }
                transactionDAO.logTransaction(conn, accountId, "DEBIT", amount, "Cash withdrawal");
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public void transfer(int fromId, int toId, BigDecimal amount) throws SQLException {
        validateAmount(amount);
        if (fromId == toId) throw new SQLException("Source and destination must be different.");
        String debit = "UPDATE accounts SET balance = balance - ? "
                + "WHERE account_id = ? AND balance >= ?";
        String credit = "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            try {
                try (PreparedStatement ps = conn.prepareStatement(debit)) {
                    ps.setBigDecimal(1, amount);
                    ps.setInt(2, fromId);
                    ps.setBigDecimal(3, amount);
                    if (ps.executeUpdate() == 0) {
                        throw new SQLException("Source account not found or insufficient balance.");
                    }
                }
                try (PreparedStatement ps = conn.prepareStatement(credit)) {
                    ps.setBigDecimal(1, amount);
                    ps.setInt(2, toId);
                    if (ps.executeUpdate() == 0) throw new SQLException("Destination account not found.");
                }
                transactionDAO.logTransaction(conn, fromId, "DEBIT", amount,
                        "Transfer to account " + toId);
                transactionDAO.logTransaction(conn, toId, "CREDIT", amount,
                        "Transfer from account " + fromId);
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public void viewAccount(int accountId) throws SQLException {
        String sql = "SELECT * FROM accounts WHERE account_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, accountId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) printAccount(rs);
                else System.out.println("Account not found.");
            }
        }
    }

    public void viewAllAccounts() throws SQLException {
        String sql = "SELECT * FROM accounts ORDER BY account_id";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            ResultSetMetaData md = rs.getMetaData();
            int columns = md.getColumnCount();
            System.out.println("\n--- All Bank Accounts ---");
            for (int i = 1; i <= columns; i++) {
                System.out.printf("%-20s", md.getColumnName(i));
            }
            System.out.println();
            for (int i = 1; i <= columns; i++) System.out.print("--------------------");
            System.out.println();
            while (rs.next()) {
                for (int i = 1; i <= columns; i++) {
                    Object value = rs.getObject(i);
                    System.out.printf("%-20s", value == null ? "NULL" : value.toString());
                }
                System.out.println();
            }
        }
    }

    public void batchCreateAccounts(List<Account> accounts) throws SQLException {
        String sql = "INSERT INTO accounts "
                + "(account_holder, email, balance, account_type, created_date) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            conn.setAutoCommit(false);
            try {
                for (Account a : accounts) {
                    ps.setString(1, a.getAccountHolder());
                    ps.setString(2, a.getEmail());
                    ps.setBigDecimal(3, a.getBalance());
                    ps.setString(4, a.getAccountType());
                    ps.setDate(5, a.getCreatedDate());
                    ps.addBatch();
                }
                int[] results = ps.executeBatch();
                conn.commit();
                System.out.println("Batch completed. Processed " + results.length + " account(s).");
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    // Bonus: demonstrates an updatable ResultSet.
    public void updateBalanceUsingResultSet(int accountId, BigDecimal newBalance)
            throws SQLException {
        if (newBalance == null || newBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new SQLException("Balance cannot be negative.");
        }
        String sql = "SELECT account_id, balance FROM accounts WHERE account_id = " + accountId;
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,
                     ResultSet.CONCUR_UPDATABLE);
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                rs.updateBigDecimal("balance", newBalance);
                rs.updateRow();
                System.out.println("Balance updated using updatable ResultSet.");
            } else {
                System.out.println("Account not found.");
            }
        }
    }

    private void printAccount(ResultSet rs) throws SQLException {
        System.out.println("\nAccount ID    : " + rs.getInt("account_id"));
        System.out.println("Holder Name   : " + rs.getString("account_holder"));
        System.out.println("Email         : " + rs.getString("email"));
        System.out.println("Balance       : " + rs.getBigDecimal("balance"));
        System.out.println("Account Type  : " + rs.getString("account_type"));
        System.out.println("Created Date  : " + rs.getDate("created_date"));
    }

    private void validateAmount(BigDecimal amount) throws SQLException {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new SQLException("Amount must be greater than zero.");
        }
    }
}
