package controlers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import java.io.IOException;

public class RoleSelectionController {

    @FXML
    private Button adminButton;

    @FXML
    private Button employeeButton;

    @FXML
    public void initialize() {
        adminButton.setOnAction(event -> loadAdminDashboard());
        employeeButton.setOnAction(event -> loadEmployeeDashboard());
    }

    private void loadAdminDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/netmob_penalbonus/dashboard.fxml"));
            BorderPane root = loader.load();
            Stage stage = (Stage) adminButton.getScene().getWindow();
            stage.setTitle("Admin Dashboard - Gestion Netmob");
            stage.setScene(new Scene(root, 1000, 600));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadEmployeeDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/netmob_penalbonus/employee-dashboard.fxml"));
            BorderPane root = loader.load();
            Stage stage = (Stage) employeeButton.getScene().getWindow();
            stage.setTitle("Employee Dashboard - Gestion Netmob");
            stage.setScene(new Scene(root, 1200, 700));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
