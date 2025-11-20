package controllers;

import exceptions.CampoObligatorioException;
import exceptions.EnergiaInvalidaException;
import exceptions.NumeroSerieExistenteException;
import exceptions.NumeroSerieInvalido;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import models.Domestico;
import models.Industrial;
import models.Robot;

public class FormularioController implements Initializable {
    
    @FXML
    private Button btnAceptar;

    @FXML
    private Button btnCancelar;
    
    @FXML
    private ComboBox<String> cbTipoRobot;

    @FXML
    private AnchorPane formDomestico;

    @FXML
    private AnchorPane formIndustrial;

    @FXML
    private TextField txtCargaMax;

    @FXML
    private TextField txtEnergia;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtSerie;

    @FXML
    private TextField txtTareasDomesticas;
  
    private Robot robot;
    
    private boolean confirmado;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cbTipoRobot.getItems().addAll("Domestico", "Industrial");
        actualizarFormularioDinamico(null);
                
    }    

    private void actualizarFormularioDinamico(String tipoRobot) {
        
        formDomestico.setVisible("Domestico".equals(tipoRobot));
        formIndustrial.setVisible("Industrial".equals(tipoRobot));
    }
    
    @FXML
    private void tipoRobotCambiado(ActionEvent a) {
        
        String tipoSeleccionado = cbTipoRobot.getValue();
        actualizarFormularioDinamico(tipoSeleccionado);
    }
    
        @FXML
    void cancelar(ActionEvent event) {
        this.cerrarVentana();
    }
    
    private void cerrarVentana(){ 
        Stage stage = (Stage) btnCancelar.getScene().getWindow(); 
        stage.close();    
    }
    
     @FXML
    private void aceptar() throws CampoObligatorioException, NumeroSerieExistenteException, EnergiaInvalidaException, NumeroSerieInvalido{
        try {
            this.validarCamposVacios();
            
            String nombre = txtNombre.getText();
            int serie;
            int energia;
            try {
                serie = Integer.parseInt(txtSerie.getText());
                energia = Integer.parseInt(txtEnergia.getText());
            } catch (NumberFormatException e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Formato Inválido", "Asegúrese de ingresar números enteros válidos para los datos numericos.");
                return; 
            }

            String tipoRobot = cbTipoRobot.getValue();
            
            if (tipoRobot.equals("Domestico")) {
                try {
                    Integer.parseInt(txtTareasDomesticas.getText());
                } catch (NumberFormatException e) {
                    mostrarAlerta(Alert.AlertType.ERROR, "Formato Inválido", "La cantidad de tareas debe ser un número entero válido.");
                    return;
                }
            } else if (tipoRobot.equals("Industrial")) {
                 try {
                    Double.parseDouble(txtCargaMax.getText());
                } catch (NumberFormatException e) {
                    mostrarAlerta(Alert.AlertType.ERROR, "Formato Inválido", "La carga máxima debe ser un número válido (decimales opcionales).");
                    return;
                }
            }
            
            if (this.robot == null){
                this.robot = crearRobotNuevo(nombre, serie, energia, tipoRobot);
            } else {
                actualizarRobotExistente(nombre, serie, energia);
            }
            this.confirmado = true;
            this.cerrarVentana();

        } catch (CampoObligatorioException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Faltan Datos", e.getMessage());
        } catch (EnergiaInvalidaException e){
            mostrarAlerta(Alert.AlertType.WARNING, "Energia fuera de rango", e.getMessage());
        } catch (NumeroSerieExistenteException e){
            mostrarAlerta(Alert.AlertType.ERROR, "Número de Serie Existente", e.getMessage());
        } catch (NumeroSerieInvalido e){
            mostrarAlerta(Alert.AlertType.ERROR, "Número de Serie Inválido", e.getMessage());
        }
    }
    
    private void validarCamposVacios() throws CampoObligatorioException {
        String tipoRobot = cbTipoRobot.getValue();

        if (txtNombre.getText().isEmpty() || txtSerie.getText().isEmpty() || txtEnergia.getText().isEmpty()
             || tipoRobot == null) {
            throw new CampoObligatorioException("Por favor, complete todos los campos.");
        }
        
        if (tipoRobot.equals("Domestico") && txtTareasDomesticas.getText().isEmpty()) {
            throw new CampoObligatorioException("Por favor, indique cantidad de tareas domesticas.");
        }
        else if (tipoRobot.equals("Industrial") && txtCargaMax.getText().isEmpty()) {
            throw new CampoObligatorioException("Por favor, indique la carga maxima.");
        }
    }
    
    
    private Robot crearRobotNuevo(String nombre, int serie, int energia, String tipoRobot) throws NumeroSerieInvalido, EnergiaInvalidaException{

        switch (tipoRobot) {
            case "Domestico":
                 int cantidadTareas = Integer.parseInt(txtTareasDomesticas.getText());
                return new Domestico(cantidadTareas, nombre, energia, serie);
            case "Industrial":
                double cargaMax = Double.parseDouble(txtCargaMax.getText());
                return new Industrial(cargaMax, nombre, energia, serie);
            default:
                return null;
        }
    }
    
    private void actualizarRobotExistente(String nombre, int serie, int energia) throws NumeroSerieExistenteException, EnergiaInvalidaException {

        this.robot.setNombre(nombre);
        this.robot.setEnergia(energia);
        this.robot.setNumeroSerie(serie);

        if (this.robot instanceof Domestico domestico) {
            domestico.setCantidadTareas(Integer.parseInt(txtTareasDomesticas.getText()));
        } else if (this.robot instanceof Industrial industrial) {
            industrial.setCargaMaxima(Double.parseDouble(txtCargaMax.getText()));
        }
    }
    
    public Robot getRobot(){
        return this.confirmado ? this.robot : null; 
    }
    
     public void setRobot(Robot robot) {
        this.robot = robot; 

        if (robot != null) { 

            this.txtNombre.setText(robot.getNombre());
            this.txtSerie.setText(String.valueOf(robot.getNumeroSerie())); 
            this.txtEnergia.setText(String.valueOf(robot.getEnergia()));
            
            if (robot instanceof Domestico domestico) { 

                cbTipoRobot.setValue("Domestico");
                actualizarFormularioDinamico("Domestico");
                this.txtTareasDomesticas.setText(String.valueOf(domestico.getCantidadTareas()));

            } else if (robot instanceof Industrial industrial) { 

                cbTipoRobot.setValue("Industrial");
                actualizarFormularioDinamico("Industrial");
                this.txtCargaMax.setText(String.valueOf(industrial.getCargaMaxima()));

            this.cbTipoRobot.setDisable(true);
            this.txtSerie.setDisable(true);
            }
        }
    }
    
    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText("ADVERTENCIA"); 
        alert.setContentText(mensaje);
        alert.showAndWait();
    }    
}
