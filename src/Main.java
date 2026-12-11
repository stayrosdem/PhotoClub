
import components.Footer;
import components.Header;
import config.Database;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import pages.*;

public class Main extends Application {

    private BorderPane root;
    private Header header;

    @Override
    public void start(Stage stage) {

        Database.initializeDatabase();

        root = new BorderPane();

        header = new Header(this::navigate);

        Footer footer = new Footer();

        root.setTop(header);
        root.setBottom(footer);

        navigate("home");

        Scene scene = new Scene(root, 1000, 750);

        if (getClass().getResource("/style.css") != null) {
            scene.getStylesheets().add(
                    getClass().getResource("/style.css").toExternalForm()
            );
        }

        stage.setTitle("Φωτογραφική Λέσχη Κάδρο");
        stage.setScene(scene);
        stage.setMinWidth(800);
        stage.setMinHeight(600);
        stage.show();
    }

    private void navigate(String page) {

        switch (page) {

            case "home":
                root.setCenter(new HomePage());
                break;

            case "about":
                root.setCenter(new AboutPage());
                break;

            case "login":
                root.setCenter(
                        new LoginPage(this::navigate, header::refreshMenu)
                );
                break;

            case "register":
                root.setCenter(new RegisterPage());
                break;

            case "profile":
                root.setCenter(new ProfilePage());
                break;

            default:
                root.setCenter(new HomePage());
                break;
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
