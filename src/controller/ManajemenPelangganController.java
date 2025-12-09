package controller;

import javafx.collections.FXCollections;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.Pelanggan;
import service.PelangganService;
import java.net.URL;
import java.util.ResourceBundle;

public class ManajemenPelangganController implements Initializable {
    @FXML 
    private TextField txtPelangganNama, txtPelangganEmail, txtPelangganTelepon;
    @FXML 
    private TableView<Pelanggan> tablePelanggan;
    @FXML 
    private TableColumn<Pelanggan, String> colPelangganNama, colPelangganEmail, colPelangganTelp;

    private PelangganService service = new PelangganService();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        colPelangganNama.setCellValueFactory(new PropertyValueFactory<>("nama"));
        colPelangganEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colPelangganTelp.setCellValueFactory(new PropertyValueFactory<>("telepon"));
        loadData();
        setupListener();
    }

    private void loadData() { tablePelanggan.setItems(FXCollections.observableArrayList(service.getAllPelanggan())); }

    private void setupListener() {
        tablePelanggan.getSelectionModel().selectedItemProperty().addListener((o, old, n) -> {
            if(n!=null){ 
            	txtPelangganNama.setText(n.getNama()); 
            	txtPelangganEmail.setText(n.getEmail()); 
            	txtPelangganTelepon.setText(n.getTelepon()); }
        });
    }

    @FXML 
    private void handleTambah() { 
    	service.addPelanggan(txtPelangganNama.getText(), 
    			txtPelangganEmail.getText(), 
    			txtPelangganTelepon.getText()); 
    	loadData(); 
    	clean(); 
    	}
    
    @FXML 
    private void handleEdit() { 
    	Pelanggan s = tablePelanggan.getSelectionModel().getSelectedItem(); 
    	if(s!=null){ 
    		service.updatePelanggan(s.getId(), 
    				txtPelangganNama.getText(), 
    				txtPelangganEmail.getText(), 
    				txtPelangganTelepon.getText()); 
    		loadData(); 
    		clean(); }}
    @FXML 
    private void handleHapus() { 
    	Pelanggan s = tablePelanggan.getSelectionModel().getSelectedItem(); 
    	if(s!=null){ 
    		service.deletePelanggan(s.getId()); 
    	loadData(); 
    	clean(); }}
    
    private void clean() { 
    	txtPelangganNama.clear(); 
    	txtPelangganEmail.clear(); 
    	txtPelangganTelepon.clear(); }

    @FXML private void handleBack() {
        try {
            Stage stage = (Stage) txtPelangganNama.getScene().getWindow();
            Parent root = FXMLLoader.load(getClass().getResource("/view/Dashboard.fxml"));
            stage.setScene(new Scene(root));
            stage.setTitle("Dashboard");
        } catch (Exception e) { e.printStackTrace(); }
    }
}