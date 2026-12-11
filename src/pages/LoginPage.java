
package pages;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import models.User;
import services.AuthService;
import session.Session;

import java.util.function.Consumer;

public class LoginPage extends VBox {

    public LoginPage(Consumer<String> pageHandler,
                     Runnable refreshMenu) {

        setAlignment(Pos.CENTER);
        setSpacing(15);
        setPadding(new Insets(40));

        Label title = new Label("Σύνδεση Μέλους");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold;");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.setMaxWidth(300);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Κωδικός πρόσβασης");
        passwordField.setMaxWidth(300);

        Label message = new Label();

        Button loginButton = new Button("Σύνδεση");
        loginButton.setOnAction(event -> {

            String username = usernameField.getText().trim();
            String password = passwordField.getText();

            if (username.isBlank() || password.isBlank()) {
                message.setText("Συμπληρώστε όλα τα πεδία!");
                return;
            }

            User user = AuthService.login(username, password);

            if (user != null) {
                Session.login(user);
                refreshMenu.run();
                pageHandler.accept("profile");
            } else {
                message.setText("Λανθασμένο username ή κωδικός!");
            }
        });

        getChildren().addAll(
                title,
                usernameField,
                passwordField,
                loginButton,
                message
        );
    }
}
