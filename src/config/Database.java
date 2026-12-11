
package config;

import services.Passwords;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

public class Database {

    private static final String URL = "jdbc:sqlite:photo_club.db";

    // Δημιουργία σύνδεσης με τη βάση
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    // Αρχικοποίηση βάσης δεδομένων
    public static void initializeDatabase() {

        String createTable = """
                CREATE TABLE IF NOT EXISTS members (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    full_name TEXT NOT NULL,
                    username TEXT NOT NULL UNIQUE,
                    email TEXT NOT NULL UNIQUE,
                    password_hash TEXT NOT NULL,
                    role TEXT NOT NULL CHECK(role IN ('member', 'admin'))
                )
                """;

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement()) {

            statement.execute(createTable);

            createAdmin(connection);

            System.out.println("Database initialized successfully!");

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    // Δημιουργία δοκιμαστικού διαχειριστή
    private static void createAdmin(Connection connection)
            throws SQLException {

        String checkAdmin =
                "SELECT id FROM members WHERE username = ?";

        try (PreparedStatement check =
                     connection.prepareStatement(checkAdmin)) {

            check.setString(1, "admin");

            try (ResultSet result = check.executeQuery()) {

                if (result.next()) {
                    return;
                }
            }
        }

        String insertAdmin = """
                INSERT INTO members
                (full_name, username, email, password_hash, role)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (PreparedStatement insert =
                     connection.prepareStatement(insertAdmin)) {

            insert.setString(1, "Photo Club Administrator");
            insert.setString(2, "admin");
            insert.setString(3, "admin@photoclub.gr");
            insert.setString(4,
                    Passwords.hashPassword("Admin123!"));
            insert.setString(5, "admin");

            insert.executeUpdate();
        }
    }
}
