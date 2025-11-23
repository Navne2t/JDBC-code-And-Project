package Basic;
import java.sql.*;
import java.util.Scanner;

public class TransactionHandeling {

    private static final String url = "jdbc:mysql://localhost:3306/lenden";
    private static final String username = "root";
    private static final String password = "N@vne2t058";

    public static void main(String[] args) {

        Connection con = null;
        PreparedStatement debitPS = null;
        PreparedStatement creditPS = null;
        Scanner scanner = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(url, username, password);
            con.setAutoCommit(false);

            String debitQuery  = "UPDATE accounts SET balance = balance - ? WHERE account_number = ?";
            String creditQuery = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";

            debitPS  = con.prepareStatement(debitQuery);
            creditPS = con.prepareStatement(creditQuery);

            System.out.print("Enter FROM account number: ");
            int fromAcc = scanner.nextInt();

            System.out.print("Enter TO account number: ");
            int toAcc = scanner.nextInt();

            System.out.print("Enter amount: ");
            double amount = scanner.nextDouble();

            // Check balance first
            if (!isSufficient(con, fromAcc, amount)) {
                System.out.println("Transaction failed: Insufficient balance.");
                con.rollback();
                return;
            }

            // Debit
            debitPS.setDouble(1, amount);
            debitPS.setInt(2, fromAcc);

            // Credit
            creditPS.setDouble(1, amount);
            creditPS.setInt(2, toAcc);

            debitPS.executeUpdate();
            creditPS.executeUpdate();

            con.commit();
            System.out.println("Transaction successful!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            try {
                if (con != null) con.rollback();
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }

        } finally {
            try {
                if (debitPS != null) debitPS.close();
                if (creditPS != null) creditPS.close();
                if (con != null) con.close();
                scanner.close();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    static boolean isSufficient(Connection con, int account_number, double amount) {
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            String query = "SELECT balance FROM accounts WHERE account_number = ?";
            ps = con.prepareStatement(query);
            ps.setInt(1, account_number);
            rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("balance") >= amount;
            }
            return false;  // account not found

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;

        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
