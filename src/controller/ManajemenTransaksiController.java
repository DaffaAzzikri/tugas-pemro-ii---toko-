package controller;

import javafx.collections.FXCollections;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.*;
import service.*;
import util.AlertHelper;
import java.net.URL;
import java.util.ResourceBundle;

public class ManajemenTransaksiController implements Initializable {
    @FXML 
    private ComboBox<Pelanggan> cbJualPelanggan;
    @FXML 
    private ComboBox<Barang> cbJualBarang;
    @FXML 
    private TextField txtJualJumlah;
    @FXML 
    private DatePicker dateJualTanggal;
    @FXML 
    private TableView<Transaksi> tableTransaksi;
    @FXML 
    private TableColumn<Transaksi, String> colTransTanggal, colTransPelanggan, colTransBarang;
    @FXML 
    private TableColumn<Transaksi, Double> colTransTotal;

    private TransaksiService transService = new TransaksiService();
    private PelangganService plgService = new PelangganService();
    private BarangService brgService = new BarangService();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        colTransTanggal.setCellValueFactory(new PropertyValueFactory<>("tanggal"));
        colTransPelanggan.setCellValueFactory(new PropertyValueFactory<>("namaPelanggan"));
        colTransBarang.setCellValueFactory(new PropertyValueFactory<>("namaBarang"));
        colTransTotal.setCellValueFactory(new PropertyValueFactory<>("totalHarga"));
        
        loadData();
    }

    private void loadData() {
        tableTransaksi.setItems(FXCollections.observableArrayList(transService.getAll()));
        cbJualPelanggan.setItems(FXCollections.observableArrayList(plgService.getAllPelanggan()));
        cbJualBarang.setItems(FXCollections.observableArrayList(brgService.getAll()));
    }

    @FXML private void handleTambah() {
        try {
            transService.addTransaksi(
                cbJualPelanggan.getValue().getId(),
                cbJualBarang.getValue().getId(),
                Integer.parseInt(txtJualJumlah.getText()),
                cbJualBarang.getValue().getHarga(),
                dateJualTanggal.getValue().toString()
            );
            loadData();
            txtJualJumlah.clear();
        } catch(Exception e){ AlertHelper.showError("Err", "Data Transaksi Kurang Lengkap!"); }
    }

    @FXML private void handleBack() {
        try {
            Stage stage = (Stage) txtJualJumlah.getScene().getWindow();
            Parent root = FXMLLoader.load(getClass().getResource("/view/Dashboard.fxml"));
            stage.setScene(new Scene(root));
            stage.setTitle("Dashboard");
        } catch (Exception e) { e.printStackTrace(); }
    }
}