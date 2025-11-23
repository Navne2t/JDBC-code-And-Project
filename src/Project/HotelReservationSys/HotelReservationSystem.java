import java.sql.*;
import java.util.Scanner;

public class HotelReservationSystem {

    private static final String url = "jdbc:mysql://localhost:3306/hotel_db";
    private static final String username = "root";
    private static final String password = "N@vne2t058";

    public static void main(String[] args) throws ClassNotFoundException, SQLException {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();

            while (true) {
                System.out.println();
                System.out.println("HOTEL RESERVATION SYSTEM");
                Scanner scanner = new Scanner(System.in);

                System.out.println("1. Reserve a Room");
                System.out.println("2. View Reservations");
                System.out.println("3. Get Room Number");
                System.out.println("4. Update Reservation");
                System.out.println("5. Delete Reservation");
                System.out.println("0. Exit");

                System.out.println("Choose an Option:");
                int choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        reserveRoom(connection, scanner, statement);
                        break;
                    case 2:
                        viewReservations(connection, statement);
                        break;
                    case 3:
                        getRoomNumber(connection, scanner, statement);
                        break;
                    case 4:
                        updateReservation(connection, scanner);
                        break;
                    case 5:
                        deleteReservation(connection, scanner);
                        break;
                    case 0:
                        exit();
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid Choice. Try Again.");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    // -------------------------------------------------------------------------
    private static void reserveRoom(Connection connection, Scanner scanner, Statement statement) {
        try {
            System.out.println("Enter Guest Name");
            String guestname = scanner.next();
            scanner.nextLine();

            System.out.println("Enter Room Number");
            int roomNumber = scanner.nextInt();

            System.out.println("Enter Contact Number");
            String contactNumber = scanner.next();

            String query = "INSERT INTO reservations (guest_name, room_number, contact_number) " +
                    "VALUES ('" + guestname + "', " + roomNumber + ", '" + contactNumber + "')";

            int rowAffected = statement.executeUpdate(query);

            if (rowAffected > 0) {
                System.out.println("Reservation successful!");
            } else {
                System.out.println("Reservation Failed");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // -------------------------------------------------------------------------
    private static void viewReservations(Connection connection, Statement statement) throws SQLException {
        String query = "SELECT reservation_id, guest_name, room_number, contact_number, reservation_date FROM reservations";

        try {
            ResultSet resultSet = statement.executeQuery(query);

            System.out.println("Current Reservations:");
            System.out.println("+---------------------+--------------------------+-------------------+---------------------+----------------------------+");
            System.out.println("| Reservation ID      | Guest Name               | Room Number       | Contact Number      | Reservation Date           |");
            System.out.println("+---------------------+--------------------------+-------------------+---------------------+----------------------------+");

            while (resultSet.next()) {
                int reservationID = resultSet.getInt("reservation_id");
                String guestName = resultSet.getString("guest_name");
                int roomNumber = resultSet.getInt("room_number");
                String contactNumber = resultSet.getString("contact_number");
                String reservationDate = resultSet.getTimestamp("reservation_date").toString();

                System.out.printf("| %-19d | %-24s | %-17d | %-19s | %-26s |\n",
                        reservationID, guestName, roomNumber, contactNumber, reservationDate);
            }

            System.out.println("+---------------------+--------------------------+-------------------+---------------------+----------------------------+");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // -------------------------------------------------------------------------
    private static void getRoomNumber(Connection connection, Scanner scanner, Statement statement) {
        System.out.println("Enter Reservation ID:");
        int reservationId = scanner.nextInt();

        System.out.println("Enter Guest Name:");
        String guestName = scanner.next();

        String query = "SELECT room_number FROM reservations " +
                "WHERE reservation_id = " + reservationId + " AND guest_name = '" + guestName + "'";

        try {
            ResultSet resultSet = statement.executeQuery(query);

            if (resultSet.next()) {
                int roomNumber = resultSet.getInt("room_number");
                System.out.println("Room number for Reservation ID " + reservationId +
                        " and Guest " + guestName + " is: " + roomNumber);
            } else {
                System.out.println("Reservation not found for the given ID and guest name.");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // -------------------------------------------------------------------------
    // UPDATE RESERVATION — based exactly on your screenshots
    private static void updateReservation(Connection connection, Scanner scanner) {
        try {
            System.out.print("Enter reservation ID to update: ");
            int reservationId = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (!reservationExists(connection, reservationId)) {
                System.out.println("Reservation not found for the given ID.");
                return;
            }

            System.out.print("Enter new guest name: ");
            String newGuestName = scanner.nextLine();

            System.out.print("Enter new room number: ");
            int newRoomNumber = scanner.nextInt();

            System.out.print("Enter new contact number: ");
            String newContactNumber = scanner.next();

            String sql = "UPDATE reservations SET guest_name = '" + newGuestName + "', " +
                    "room_number = " + newRoomNumber + ", " +
                    "contact_number = '" + newContactNumber + "' " +
                    "WHERE reservation_id = " + reservationId;

            try (Statement statement = connection.createStatement()) {
                int affectedRows = statement.executeUpdate(sql);

                if (affectedRows > 0) {
                    System.out.println("Reservation updated successfully!");
                } else {
                    System.out.println("Reservation update failed.");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // -------------------------------------------------------------------------
    // DELETE RESERVATION — based exactly on your screenshot
    private static void deleteReservation(Connection connection, Scanner scanner) {
        try {
            System.out.print("Enter reservation ID to delete: ");
            int reservationId = scanner.nextInt();

            if (!reservationExists(connection, reservationId)) {
                System.out.println("Reservation not found for the given ID.");
                return;
            }

            String sql = "DELETE FROM reservations WHERE reservation_id = " + reservationId;

            try (Statement statement = connection.createStatement()) {
                int affectedRows = statement.executeUpdate(sql);

                if (affectedRows > 0) {
                    System.out.println("Reservation deleted successfully!");
                } else {
                    System.out.println("Reservation deletion failed.");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // -------------------------------------------------------------------------
    // CHECK IF RESERVATION EXISTS — your screenshot
    private static boolean reservationExists(Connection connection, int reservationId) {
        try {
            String sql = "SELECT reservation_id FROM reservations WHERE reservation_id = " + reservationId;

            try (Statement statement = connection.createStatement();
                 ResultSet resultSet = statement.executeQuery(sql)) {

                return resultSet.next(); // true if exists
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // -------------------------------------------------------------------------
    // EXIT METHOD — exactly as in your screenshot
    public static void exit() throws InterruptedException {
        System.out.print("Exiting System");

        int i = 5;
        while (i != 0) {
            System.out.print(".");
            Thread.sleep(450);
            i--;
        }

        System.out.println();
        System.out.println("ThankYou For Using Hotel Reservation System!!!");
    }
}
