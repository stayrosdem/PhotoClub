
package pages;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import services.AuthService;

public class RegisterPage extends VBox {

    public RegisterPage() {

        setAlignment(Pos.CENTER);
        setSpacing(15);
        setPadding(new Insets(35));

        Label title = new Label("Εγγραφή Νέου Μέλους");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold;");

        TextField fullNameField = new TextField();
        fullNameField.setPromptText("Ονοματεπώνυμο");
        fullNameField.setMaxWidth(300);

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.setMaxWidth(300);

        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        emailField.setMaxWidth(300);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Κωδικός πρόσβασης (τουλάχιστον 8 χαρακτήρες)");
        passwordField.setMaxWidth(300);

        Label message = new Label();
        message.setWrapText(true);

        Button registerButton = new Button("Εγγραφή");

        registerButton.setOnAction(event -> {

            String fullName = fullNameField.getText().trim();
            String username = usernameField.getText().trim();
            String email = emailField.getText().trim();
            String password = passwordField.getText();

            String result = AuthService.register(
                    fullName,
                    username,
                    email,
                    password
            );

            message.setText(result);

            if (result.startsWith("Η εγγραφή ολοκληρώθηκε")) {
                fullNameField.clear();
                usernameField.clear();
                emailField.clear();
                passwordField.clear();
            }
        });

        getChildren().addAll(
                title,
                fullNameField,
                usernameField,
                emailField,
                passwordField,
                registerButton,
                message
        );
    }
}
