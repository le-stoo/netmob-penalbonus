package controlers;

import entities.penalbonuses;
import services.ServicePenalbonuses;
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

public class PenalBonusCRUDController {
    
    @FXML
    private TableView<penalbonuses> penalbonusTable;
    
    @FXML
    private Label messageLabel;

    private ServicePenalbonuses service = new ServicePenalbonuses();

    @FXML
    public void initialize() {
        setupTable();
        refreshTable();
    }

    private void setupTable() {
        // Set up the Actions column with row factory
        TableColumn<penalbonuses, Void> actionsColumn = new TableColumn<>("Actions");
        actionsColumn.setCellFactory(param -> new ActionButtonCell());
        
        // Add the actions column to existing columns
        penalbonusTable.getColumns().add(actionsColumn);
    }

    @FXML
    private void onAddNew() {
        openFormWindow(null);
    }

    @FXML
    private void onBackClick() {
        Stage stage = (Stage) penalbonusTable.getScene().getWindow();
        stage.close();
    }

    public void refreshTable() {
        try {
            List<penalbonuses> list = service.afficher();
            ObservableList<penalbonuses> data = FXCollections.observableArrayList(list);
            penalbonusTable.setItems(data);
        } catch (SQLException e) {
            showMessage("Error loading data: " + e.getMessage(), "error");
        }
    }

    private void openFormWindow(penalbonuses p) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/netmob_penalbonus/penalbonus-form.fxml"));
            Parent root = loader.load();
            
            PenalBonusFormController formController = loader.getController();
            formController.setParentController(this);
            
            if (p != null) {
                formController.loadPenalBonus(p);
            } else {
                formController.setNewMode();
            }
            
            Stage formStage = new Stage();
            formStage.setTitle(p != null ? "Edit Penal/Bonus" : "Add New Penal/Bonus");
            formStage.setScene(new Scene(root, 600, 500));
            formStage.show();
            
        } catch (IOException e) {
            showMessage("Error opening form: " + e.getMessage(), "error");
        }
    }

    private void openEditForm(penalbonuses p) {
        openFormWindow(p);
    }

    private void deleteWithConfirmation(penalbonuses p) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirm Delete");
        alert.setHeaderText("Delete Penal/Bonus?");
        alert.setContentText("Are you sure you want to delete this penal/bonus (ID: " + p.getId() + ")?");
        
        if (alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            try {
                service.supprimer(p.getId());
                showMessage("Penal/Bonus deleted successfully!", "success");
                refreshTable();
            } catch (SQLException e) {
                showMessage("Error deleting penal/bonus: " + e.getMessage(), "error");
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
    private class ActionButtonCell extends TableCell<penalbonuses, Void> {
        private final Button editButton = new Button("Edit");
        private final Button deleteButton = new Button("Delete");
        private final HBox container = new HBox(10);

        public ActionButtonCell() {
            editButton.setStyle("-fx-padding: 5 15; -fx-font-size: 12; -fx-background-color: #f39c12; -fx-text-fill: white; -fx-border-radius: 3;");
            deleteButton.setStyle("-fx-padding: 5 15; -fx-font-size: 12; -fx-background-color: #e74c3c; -fx-text-fill: white; -fx-border-radius: 3;");
            
            editButton.setOnAction(e -> {
                penalbonuses p = getTableView().getItems().get(getIndex());
                openEditForm(p);
            });
            
            deleteButton.setOnAction(e -> {
                penalbonuses p = getTableView().getItems().get(getIndex());
                deleteWithConfirmation(p);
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
