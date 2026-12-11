
package pages;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class AboutPage extends VBox {

    public AboutPage() {

        setAlignment(Pos.CENTER);
        setSpacing(25);
        setPadding(new Insets(40));

        Label title = new Label("Σχετικά με τη Λέσχη <<Κάδρο>>");

        title.setStyle(
                "-fx-font-size: 28px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #20242c;"
        );

        Label description = new Label(
                "Η Φωτογραφική Λέσχη Κάδρο είναι ένας χώρος " +
                        "συνάντησης ανθρώπων που αγαπούν τη φωτογραφία.\n\n" +
                        "Διοργανώνουμε φωτογραφικές εξορμήσεις, " +
                        "εκπαιδευτικές συναντήσεις και εκθέσεις.\n\n" +
                        "Στόχος μας είναι να μοιραζόμαστε ιδέες, " +
                        "να αναπτύσσουμε τις φωτογραφικές μας δεξιότητες " +
                        "και να δημιουργούμε όμορφες εικόνες."
        );

        description.setWrapText(true);
        description.setMaxWidth(650);
        description.setStyle("-fx-font-size: 17px;");

        getChildren().addAll(title, description);
    }
}
