package controller;

import javafx.collections.FXCollections;
import javafx.fxml.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.Akun;
import service.AkunService;
import util.AlertHelper;
import java.net.URL;
import java.util.ResourceBundle;

public class ManajemenAkunController implements Initializable {
    @FXML 
    private TextField txtAkunUser, txtAkunPass;
    @FXML 
    private TableView<Akun> tableAkun;
    @FXML 
    private TableColumn<Akun, String> colAkunUser, colAkunPass;
    
    private AkunService service = new AkunService();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        colAkunUser.setCellValueFactory(new PropertyValueFactory<>("username"));
        colAkunPass.setCellValueFactory(new PropertyValueFactory<>("password"));
        loadData();
        setupListener();
    }

    private void loadData() {
        tableAkun.setItems(FXCollections.observableArrayList(service.getAll()));
    }

    private void setupListener() {
        tableAkun.getSelectionModel().selectedItemProperty().addListener((o, old, n) -> {
            if(n!=null){ 
            	txtAkunUser.setText(n.getUsername()); 
            	txtAkunPass.setText(n.getPassword()); }
        });
    }

    @FXML 
    private void handleTambah() { 
    	service.addAkun(txtAkunUser.getText(), txtAkunPass.getText()); 
    	loadData(); 
    	clean(); 
    }
    
    @FXML 
    private void handleEdit() { 
    	Akun s = tableAkun.getSelectionModel().getSelectedItem(); 
    	if(s!=null){ 
    		service.updateAkun(s.getId(), txtAkunUser.getText(), txtAkunPass.getText()); 
    		loadData(); 
    		clean(); 
    		}
    	}
    
    @FXML 
    private void handleHapus() { 
    	Akun s = tableAkun.getSelectionModel().getSelectedItem(); 
    	if(s!=null){ 
    		service.deleteAkun(s.getId()); 
    	loadData(); 
    	clean(); 
    		}
    	}
    
    private void clean() { txtAkunUser.clear(); txtAkunPass.clear(); }

    @FXML 
    private void handleBack() {
        try {
            Stage stage = (Stage) txtAkunUser.getScene().getWindow();
            Parent root = FXMLLoader.load(getClass().getResource("/view/Dashboard.fxml"));
            stage.setScene(new Scene(root));
            stage.setTitle("Dashboard");
        } catch (Exception e) { e.printStackTrace(); }
    }
}