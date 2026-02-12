package controlers;

import entities.demandes;
import entities.penalbonuses;
import entities.objectifs;
import services.ServiceDemandes;
import services.ServicePenalbonuses;
import services.ServiceObjectifs;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.layout.VBox;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class EmployeeDashboardController {
    private static final String EMPLOYEE_ID = "EMP001"; // Static employee ID for testing

    @FXML
    private TabPane mainTabPane;

    // Demande Form Tab
    @FXML
    private TextField sujetField;
    @FXML
    private TextArea bodyArea;
    @FXML
    private ComboBox<String> typeCombo;
    @FXML
    private TextField attachmentsField;
    @FXML
    private Button submitDemandeButton;
    @FXML
    private Label employeeIdLabel;

    // Penalbonuses Tab
    @FXML
    private TableView<penalbonuses> penalbonusesTable;
    @FXML
    private TableColumn<penalbonuses, Integer> pbIdColumn;
    @FXML
    private TableColumn<penalbonuses, String> pbTypeColumn;
    @FXML
    private TableColumn<penalbonuses, String> pbDescriptionColumn;
    @FXML
    private TableColumn<penalbonuses, String> pbDecisionColumn;

    // Objectifs Tab
    @FXML
    private TableView<objectifs> objectifsTable;
    @FXML
    private TableColumn<objectifs, Integer> objIdColumn;
    @FXML
    private TableColumn<objectifs, String> objDescriptionColumn;
    @FXML
    private TableColumn<objectifs, String> objPriorityColumn;
    @FXML
    private TableColumn<objectifs, String> objDeadlineColumn;

    private ServiceDemandes serviceDemandes;
    private ServicePenalbonuses servicePenalbonuses;
    private ServiceObjectifs serviceObjectifs;

    @FXML
    public void initialize() {
        serviceDemandes = new ServiceDemandes();
        servicePenalbonuses = new ServicePenalbonuses();
        serviceObjectifs = new ServiceObjectifs();

        // Display current employee ID
        employeeIdLabel.setText("Employee ID: " + EMPLOYEE_ID);

        // Setup demande form
        setupDemandeForm();

        // Setup tables
        setupPenalbonusesTable();
        setupObjectifsTable();

        // Load data
        loadPenalbonuses();
        loadObjectifs();

        // Setup submit button
        submitDemandeButton.setOnAction(event -> onSubmitDemande());
    }

    private void setupDemandeForm() {
        // Setup type combo box
        typeCombo.setItems(FXCollections.observableArrayList(
            "Leave Request",
            "Compensation",
            "Complaint",
            "Other"
        ));
        typeCombo.setValue("Leave Request");
    }

    private void setupPenalbonusesTable() {
        pbIdColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        pbTypeColumn.setCellValueFactory(new PropertyValueFactory<>("type"));
        pbDescriptionColumn.setCellValueFactory(new PropertyValueFactory<>("penalBonusDescription"));
        pbDecisionColumn.setCellValueFactory(new PropertyValueFactory<>("finalDecision"));
    }

    private void setupObjectifsTable() {
        objIdColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        objDescriptionColumn.setCellValueFactory(new PropertyValueFactory<>("objectifDescription"));
        objPriorityColumn.setCellValueFactory(new PropertyValueFactory<>("priority"));
        objDeadlineColumn.setCellValueFactory(new PropertyValueFactory<>("deadline"));
    }

    private void loadPenalbonuses() {
        try {
            List<penalbonuses> list = servicePenalbonuses.afficherByEmployeeId(EMPLOYEE_ID);
            ObservableList<penalbonuses> observableList = FXCollections.observableArrayList(list);
            penalbonusesTable.setItems(observableList);
        } catch (SQLException e) {
            showAlert("Error Loading Data", "Failed to load penalbonuses: " + e.getMessage());
        }
    }

    private void loadObjectifs() {
        try {
            List<objectifs> list = serviceObjectifs.afficher();
            ObservableList<objectifs> observableList = FXCollections.observableArrayList(list);
            objectifsTable.setItems(observableList);
        } catch (SQLException e) {
            showAlert("Error Loading Data", "Failed to load objectifs: " + e.getMessage());
        }
    }

    @FXML
    private void onSubmitDemande() {
        String sujet = sujetField.getText().trim();
        String body = bodyArea.getText().trim();
        String type = typeCombo.getValue();
        String attachments = attachmentsField.getText().trim();

        if (sujet.isEmpty() || body.isEmpty()) {
            showAlert("Validation Error", "Please fill in the subject and body fields.");
            return;
        }

        // Show confirmation dialog
        Alert confirmDialog = new Alert(Alert.AlertType.CONFIRMATION);
        confirmDialog.setTitle("Confirm Demande Submission");
        confirmDialog.setHeaderText("Submit Demande");
        confirmDialog.setContentText(
            "Subject: " + sujet + "\n" +
            "Type: " + type + "\n\n" +
            "Are you sure you want to submit this demande?"
        );

        Optional<ButtonType> result = confirmDialog.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                demandes newDemande = new demandes(
                    EMPLOYEE_ID,
                    sujet,
                    body,
                    type,
                    attachments.isEmpty() ? "None" : attachments
                );
                serviceDemandes.ajouter(newDemande);

                // Clear form
                sujetField.clear();
                bodyArea.clear();
                attachmentsField.clear();
                typeCombo.setValue("Leave Request");

                showAlert("Success", "Demande submitted successfully!");
            } catch (SQLException e) {
                showAlert("Error", "Failed to submit demande: " + e.getMessage());
            }
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
