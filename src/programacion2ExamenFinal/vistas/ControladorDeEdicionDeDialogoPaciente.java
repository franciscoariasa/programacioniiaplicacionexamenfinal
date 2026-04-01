/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package programacion2ExamenFinal.vistas;

import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.StringConverter;
import programacion2ExamenFinal.clasesDeModelo.Paciente;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeBaseDeDatos;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDePacientes;
import programacion2ExamenFinal.utils.FechaUtilBaseDeDatos;

/**
 *
 * @author F
 */
public class ControladorDeEdicionDeDialogoPaciente implements Initializable{
    
    
       @FXML
   private Label lbDni;
   @FXML
   private TextField tfNombre;
   @FXML
   private TextField tfApellido;
   @FXML
   private DatePicker dpFechaNacimiento;
   @FXML
   private TextField tfDireccion;
   @FXML
   private TextField tfTelefono;
   @FXML
   private TextField tfObraSocial;
  
    
    private Stage escenarioDialogo;
    private Paciente paciente;
    private boolean okClickeado = false;

    public void setEscenarioDeDialogo(Stage escenarioDialogo) {
        this.escenarioDialogo = escenarioDialogo;
    }
    
    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;

        lbDni.setText(Integer.toString(paciente.getDni()));
        tfNombre.setText(paciente.getNombre());
        tfApellido.setText(paciente.getApellido());
        dpFechaNacimiento.setValue(paciente.getFechaDeNacimiento());
        dpFechaNacimiento.setPromptText("dd.MM.yyyy");
        tfDireccion.setText(paciente.getDireccion());
        tfTelefono.setText(Long.toString(paciente.getTelefono()));
        tfObraSocial.setText(paciente.getMutual());
        
    }
    public boolean estaClickeado() {
        return okClickeado;
    }
    @FXML
    private void btOk(){
        
        if(esEntradaValida()){
        
            ControladorDePacientes controladorDePacientes = new ControladorDePacientes(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
            
            paciente.setDni(Integer.parseInt(lbDni.getText()));
            paciente.setNombre(tfNombre.getText());
            paciente.setApellido(tfApellido.getText());
            paciente.setFechaDeNacimiento(dpFechaNacimiento.getValue());
            paciente.setDireccion(tfDireccion.getText());
            paciente.setTelefono(Long.parseLong(tfTelefono.getText()));
            paciente.setMutual(tfObraSocial.getText());
            
            controladorDePacientes.actualizar(paciente);
           
        okClickeado = true;
        
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setContentText("información modificada exitosamente");
        alerta.initStyle(StageStyle.UNDECORATED);
        alerta.showAndWait();
        escenarioDialogo.close();
        
        }
    }
    @FXML
    private void btCancelar(){
        escenarioDialogo.close();
    }
    private boolean esEntradaValida() {
        String mensajeDeError = "";

        if(tfNombre.getText() == null || tfNombre.getText().length() == 0){
            mensajeDeError += "nombre no válido!\n";
        }
       /* else{
            //try to parse the id into an int
            try{
                Integer.parseInt(campoId.getText());
            }catch(NumberFormatException e){
                mensajeDeError += "id no válido (debe ser un Integer)!\n";
            }
        } */
        if (tfApellido.getText() == null || tfApellido.getText().length() == 0) {
            mensajeDeError += "apellido no válido!\n"; 
        }
        if(dpFechaNacimiento.getValue() == null || dpFechaNacimiento.getValue().toString().length() == 0){
            mensajeDeError += "fecha de nacimiento no válida!\n.";
        }else if(!FechaUtilBaseDeDatos.validDate(FechaUtilBaseDeDatos.format(dpFechaNacimiento.getValue()))){
            mensajeDeError += "fecha de nacimiento no válida. Usar el formato yyyy-MM-dddd!\n";
        }
        if(tfDireccion.getText() == null || tfDireccion.getText().length() == 0){
            mensajeDeError += "dirección no válida!\n";
        }
        if (tfTelefono.getText() == null || tfTelefono.getText().length() == 0) {
            mensajeDeError += "dirección no válida!\n"; 
        }else{
            //try to parse the id into an int
            try{
                Long.parseLong(tfTelefono.getText());
            }catch(NumberFormatException e){
                mensajeDeError += "teléfono no válido (debe ser un Long)!\n";
            }
        }
        if(tfObraSocial.getText() == null || tfObraSocial.getText().length() == 0){
            mensajeDeError += "obra social no válida!\n";
        }
        
        if (mensajeDeError.length() == 0) {
            return true;
        } else {
            // Show the error message.
            
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            
            alerta.setTitle("Inválido");
            alerta.setHeaderText("tipear bien los campos.");
            alerta.initStyle(StageStyle.UNDECORATED);
            alerta.showAndWait();
            
            return false;
        }
    }
    
    @FXML
   @Override
    public void initialize(URL location, ResourceBundle resources) {
       
          dpFechaNacimiento.setConverter(
        new StringConverter<LocalDate>() {
          final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

          @Override
          public String toString(LocalDate date) {
            return (date != null) ? dateFormatter.format(date) : "";
          }

          @Override
          public LocalDate fromString(String string) {
            return (string != null && !string.isEmpty())
                ? LocalDate.parse(string, dateFormatter)
                : null;
          }
        });

  }
}
