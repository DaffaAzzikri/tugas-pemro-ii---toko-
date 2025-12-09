package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.stage.Window;

public class DashboardController {

    @FXML
    private void handleMenuAkun() { navigate("/view/ManajemenAkun.fxml", "Kelola Data Akun"); }

    @FXML
    private void handleMenuBarang() { navigate("/view/ManajemenBarang.fxml", "Kelola Data Barang"); }

    @FXML
    private void handleMenuPelanggan() { navigate("/view/ManajemenPelanggan.fxml", "Kelola Data Pelanggan"); }

    @FXML
    private void handleMenuTransaksi() { navigate("/view/ManajemenTransaksi.fxml", "Kelola Data Transaksi"); }

    @FXML
    private void handleLogout() { navigate("/view/Login.fxml", "Login Toko"); }

    private void navigate(String fxml, String title) {
        try {
            Window window = Window.getWindows().stream().filter(Window::isShowing).findFirst().orElse(null);
            if (window instanceof Stage) {
                Stage stage = (Stage) window;
                Parent root = FXMLLoader.load(getClass().getResource(fxml));
                stage.setScene(new Scene(root));
                stage.setTitle(title);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}