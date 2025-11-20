
package approbots;

import controllers.PrincipalController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AppRobots extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/principal.fxml"));
        
        Parent root = loader.load();
        PrincipalController controller = loader.getController();
        
        stage.setScene(new Scene(root));
        stage.setTitle("Sistema de Gestión de Robots");
        
        stage.setOnCloseRequest(e -> controller.guardarDatos());
        stage.show();
    }
    
    public static void main(String[] args) {
        Application.launch(args);
    }
}