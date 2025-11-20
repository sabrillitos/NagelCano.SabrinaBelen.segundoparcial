package controllers;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import exceptions.NumeroSerieExistenteException;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ListView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import models.Domestico;
import models.Industrial;
import models.Laboratorio;
import models.Robot;
import utils.ServiciosJSON;

public class PrincipalController implements Initializable {
    @FXML
    private Button btnAgregar;

    @FXML
    private Button btnEliminar;

    @FXML
    private Button btnModificar;

    @FXML
    private ListView<Robot> listViewRobots;
    
    private Laboratorio laboratorio;
    
    private ServiciosJSON<Robot> servicios;
    
    private Gson gson;
    
    private final String ARCHIVO = "robots.json";

    @Override
    public void initialize(URL url, ResourceBundle rb) {
       this.laboratorio = new Laboratorio(new ArrayList<>());
        
        this.gson = new Gson();
        this.servicios = new ServiciosJSON<>(this.gson);

        this.cargarDatos();
        this.actualizarListView();
    }    
    
    @FXML
    private void agregar(ActionEvent a) throws NumeroSerieExistenteException{
        this.abrirFormulario(null);

    }
    
    private void abrirFormulario(Robot robotExistente){ //
        try{                                                 
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/formulario.fxml"));
            Parent root = loader.load();
           
            FormularioController controller = loader.getController(); 
            
            controller.setRobot(robotExistente); 
            
            Stage stage = new Stage();
            
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle(robotExistente == null ? "Agregar Robot" : "Modificar Robot");
            stage.setScene(new Scene(root));
            stage.showAndWait(); 
            
            Robot robotForm = controller.getRobot(); 
            
            if(robotForm!= null){ 
                if(robotExistente == null){
                        this.laboratorio.agregarRobot(robotForm);
                    }            
                this.actualizarListView();
            }
            
        } catch (NumeroSerieExistenteException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Robot duplicado"); 
            alert.setHeaderText("No se ha podido agregar el robot."); 
            alert.setContentText(e.getMessage()); 
            alert.showAndWait();           
            
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }
    
    @FXML
    private void modificar(ActionEvent a){
        Robot seleccionado = this.listViewRobots.getSelectionModel().getSelectedItem();

        if (seleccionado != null) {
            this.abrirFormulario(seleccionado);
        }else{
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Opcion nula"); 
            alert.setHeaderText("Seleccione un robot para modificar"); 
            alert.showAndWait();
        }
    }
    
    @FXML
    private void eliminar(ActionEvent a){
        Robot seleccionado = this.listViewRobots.getSelectionModel().getSelectedItem();
        
        if(seleccionado != null){
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmar eliminacion"); 
            alert.setHeaderText("Esta seguro que desea eliminar el robot " + seleccionado.getNumeroSerie());
            alert.setContentText(seleccionado.toString()); 
            

            Optional<ButtonType> resultado = alert.showAndWait(); 
            
            if(resultado.isPresent() && resultado.get() == ButtonType.OK){ 
                                                                           
                this.laboratorio.eliminarRobot(seleccionado);
                this.actualizarListView();
            }
            
        }else{
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Opcion nula"); 
            alert.setHeaderText("Seleccione un robot para eliminar"); 
            alert.showAndWait();
        }
    }
    
    private void actualizarListView(){
        this.listViewRobots.getItems().clear(); 
        this.listViewRobots.getItems().addAll(laboratorio.getRobots()); 
    }
    
    public void guardarDatos(){
        
        try {
            this.servicios.guardar(ARCHIVO, this.laboratorio.getRobots());
            System.out.println("Archivo JSON guardado correctamente");
        } catch (Exception e) {
            System.out.println("Error al guardar datos: " + e.getMessage());
        }
    }
    
    public void cargarDatos() {
        List<Robot> robotsAux = new ArrayList<>();
        
        try {
            List<String> lineas = this.servicios.cargar(ARCHIVO);
            
                for (String linea : lineas) {

                    JsonObject jsonObject = JsonParser.parseString(linea).getAsJsonObject();
                    
                    Robot rob = null;
                    
                    if (jsonObject.has("cantidadTareas")){
                        rob = gson.fromJson(linea, Domestico.class); 
                    }
                    
                    else if (jsonObject.has("cargaMaxima")){
                        rob = gson.fromJson(linea, Industrial.class); 
                    }
                    
                    if (rob != null) {
                        robotsAux.add(rob);
                    }
                }
                
        } catch (Exception e) {
               System.out.println(e.getMessage());
        }
        this.laboratorio = new Laboratorio(robotsAux);
        this.actualizarListView();
    }
    
}
