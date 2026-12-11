
package pages;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class HomePage extends VBox {

    public HomePage() {

        setAlignment(Pos.CENTER);
        setSpacing(25);
        setPadding(new Insets(30));

        try (InputStream stream =
                     getClass().getResourceAsStream("/data/home.json")) {

            if (stream == null) {
                throw new Exception("home.json not found!");
            }

            JsonObject data = JsonParser.parseReader(
                    new InputStreamReader(stream, StandardCharsets.UTF_8)
            ).getAsJsonObject();

            String titleText = data.get("title").getAsString();
            String paragraphText = data.get("paragraph").getAsString();
            String imagePath = data.get("image").getAsString();

            Label title = new Label(titleText);
            title.setStyle(
                    "-fx-font-size: 27px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-text-fill: #20242c;"
            );

            Label paragraph = new Label(paragraphText);
            paragraph.setWrapText(true);
            paragraph.setMaxWidth(650);
            paragraph.setStyle("-fx-font-size: 16px;");

            InputStream imageStream =
                    getClass().getResourceAsStream(imagePath);

            if (imageStream == null) {
                throw new Exception("Home image not found!");
            }

            Image image = new Image(imageStream);

            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(650);
            imageView.setFitHeight(350);
            imageView.setPreserveRatio(true);

            getChildren().addAll(title, imageView, paragraph);

        } catch (Exception e) {

            Label error = new Label(
                    "Δεν ήταν δυνατή η φόρτωση της αρχικής σελίδας."
            );

            getChildren().add(error);
            e.printStackTrace();
        }
    }
}
