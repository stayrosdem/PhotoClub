
package components;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

public class Footer extends HBox {

    public Footer() {

        Label text = new Label(
                "© 2026 Φωτογραφική Λέσχη Κάδρο"
        );

        text.setStyle(
                "-fx-text-fill: white;" +
                        "-fx-font-size: 13px;"
        );

        setAlignment(Pos.CENTER);
        setStyle("-fx-background-color: #20242c;");
        setPadding(new javafx.geometry.Insets(15));

        getChildren().add(text);
    }
}
