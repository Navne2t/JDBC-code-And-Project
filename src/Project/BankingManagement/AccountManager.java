package BankingManagement;

import java.sql.*;
import java.util.Scanner;

public class AccountManager {

    private Connection connection;
    private Scanner scanner;

    public AccountManager(Connection connection, Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;
    }


    // 1. DEBIT MONEY
    public void debit_money(long account_number) {
        scanner.nextLine(); // Clear buffer

        System.out.print("Enter Amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Enter Security Pin: ");
        String security_pin = scanner.nextLine();

        try {
            connection.setAutoCommit(false);

            String query = "SELECT * FROM Accounts WHERE account_number = ? AND security_pin = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setLong(1, account_number);
            preparedStatement.setString(2, security_pin);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {

                double current_balance = resultSet.getDouble("balance");

                if (amount <= current_balance) {

                    String debit_query = "UPDATE Accounts SET balance = balance - ? WHERE account_number = ?";
                    PreparedStatement debitStmt = connection.prepareStatement(debit_query);
                    debitStmt.setDouble(1, amount);
                    debitStmt.setLong(2, account_number);

                    int rows = debitStmt.executeUpdate();

                    if (rows > 0) {
                        System.out.println("Rs. " + amount + " debited Successfully");
                        connection.commit();
                    } else {
                        System.out.println("Transaction Failed!");
                        connection.rollback();
                    }

                } else {
                    System.out.println("Insufficient Balance!");
                    connection.rollback();
                }

            } else {
                System.out.println("Invalid Account Number or Security Pin!");
                connection.rollback();
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            try { connection.rollback(); } catch (SQLException ex) {}
        } finally {
            try { connection.setAutoCommit(true); } catch (SQLException e) {}
        }
    }


    // 2. CREDIT MONEY
    public void credit_money(long account_number) {
        scanner.nextLine(); // clear buffer

        System.out.print("Enter Amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Enter Security Pin: ");
        String security_pin = scanner.nextLine();

        try {
            connection.setAutoCommit(false);

            String query = "SELECT * FROM Accounts WHERE account_number = ? AND security_pin = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setLong(1, account_number);
            preparedStatement.setString(2, security_pin);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {

                String credit_query = "UPDATE Accounts SET balance = balance + ? WHERE account_number = ?";
                PreparedStatement creditStmt = connection.prepareStatement(credit_query);
                creditStmt.setDouble(1, amount);
                creditStmt.setLong(2, account_number);

                int rows = creditStmt.executeUpdate();

                if (rows > 0) {
                    System.out.println("Rs. " + amount + " credited Successfully");
                    connection.commit();
                } else {
                    System.out.println("Transaction Failed!");
                    connection.rollback();
                }

            } else {
                System.out.println("Invalid Account Number or Security Pin!");
                connection.rollback();
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            try { connection.rollback(); } catch (SQLException ex) {}
        } finally {
            try { connection.setAutoCommit(true); } catch (SQLException e) {}
        }
    }


    // 3. TRANSFER MONEY
    public void transfer_money(long sender_account_number) {
        scanner.nextLine(); // Clear buffer

        System.out.print("Enter Receiver Account Number: ");
        long receiver_account_number = scanner.nextLong();

        System.out.print("Enter Amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Enter Security Pin: ");
        String security_pin = scanner.nextLine();

        try {
            connection.setAutoCommit(false);

            // Validate sender
            String query = "SELECT * FROM Accounts WHERE account_number = ? AND security_pin = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setLong(1, sender_account_number);
            preparedStatement.setString(2, security_pin);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {

                double current_balance = resultSet.getDouble("balance");

                if (amount <= current_balance) {

                    // debit sender
                    String debit_query = "UPDATE Accounts SET balance = balance - ? WHERE account_number = ?";
                    PreparedStatement debitPrepared = connection.prepareStatement(debit_query);
                    debitPrepared.setDouble(1, amount);
                    debitPrepared.setLong(2, sender_account_number);

                    // credit receiver
                    String credit_query = "UPDATE Accounts SET balance = balance + ? WHERE account_number = ?";
                    PreparedStatement creditPrepared = connection.prepareStatement(credit_query);
                    creditPrepared.setDouble(1, amount);
                    creditPrepared.setLong(2, receiver_account_number);

                    int debitRows = debitPrepared.executeUpdate();
                    int creditRows = creditPrepared.executeUpdate();

                    if (debitRows > 0 && creditRows > 0) {
                        System.out.println("Transaction Successful!");
                        System.out.println("Rs. " + amount + " transferred successfully.");
                        connection.commit();
                    } else {
                        System.out.println("Transaction Failed!");
                        connection.rollback();
                    }

                } else {
                    System.out.println("Insufficient Balance!");
                    connection.rollback();
                }

            } else {
                System.out.println("Invalid Account Number or Security Pin!");
                connection.rollback();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            try { connection.rollback(); } catch (SQLException ex) {}
        } finally {
            try { connection.setAutoCommit(true); } catch (SQLException e) {}
        }
    }

    // 4. GET BALANCE
    public void getBalance(long account_number) {
        scanner.nextLine();

        System.out.print("Enter Security Pin: ");
        String security_pin = scanner.nextLine();

        try {
            String balance_query = "SELECT balance FROM Accounts WHERE account_number = ? AND security_pin = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(balance_query);
            preparedStatement.setLong(1, account_number);
            preparedStatement.setString(2, security_pin);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                double balance = resultSet.getDouble("balance");
                System.out.println("Balance: " + balance);
            } else {
                System.out.println("Invalid Pin!");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
