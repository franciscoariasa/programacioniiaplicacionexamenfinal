/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package programacion2ExamenFinal.vistas;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import programacion2ExamenFinal.clasesDeModelo.HorarioDeTrabajo;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeBaseDeDatos;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeHorariosDeTrabajo;
import programacion2ExamenFinal.utils.HoraUtilBaseDeDatos;

/**
 *
 * @author F
 */
public class ControladorDeEdicionDeDialogoDeHorarios {
    
    
    
    
      @FXML
    private Label lbMatricula;
    
    @FXML
    private Label lbDiaTrabajo;
    
    @FXML
    private Label lbHoraEntrada;
    
    @FXML
    private TextField tfHoraSalida;

    private Stage escenarioDialogo;
    private HorarioDeTrabajo horario;
    private boolean okClickeado = false;
    
     
    public void setEscenarioDeDialogo(Stage escenarioDialogo) {
        this.escenarioDialogo = escenarioDialogo;
    }
    @FXML
    private void initialize(URL location, ResourceBundle resources) {
       
        
  }
    public void setHorarios(HorarioDeTrabajo horario){
        this.horario = horario;
      
        lbMatricula.setText(Integer.toString(horario.getMatricula()));
        lbDiaTrabajo.setText(horario.getDiaDeTrabajo());
        lbHoraEntrada.setText(HoraUtilBaseDeDatos.format(horario.getHoraDeEntrada()));
        tfHoraSalida.setText(HoraUtilBaseDeDatos.format(horario.getHoraDeSalida()));
        tfHoraSalida.setPromptText("HH:mm:ss");
        
        
    }
  
     public boolean estaClickeado() {
        return okClickeado;
    }
         private boolean esEntradaValida() {
        String mensajeDeError = "";
        
     /*   if(tfMatricula.getText() == null || tfMatricula.getText().length() == 0){
            mensajeDeError += "matricula no válida!\n";
        }
        else{
            try{
            Integer.parseInt(tfMatricula.getText());
            }catch(NumberFormatException e){
                mensajeDeError += "matricula no válida(debe ser un integer)!\n";          
             }
        }  */

        if(tfHoraSalida.getText() == null || tfHoraSalida.getText().length() == 0){
            mensajeDeError += "hora de entrada no válida!\n";
        }
        else if(!HoraUtilBaseDeDatos.validTime(tfHoraSalida.getText())){
            mensajeDeError += "hora de entrada no válida. Usar el formato HH:mm:ss!\n";
        }
 

        if (mensajeDeError.length() == 0) {
            return true;
        } else {
            // Show the error message.
            
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            
            alerta.setTitle("Inválido");
            alerta.setHeaderText("tipear bien los campos.");
            alerta.showAndWait();
            
            return false;
        }
    }
           @FXML
    private void btOk(){
        
        if(esEntradaValida()){
        
            ControladorDeHorariosDeTrabajo controladorDeHorarios = new ControladorDeHorariosDeTrabajo(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
            
            horario.setMatricula(Integer.parseInt(lbMatricula.getText()));
            horario.setDiaDeTrabajo(lbDiaTrabajo.getText());
            horario.setHoraDeEntrada(HoraUtilBaseDeDatos.parse(lbHoraEntrada.getText())); 
            horario.setHoraDeSalida(HoraUtilBaseDeDatos.parse(tfHoraSalida.getText()));
          
      controladorDeHorarios.actualizar(horario);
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
    
    
    
    
    
}
