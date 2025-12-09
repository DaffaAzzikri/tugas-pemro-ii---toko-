package controller;

import javafx.collections.FXCollections;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.Barang;
import service.BarangService;
import util.AlertHelper;
import java.net.URL;
import java.util.ResourceBundle;

public class ManajemenBarangController implements Initializable {
    @FXML 
    private TextField txtBarangNama, txtBarangMerk, txtBarangHarga, txtBarangStok;
    @FXML 
    private TableView<Barang> tableBarang;
    @FXML 
    private TableColumn<Barang, String> colBarangNama, colBarangMerk;
    @FXML 
    private TableColumn<Barang, Double> colBarangHarga;
    @FXML 
    private TableColumn<Barang, Integer> colBarangStok;

    private BarangService service = new BarangService();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        colBarangNama.setCellValueFactory(new PropertyValueFactory<>("nama"));
        colBarangMerk.setCellValueFactory(new PropertyValueFactory<>("merk"));
        colBarangHarga.setCellValueFactory(new PropertyValueFactory<>("harga"));
        colBarangStok.setCellValueFactory(new PropertyValueFactory<>("stok"));
        loadData();
        setupListener();
    }

    private void loadData() { 
    	tableBarang.setItems(FXCollections.observableArrayList(service.getAll())); 
    	}

    private void setupListener() {
        tableBarang.getSelectionModel().selectedItemProperty().addListener((o, old, n) -> {
            if(n!=null){ 
                txtBarangNama.setText(n.getNama()); txtBarangMerk.setText(n.getMerk());
                txtBarangHarga.setText(String.valueOf(n.getHarga())); 
                txtBarangStok.setText(String.valueOf(n.getStok())); 
            }
        });
    }

    @FXML 
    private void handleTambah() { 
    	try { 
    		service.addBarang(txtBarangNama.getText(), 
    				txtBarangMerk.getText(), 
    				Double.parseDouble(txtBarangHarga.getText()), 
    				Integer.parseInt(txtBarangStok.getText())); 
    		loadData(); 
    		clean(); 
    		} 
    	catch(Exception e){
    		AlertHelper.showError("Err", "Cek Input!");} }
    @FXML 
    private void handleEdit() { 
    	Barang s = tableBarang.getSelectionModel().getSelectedItem(); if(s!=null) 
    		try { 
    			service.updateBarang(s.getId(), 
    			txtBarangNama.getText(), 
    			txtBarangMerk.getText(), 
    			Double.parseDouble(txtBarangHarga.getText()), 
    			Integer.parseInt(txtBarangStok.getText())); 
    			loadData(); 
    			clean(); 
    			} 
    	catch(Exception e){
    		AlertHelper.showError("Err", "Cek Input!");} 
    	}
    @FXML 
    private void handleHapus() { 
    	Barang s = tableBarang.getSelectionModel().getSelectedItem(); 
    	if(s!=null){ 
    		service.deleteBarang(s.getId()); 
    		loadData(); 
    		clean(); 
    		}
    	}
    
    private void clean() { 
    	txtBarangNama.clear(); 
    	txtBarangMerk.clear(); 
    	txtBarangHarga.clear(); 
    	txtBarangStok.clear(); }

    @FXML private void handleBack() {
        try {
            Stage stage = (Stage) txtBarangNama.getScene().getWindow();
            Parent root = FXMLLoader.load(getClass().getResource("/view/Dashboard.fxml"));
            stage.setScene(new Scene(root));
            stage.setTitle("Dashboard");
        } 
        catch (Exception e) { 
        	e.printStackTrace(); 
        }
    }
}	