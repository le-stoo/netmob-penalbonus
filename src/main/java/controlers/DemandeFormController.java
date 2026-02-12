package controlers;

import entities.demandes;
import services.ServiceDemandes;
import javafx.animation.FadeTransition;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.stage.Stage;
import javafx.stage.FileChooser;
import javafx.util.Duration;

import java.io.File;
import java.sql.SQLException;

public class DemandeFormController {

    @FXML
    private Label titleLabel;
    
    @FXML
    private TextField idField;
    
    @FXML
    private TextField sujetField;
    
    @FXML
    private TextField typeField;
    
    @FXML
    private TextField attachmentsField;
    
    @FXML
    private TextArea bodyArea;

    private ServiceDemandes service = new ServiceDemandes();
    private demandes currentDemande;
    private boolean isEditMode = false;
    private DemandeCRUDController parentController;

    @FXML
    public void initialize() {
        setupDragAndDrop();
    }

    public void setParentController(DemandeCRUDController controller) {
        this.parentController = controller;
    }

    public void loadDemande(demandes d) {
        this.isEditMode = true;
        this.currentDemande = d;
        titleLabel.setText("Modifier une Demande");
        
        idField.setText(String.valueOf(d.getId()));
        idField.setDisable(true);
        sujetField.setText(d.getSujet());
        typeField.setText(d.getType());
        attachmentsField.setText(d.getAttachments());
        bodyArea.setText(d.getBody());
    }

    public void setNewMode() {
        this.isEditMode = false;
        titleLabel.setText("Ajouter une Nouvelle Demande");
        idField.setDisable(false);
    }

    @FXML
    private void onSave() {
        try {
            validateFields();
            
            int id = Integer.parseInt(idField.getText());
            String sujet = sujetField.getText();
            String body = bodyArea.getText();
            String type = typeField.getText();
            String attachments = attachmentsField.getText();

            demandes d = new demandes(id, "", sujet, body, type, attachments);
            
            if (isEditMode) {
                service.modifier(d);
                showMessage("Demande updated successfully!", 300);
            } else {
                service.ajouter(d);
                showMessage("Demande added successfully!", 300);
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
            showError("Error saving demande: " + e.getMessage());
        }
    }

    @FXML
    private void onCancel() {
        closeWindow();
    }

    @FXML
    private void onBrowseFile() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select File Attachment");
        fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("All Files", "*.*"),
            new FileChooser.ExtensionFilter("PDF Files", "*.pdf"),
            new FileChooser.ExtensionFilter("Word Documents", "*.docx", "*.doc"),
            new FileChooser.ExtensionFilter("Images", "*.jpg", "*.png", "*.gif"),
            new FileChooser.ExtensionFilter("Text Files", "*.txt")
        );
        
        Stage stage = (Stage) attachmentsField.getScene().getWindow();
        File selectedFile = fileChooser.showOpenDialog(stage);
        
        if (selectedFile != null) {
            attachmentsField.setText(selectedFile.getAbsolutePath());
        }
    }

    private void setupDragAndDrop() {
        attachmentsField.setOnDragOver(this::handleDragOver);
        attachmentsField.setOnDragDropped(this::handleDragDropped);
    }

    private void handleDragOver(DragEvent event) {
        if (event.getDragboard().hasFiles()) {
            event.acceptTransferModes(TransferMode.COPY);
            attachmentsField.setStyle("-fx-border-color: #3498db; -fx-border-width: 2; -fx-background-color: #ebf5fb;");
        }
        event.consume();
    }

    private void handleDragDropped(DragEvent event) {
        Dragboard dragboard = event.getDragboard();
        boolean success = false;
        
        if (dragboard.hasFiles()) {
            java.util.List<File> files = dragboard.getFiles();
            if (!files.isEmpty()) {
                File file = files.get(0);
                attachmentsField.setText(file.getAbsolutePath());
                success = true;
            }
        }
        
        attachmentsField.setStyle("");
        event.setDropCompleted(success);
        event.consume();
    }

    private void validateFields() throws IllegalArgumentException {
        if (idField.getText().isEmpty()) {
            throw new IllegalArgumentException("ID is required");
        }
        if (sujetField.getText().isEmpty()) {
            throw new IllegalArgumentException("Subject is required");
        }
        if (typeField.getText().isEmpty()) {
            throw new IllegalArgumentException("Type is required");
        }
        if (bodyArea.getText().isEmpty()) {
            throw new IllegalArgumentException("Body is required");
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
