package Basic;

import java.sql.*;

public class InsertData {

    private static final String url = "jdbc:mysql://localhost:3306/mydb?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String username = "root";
    private static final String password = "N@vne2t058";

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("Driver not found: " + e.getMessage());
            return;
        }

        String query = "INSERT INTO students (name, age, marks) VALUES (?, ?, ?)";

        // TRY-WITH-RESOURCES → Everything closes automatically
        try (
                Connection con = DriverManager.getConnection(url, username, password);
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setString(1, "Rahul");
            ps.setInt(2, 23);
            ps.setDouble(3, 74.5);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("DATA INSERTED SUCCESSFULLY, " + rows + " row(s) affected!");
            } else {
                System.out.println("DATA NOT INSERTED");
            }

        } catch (SQLException e) {
            System.out.println("SQL Error: " + e.getMessage());
        }
    }
}
