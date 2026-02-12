package controlers;

import entities.objectifs;
import services.ServiceObjectifs;
import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.PauseTransition;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class ObjectifCRUDController {
    
    @FXML
    private TableView<objectifs> objectifsTable;
    
    @FXML
    private Label messageLabel;

    private ServiceObjectifs service = new ServiceObjectifs();

    @FXML
    public void initialize() {
        setupTable();
        refreshTable();
    }

    private void setupTable() {
        // Set up the Actions column with row factory
        TableColumn<objectifs, Void> actionsColumn = new TableColumn<>("Actions");
        actionsColumn.setCellFactory(param -> new ActionButtonCell());
        
        // Add the actions column to existing columns
        objectifsTable.getColumns().add(actionsColumn);
    }

    @FXML
    private void onAddNew() {
        openFormWindow(null);
    }

    @FXML
    private void onBackClick() {
        Stage stage = (Stage) objectifsTable.getScene().getWindow();
        stage.close();
    }

    public void refreshTable() {
        try {
            List<objectifs> list = service.afficher();
            ObservableList<objectifs> data = FXCollections.observableArrayList(list);
            objectifsTable.setItems(data);
        } catch (SQLException e) {
            showMessage("Error loading data: " + e.getMessage(), "error");
        }
    }

    private void openFormWindow(objectifs o) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/netmob_penalbonus/objectif-form.fxml"));
            Parent root = loader.load();
            
            ObjectifFormController formController = loader.getController();
            formController.setParentController(this);
            
            if (o != null) {
                formController.loadObjectif(o);
            } else {
                formController.setNewMode();
            }
            
            Stage formStage = new Stage();
            formStage.setTitle(o != null ? "Edit Objectif" : "Add New Objectif");
            formStage.setScene(new Scene(root, 600, 700));
            formStage.show();
            
        } catch (IOException e) {
            showMessage("Error opening form: " + e.getMessage(), "error");
        }
    }

    private void openEditForm(objectifs o) {
        openFormWindow(o);
    }

    private void deleteWithConfirmation(objectifs o) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirm Delete");
        alert.setHeaderText("Delete Objectif?");
        alert.setContentText("Are you sure you want to delete this objectif (ID: " + o.getId() + ")?");
        
        if (alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            try {
                service.supprimer(o.getId());
                showMessage("Objectif deleted successfully!", "success");
                refreshTable();
            } catch (SQLException e) {
                showMessage("Error deleting objectif: " + e.getMessage(), "error");
            }
        }
    }

    private void showMessage(String message, String type) {
        messageLabel.setText(message);
        messageLabel.setStyle("-fx-padding: 10; -fx-border-radius: 5; -fx-text-fill: " + 
            (type.equals("success") ? "#27ae60; -fx-background-color: #d5f4e6;" : "#c0392b; -fx-background-color: #fadbd8;"));
        
        messageLabel.setOpacity(0);
        messageLabel.setScaleY(0.8);
        
        ScaleTransition popIn = new ScaleTransition(Duration.millis(300), messageLabel);
        popIn.setFromY(0.8);
        popIn.setToY(1.0);
        popIn.setInterpolator(javafx.animation.Interpolator.EASE_OUT);
        
        FadeTransition fadeIn = new FadeTransition(Duration.millis(300), messageLabel);
        fadeIn.setToValue(1.0);
        
        ParallelTransition showMsg = new ParallelTransition(popIn, fadeIn);
        showMsg.play();
        
        PauseTransition pause = new PauseTransition(Duration.seconds(3));
        pause.setOnFinished(event -> {
            FadeTransition fadeOut = new FadeTransition(Duration.millis(300), messageLabel);
            fadeOut.setToValue(0.0);
            fadeOut.play();
        });
        showMsg.setOnFinished(event -> pause.play());
    }

    // Inner class for action buttons in table cells
    private class ActionButtonCell extends TableCell<objectifs, Void> {
        private final Button editButton = new Button("Edit");
        private final Button deleteButton = new Button("Delete");
        private final HBox container = new HBox(10);

        public ActionButtonCell() {
            editButton.setStyle("-fx-padding: 5 15; -fx-font-size: 12; -fx-background-color: #f39c12; -fx-text-fill: white; -fx-border-radius: 3;");
            deleteButton.setStyle("-fx-padding: 5 15; -fx-font-size: 12; -fx-background-color: #e74c3c; -fx-text-fill: white; -fx-border-radius: 3;");
            
            editButton.setOnAction(e -> {
                objectifs o = getTableView().getItems().get(getIndex());
                openEditForm(o);
            });
            
            deleteButton.setOnAction(e -> {
                objectifs o = getTableView().getItems().get(getIndex());
                deleteWithConfirmation(o);
            });
            
            container.setStyle("-fx-alignment: center;");
            container.getChildren().addAll(editButton, deleteButton);
        }

        @Override
        protected void updateItem(Void item, boolean empty) {
            super.updateItem(item, empty);
            setGraphic(empty ? null : container);
        }
    }
}
