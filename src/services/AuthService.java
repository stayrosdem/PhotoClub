
package services;

import config.Database;
import models.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AuthService {

    // Εγγραφή νέου μέλους
    public static String register(String fullName, String username,
                                  String email, String password) {

        if (fullName.isBlank() || username.isBlank()
                || email.isBlank() || password.isBlank()) {
            return "Όλα τα πεδία είναι υποχρεωτικά!";
        }

        if (password.length() < 8) {
            return "Ο κωδικός πρέπει να έχει τουλάχιστον 8 χαρακτήρες!";
        }

        String checkSql =
                "SELECT username, email FROM members WHERE username = ? OR email = ?";

        try (Connection connection = Database.getConnection();
             PreparedStatement check =
                     connection.prepareStatement(checkSql)) {

            check.setString(1, username);
            check.setString(2, email);

            try (ResultSet rs = check.executeQuery()) {

                while (rs.next()) {
                    if (rs.getString("username").equalsIgnoreCase(username)) {
                        return "Το username χρησιμοποιείται ήδη!";
                    }

                    if (rs.getString("email").equalsIgnoreCase(email)) {
                        return "Το email χρησιμοποιείται ήδη!";
                    }
                }
            }

            String insertSql = """
                    INSERT INTO members
                    (full_name, username, email, password_hash, role)
                    VALUES (?, ?, ?, ?, 'member')
                    """;

            try (PreparedStatement insert =
                         connection.prepareStatement(insertSql)) {

                insert.setString(1, fullName);
                insert.setString(2, username);
                insert.setString(3, email);
                insert.setString(4, Passwords.hashPassword(password));

                insert.executeUpdate();

                return "Η εγγραφή ολοκληρώθηκε επιτυχώς! Μπορείτε να συνδεθείτε.";
            }

        } catch (SQLException e) {
            return "Σφάλμα εγγραφής: " + e.getMessage();
        }
    }

    // Σύνδεση χρήστη
    public static User login(String username, String password) {

        String sql = """
                SELECT * FROM members
                WHERE username = ?
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, username);

            try (ResultSet rs = statement.executeQuery()) {

                if (rs.next()) {

                    String storedHash = rs.getString("password_hash");

                    if (Passwords.verifyPassword(password, storedHash)) {

                        return new User(
                                rs.getInt("id"),
                                rs.getString("full_name"),
                                rs.getString("username"),
                                rs.getString("email"),
                                rs.getString("role")
                        );
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Ανάκτηση όλων των απλών μελών
    public static List<User> getAllMembers() {

        List<User> members = new ArrayList<>();

        String sql = """
                SELECT id, full_name, username, email, role
                FROM members
                WHERE role = 'member'
                ORDER BY id DESC
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {

            while (rs.next()) {

                User user = new User(
                        rs.getInt("id"),
                        rs.getString("full_name"),
                        rs.getString("username"),
                        rs.getString("email"),
                        rs.getString("role")
                );

                members.add(user);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return members;
    }
}
