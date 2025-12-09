package application;
import javafx.application.Application; 
import javafx.fxml.FXMLLoader; 
import javafx.scene.*; 
import javafx.stage.Stage;

public class Main extends Application {
    @Override 
    public void start(Stage p) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/view/Login.fxml")); 
            p.setScene(new Scene(root)); 
            p.setTitle("Toko Buku"); 
            p.show();
        } catch(Exception e) { e.printStackTrace(); }
    }
    public static void main(String[] args) { 
    	launch(args); 
    	}
}