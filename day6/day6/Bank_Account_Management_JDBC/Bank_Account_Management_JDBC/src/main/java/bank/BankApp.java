package bank;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankApp {
    private static final Scanner sc = new Scanner(System.in);
    private static final AccountDAO accountDAO = new AccountDAO();
    private static final TransactionDAO transactionDAO = new TransactionDAO();

    public static void main(String[] args) {
        System.out.println("===== BANK ACCOUNT MANAGEMENT SYSTEM =====");
        try {
            // Verify database connection before showing the menu.
            DBConnection.getConnection().close();
            System.out.println("Database connected successfully.");
        } catch (SQLException e) {
            TransactionDAO.printSqlError(e);
            System.out.println("\nCheck MySQL is running, database exists, and DBConnection password is correct.");
            return;
        }

        while (true) {
            showMenu();
            int choice = readInt("Enter your choice: ");
            try {
                switch (choice) {
                    case 1 -> createAccount();
                    case 2 -> deposit();
                    case 3 -> withdraw();
                    case 4 -> transfer();
                    case 5 -> viewAccount();
                    case 6 -> accountDAO.viewAllAccounts();
                    case 7 -> miniStatement();
                    case 8 -> batchCreate();
                    case 9 -> {
                        System.out.println("Thank you for using the Bank Management System.");
                        sc.close();
                        return;
                    }
                    case 10 -> updateBalanceBonus();
                    default -> System.out.println("Invalid choice. Please select 1-10.");
                }
            } catch (SQLException e) {
                TransactionDAO.printSqlError(e);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid input: " + e.getMessage());
            }
            System.out.println();
        }
    }

    private static void showMenu() {
        System.out.println("\n1. Create New Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Fund Transfer");
        System.out.println("5. View Account Details");
        System.out.println("6. View All Accounts");
        System.out.println("7. Mini Statement");
        System.out.println("8. Batch Create Accounts");
        System.out.println("9. Exit");
        System.out.println("10. Update Balance via Updatable ResultSet (Bonus)");
    }

    private static void createAccount() throws SQLException {
        System.out.print("Account holder name: ");
        String name = sc.nextLine().trim();
        System.out.print("Email: ");
        String email = sc.nextLine().trim();
        System.out.print("Account type (Savings/Current): ");
        String type = sc.nextLine().trim();
        BigDecimal opening = readAmount("Opening balance (0 or more): ");
        if (opening.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }
        Account a = new Account(name, email, opening, type, Date.valueOf(LocalDate.now()));
        int id = accountDAO.createAccount(a);
        System.out.println("Account created successfully. Account ID: " + id);
    }

    private static void deposit() throws SQLException {
        int id = readInt("Account ID: ");
        BigDecimal amount = readAmount("Amount to deposit: ");
        accountDAO.deposit(id, amount);
        System.out.println("Deposit successful.");
    }

    private static void withdraw() throws SQLException {
        int id = readInt("Account ID: ");
        BigDecimal amount = readAmount("Amount to withdraw: ");
        accountDAO.withdraw(id, amount);
        System.out.println("Withdrawal successful.");
    }

    private static void transfer() throws SQLException {
        int from = readInt("From account ID: ");
        int to = readInt("To account ID: ");
        BigDecimal amount = readAmount("Amount to transfer: ");
        accountDAO.transfer(from, to, amount);
        System.out.println("Fund transfer successful.");
    }

    private static void viewAccount() throws SQLException {
        int id = readInt("Account ID: ");
        accountDAO.viewAccount(id);
    }

    private static void miniStatement() {
        int id = readInt("Account ID: ");
        transactionDAO.showMiniStatement(id);
    }

    private static void batchCreate() throws SQLException {
        int count = readInt("How many accounts do you want to create? ");
        if (count <= 0 || count > 100) {
            throw new IllegalArgumentException("Enter a number from 1 to 100.");
        }
        List<Account> accounts = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            System.out.println("\nAccount " + i);
            System.out.print("Holder name: ");
            String name = sc.nextLine().trim();
            System.out.print("Email: ");
            String email = sc.nextLine().trim();
            System.out.print("Account type (Savings/Current): ");
            String type = sc.nextLine().trim();
            BigDecimal balance = readAmount("Opening balance: ");
            if (balance.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException("Opening balance cannot be negative.");
            }
            accounts.add(new Account(name, email, balance, type, Date.valueOf(LocalDate.now())));
        }
        accountDAO.batchCreateAccounts(accounts);
    }

    private static void updateBalanceBonus() throws SQLException {
        int id = readInt("Account ID: ");
        BigDecimal balance = readAmount("New balance: ");
        accountDAO.updateBalanceUsingResultSet(id, balance);
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Please enter a whole number.");
        }
    }

    private static BigDecimal readAmount(String prompt) {
        System.out.print(prompt);
        try {
            return new BigDecimal(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Please enter a valid amount.");
        }
    }
}
