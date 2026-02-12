package controlers;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/netmob_penalbonus/role-selection.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1000, 600);
        scene.getStylesheets().add(HelloApplication.class.getResource("/com/example/netmob_penalbonus/styles.css").toExternalForm());
        stage.setTitle("Gestion Netmob - Penal & Bonus");
        stage.setScene(scene);
        stage.show();
    }
}
