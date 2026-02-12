package controlers;

import entities.penalbonuses;
import services.ServicePenalbonuses;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.sql.SQLException;

public class PenalBonusFormController {

    @FXML
    private Label titleLabel;
    
    @FXML
    private TextField idField;
    
    @FXML
    private TextField employeeIdField;
    
    @FXML
    private TextField typeField;
    
    @FXML
    private TextField descriptionField;
    
    @FXML
    private TextField finalDecisionField;

    private ServicePenalbonuses service = new ServicePenalbonuses();
    private penalbonuses currentPenalBonus;
    private boolean isEditMode = false;
    private PenalBonusCRUDController parentController;

    @FXML
    public void initialize() {
        // Initialize any components if needed
    }

    public void setParentController(PenalBonusCRUDController controller) {
        this.parentController = controller;
    }

    public void loadPenalBonus(penalbonuses p) {
        this.isEditMode = true;
        this.currentPenalBonus = p;
        titleLabel.setText("Modifier un Penal/Bonus");
        
        idField.setText(String.valueOf(p.getId()));
        idField.setDisable(true);
        employeeIdField.setText(String.valueOf(p.getEmployee_id()));
        typeField.setText(p.getType());
        descriptionField.setText(p.getPenalBonusDescription());
        if (p.getFinalDecision() != null) {
            finalDecisionField.setText(p.getFinalDecision());
        }
    }

    public void setNewMode() {
        this.isEditMode = false;
        titleLabel.setText("Ajouter un Nouveau Penal/Bonus");
        idField.setDisable(false);
    }

    @FXML
    private void onSave() {
        try {
            validateFields();
            
            int id = Integer.parseInt(idField.getText());
            String employeeId = employeeIdField.getText();
            String type = typeField.getText();
            String description = descriptionField.getText();
            String finalDecision = finalDecisionField.getText().isEmpty() ? null : finalDecisionField.getText();

            penalbonuses p = new penalbonuses(id, employeeId, type, description, finalDecision);
            
            if (isEditMode) {
                service.modifier(p);
                showMessage("Penal/Bonus updated successfully!", 300);
            } else {
                service.ajouter(p);
                showMessage("Penal/Bonus added successfully!", 300);
            }
            
            // Close after a short delay to show the message
            new Thread(() -> {
                try {
                    Thread.sleep(500);
                    javafx.application.Platform.runLater(this::closeWindow);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }).start();
            
            if (parentController != null) {
                parentController.refreshTable();
            }
            
        } catch (NumberFormatException e) {
            showError("ID must be a number!");
        } catch (SQLException e) {
            showError("Error saving penal/bonus: " + e.getMessage());
        }
    }

    @FXML
    private void onCancel() {
        closeWindow();
    }

    private void validateFields() throws IllegalArgumentException {
        if (idField.getText().isEmpty()) {
            throw new IllegalArgumentException("ID is required");
        }
        if (employeeIdField.getText().isEmpty()) {
            throw new IllegalArgumentException("Employee ID is required");
        }
        if (typeField.getText().isEmpty()) {
            throw new IllegalArgumentException("Type is required");
        }
        if (descriptionField.getText().isEmpty()) {
            throw new IllegalArgumentException("Description is required");
        }
    }

    private void showMessage(String message, long delay) {
        // Message shown through parent controller's refresh
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void closeWindow() {
        Stage stage = (Stage) idField.getScene().getWindow();
        stage.close();
    }
}
