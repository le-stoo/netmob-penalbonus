package controlers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import javafx.animation.*;
import javafx.util.Duration;

public class DashboardController {

    @FXML
    private Button demandeButton;
    
    @FXML
    private Button objectifButton;
    
    @FXML
    private Button penalbonusButton;

    @FXML
    public void initialize() {
        setupButtonAnimations();
    }

    private void setupButtonAnimations() {
        addButtonHoverAnimation(demandeButton);
        addButtonHoverAnimation(objectifButton);
        addButtonHoverAnimation(penalbonusButton);
    }

    private void addButtonHoverAnimation(Button button) {
        button.setOnMouseEntered(event -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(250), button);
            scale.setToX(1.08);
            scale.setToY(1.08);
            scale.setInterpolator(javafx.animation.Interpolator.EASE_OUT);
            scale.play();
        });

        button.setOnMouseExited(event -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(250), button);
            scale.setToX(1.0);
            scale.setToY(1.0);
            scale.setInterpolator(javafx.animation.Interpolator.EASE_OUT);
            scale.play();
        });
    }

    @FXML
    private void onDemandeClick() {
        openCRUDWindow("Gestion des Demandes", "demande-crud.fxml");
    }

    @FXML
    private void onObjectifClick() {
        openCRUDWindow("Gestion des Objectifs", "objectif-crud.fxml");
    }

    @FXML
    private void onPenalBonusClick() {
        openCRUDWindow("Gestion des Penal & Bonus", "penalbonus-crud.fxml");
    }

    private void openCRUDWindow(String title, String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/netmob_penalbonus/" + fxmlFile));
            BorderPane root = loader.load();
            
            Stage stage = new Stage();
            Scene scene = new Scene(root, 1300, 750);
            stage.setTitle(title);
            stage.setScene(scene);

            // Slide-in animation
            root.setOpacity(0);
            root.setScaleX(0.95);
            root.setScaleY(0.95);

            stage.setOnShown(event -> {
                FadeTransition fade = new FadeTransition(Duration.millis(300), root);
                fade.setFromValue(0);
                fade.setToValue(1);

                ScaleTransition scale = new ScaleTransition(Duration.millis(300), root);
                scale.setFromX(0.95);
                scale.setFromY(0.95);
                scale.setToX(1.0);
                scale.setToY(1.0);

                ParallelTransition parallel = new ParallelTransition(fade, scale);
                parallel.setInterpolator(javafx.animation.Interpolator.EASE_OUT);
                parallel.play();
            });

            stage.show();
        } catch (Exception e) {
            System.err.println("Erreur lors du chargement de " + fxmlFile);
            e.printStackTrace();
        }
    }
}
