package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import service.AkunService;
import util.AlertHelper;
import java.io.IOException;

public class LoginController {
    @FXML 
    private TextField txtUsername;
    @FXML 
    private PasswordField txtPassword;
    
    private AkunService service = new AkunService();

    @FXML
    private void handleLogin() {
        // Validasi Login
        if (service.login(txtUsername.getText(), txtPassword.getText())) {
            try {
                Stage stage = (Stage) txtUsername.getScene().getWindow();
                Parent root = FXMLLoader.load(getClass().getResource("/view/Dashboard.fxml"));
                
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.setTitle("Dashboard Utama");
                stage.centerOnScreen();
                
            } catch (IOException e) {
                e.printStackTrace();
                AlertHelper.showError("Error Loading", "Gagal memuat Dashboard.fxml! Cek nama file.");
            }
        } else {
            AlertHelper.showError("Login Gagal", "Username atau Password Salah!");
        }
    }
}