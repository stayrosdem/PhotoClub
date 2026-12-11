
package components;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import session.Session;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;

public class Header extends HBox {

    private final Consumer<String> pageHandler;

    public Header(Consumer<String> pageHandler) {

        this.pageHandler = pageHandler;

        setAlignment(Pos.CENTER);
        setSpacing(15);
        setPadding(new Insets(15));
        setStyle("-fx-background-color: #20242c;");

        refreshMenu();
    }

    public void refreshMenu() {

        getChildren().clear();

        Label logo = new Label("KADRO | Φωτογραφική Λέσχη");
        logo.setStyle("-fx-text-fill: white; -fx-font-size: 19px; -fx-font-weight: bold;");

        getChildren().add(logo);

        try (InputStream stream =
                     getClass().getResourceAsStream("/data/menu.json")) {

            if (stream == null) {
                System.out.println("menu.json not found!");
                return;
            }

            JsonArray menu = JsonParser.parseReader(
                    new InputStreamReader(stream, StandardCharsets.UTF_8)
            ).getAsJsonArray();

            for (var element : menu) {

                JsonObject item = element.getAsJsonObject();

                String label = item.get("label").getAsString();
                String page = item.get("page").getAsString();

                if (page.equals("login") || page.equals("register")) {
                    if (Session.isLoggedIn()) {
                        continue;
                    }
                }

                if (page.equals("profile") || page.equals("logout")) {
                    if (!Session.isLoggedIn()) {
                        continue;
                    }
                }

                Button button = new Button(label);

                button.setStyle(
                        "-fx-background-color: #d6a85f;" +
                                "-fx-text-fill: #20242c;" +
                                "-fx-font-weight: bold;" +
                                "-fx-cursor: hand;"
                );

                button.setOnAction(event -> {

                    if (page.equals("logout")) {
                        Session.logout();
                        refreshMenu();
                        pageHandler.accept("login");
                    } else {
                        pageHandler.accept(page);
                    }
                });

                getChildren().add(button);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
