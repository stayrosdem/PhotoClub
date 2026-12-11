
package pages;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import models.User;
import services.AuthService;
import session.Session;

import java.io.InputStream;

public class ProfilePage extends VBox {

    public ProfilePage() {

        setAlignment(Pos.CENTER);
        setSpacing(15);
        setPadding(new Insets(30));

        if (!Session.isLoggedIn()) {

            Label message = new Label(
                    "Πρέπει να συνδεθείτε για να δείτε το προφίλ σας."
            );

            getChildren().add(message);
            return;
        }

        User user = Session.getCurrentUser();

        Label title = new Label("Το Προφίλ μου");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold;");

        InputStream imageStream =
                getClass().getResourceAsStream("/assets/member.jpg");

        if (imageStream != null) {

            ImageView imageView = new ImageView(
                    new Image(imageStream)
            );

            imageView.setFitWidth(130);
            imageView.setFitHeight(130);
            imageView.setPreserveRatio(true);

            getChildren().add(imageView);
        }

        Label fullName = new Label("Ονοματεπώνυμο: " + user.getFullName());
        Label username = new Label("Username: " + user.getUsername());
        Label email = new Label("Email: " + user.getEmail());
        Label role = new Label("Ρόλος: " + user.getRole());

        getChildren().addAll(
                title,
                fullName,
                username,
                email,
                role
        );

        if (Session.isAdmin()) {

            Label membersTitle = new Label("Εγγεγραμμένα Μέλη");
            membersTitle.setStyle(
                    "-fx-font-size: 21px; -fx-font-weight: bold;"
            );

            ListView<User> membersList = new ListView<>();

            membersList.getItems().addAll(
                    AuthService.getAllMembers()
            );

            membersList.setPrefHeight(220);
            membersList.setMaxWidth(600);

            getChildren().addAll(
                    membersTitle,
                    membersList
            );
        }
    }
}
