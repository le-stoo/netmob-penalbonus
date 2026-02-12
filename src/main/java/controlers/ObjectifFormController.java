package controlers;

import entities.objectifs;
import services.ServiceObjectifs;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ObjectifFormController {

    @FXML
    private Label titleLabel;
    
    @FXML
    private TextField idField;
    
    @FXML
    private TextField listeTachesField;
    
    @FXML
    private TextField descriptionField;
    
    @FXML
    private TextField priorityField;
    
    @FXML
    private DatePicker dateDebutPicker;
    
    @FXML
    private DatePicker deadlinePicker;

    private ServiceObjectifs service = new ServiceObjectifs();
    private objectifs currentObjectif;
    private boolean isEditMode = false;
    private ObjectifCRUDController parentController;

    @FXML
    public void initialize() {
        setupDatePickers();
    }

    public void setParentController(ObjectifCRUDController controller) {
        this.parentController = controller;
    }

    public void loadObjectif(objectifs o) {
        this.isEditMode = true;
        this.currentObjectif = o;
        titleLabel.setText("Modifier un Objectif");
        
        idField.setText(String.valueOf(o.getId()));
        idField.setDisable(true);
        listeTachesField.setText(o.getListeTaches());
        descriptionField.setText(o.getObjectifDescription());
        priorityField.setText(o.getPriority());
        
        if (o.getDateDebut() != null) {
            dateDebutPicker.setValue(o.getDateDebut());
        }
        if (o.getDeadline() != null) {
            deadlinePicker.setValue(o.getDeadline());
        }
    }

    public void setNewMode() {
        this.isEditMode = false;
        titleLabel.setText("Ajouter un Nouvel Objectif");
        idField.setDisable(false);
    }

    private void setupDatePickers() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        
        StringConverter<LocalDate> converter = new StringConverter<LocalDate>() {
            @Override
            public String toString(LocalDate date) {
                if (date != null) return formatter.format(date);
                return "";
            }

            @Override
            public LocalDate fromString(String string) {
                if (string != null && !string.isEmpty()) {
                    return LocalDate.parse(string, formatter);
                }
                return null;
            }
        };
        
        dateDebutPicker.setConverter(converter);
        deadlinePicker.setConverter(converter);
    }

    @FXML
    private void onSave() {
        try {
            validateFields();
            
            int id = Integer.parseInt(idField.getText());
            String listeTaches = listeTachesField.getText();
            String description = descriptionField.getText();
            String priority = priorityField.getText();
            LocalDate dateDebut = dateDebutPicker.getValue();
            LocalDate deadline = deadlinePicker.getValue();

            objectifs o = new objectifs(id, listeTaches, description, priority, dateDebut, deadline);
            
            if (isEditMode) {
                service.modifier(o);
                showMessage("Objectif updated successfully!", 300);
            } else {
                service.ajouter(o);
                showMessage("Objectif added successfully!", 300);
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
            showError("Error saving objectif: " + e.getMessage());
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
        if (listeTachesField.getText().isEmpty()) {
            throw new IllegalArgumentException("Tasks list is required");
        }
        if (descriptionField.getText().isEmpty()) {
            throw new IllegalArgumentException("Description is required");
        }
        if (priorityField.getText().isEmpty()) {
            throw new IllegalArgumentException("Priority is required");
        }
        if (dateDebutPicker.getValue() == null) {
            throw new IllegalArgumentException("Start date is required");
        }
        if (deadlinePicker.getValue() == null) {
            throw new IllegalArgumentException("Deadline is required");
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
