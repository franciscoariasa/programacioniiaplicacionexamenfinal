/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package programacion2ExamenFinal.vistas;


import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import programacion2ExamenFinal.clasesDeModelo.HorarioDeTrabajo;
import programacion2ExamenFinal.clasesDeModelo.Medico;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeBaseDeDatos;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeHorariosDeTrabajo;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeMedicos;
import programacion2ExamenFinal.utils.HoraUtilBaseDeDatos;

/**
 *
 * @author F
 */
public class ControladorNuevoDialogoHorarios implements Initializable{

    @FXML
    private TextField tfDiaDeTrabajo;
    
    @FXML
    private TextField tfHoraEntrada;
    
    @FXML
    private TextField tfHoraSalida;
    
    @FXML
    private ComboBox cbMatricula;
    
  
    @FXML
    private ObservableList<Medico> matriculas;

    
    private Stage escenarioDialogo;
    private HorarioDeTrabajo horario;
    private boolean okClickeado = false;
    
     
    public void setEscenarioDeDialogo(Stage escenarioDialogo) {
        this.escenarioDialogo = escenarioDialogo;
    }
    @FXML
    @Override
    public void initialize(URL location, ResourceBundle resources) {
     
        ControladorDeMedicos controladorDeMedicos = new ControladorDeMedicos(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
        matriculas = FXCollections.observableArrayList();
        
        Medico.llenarComboBoxMatriculas(controladorDeMedicos.getConexion(), matriculas);
        cbMatricula.setItems(matriculas);
        controladorDeMedicos.desconectarse();

  }
    public void setHorarios(HorarioDeTrabajo horario){
        
        this.horario = horario;
     
        cbMatricula.setValue(horario.getMatricula());
        tfDiaDeTrabajo.setText(horario.getDiaDeTrabajo());
        tfHoraEntrada.setText(HoraUtilBaseDeDatos.format(horario.getHoraDeEntrada()));
        tfHoraEntrada.setPromptText("HH:mm:ss");
        tfHoraSalida.setText(HoraUtilBaseDeDatos.format(horario.getHoraDeSalida()));
        tfHoraSalida.setPromptText("HH:mm:ss");

        
        
    }
     public boolean estaClickeado() {
        return okClickeado;
    }
         private boolean esEntradaValida() {
        String mensajeDeError = "";
     
       /* if(cbMatricula.getValue() == null || cbMatricula.getValue().toString().length() == 0){
            mensajeDeError += "matricula no válida. !\n";
        }
        */
        if(tfDiaDeTrabajo.getText() == null || tfDiaDeTrabajo.getText().length() == 0){
            mensajeDeError += "dia de trabajo no válido!\n";
        }

        if(tfHoraEntrada.getText() == null || tfHoraEntrada.getText().length() == 0){
            mensajeDeError += "hora de entrada no válida!\n";
        }
        else if(!HoraUtilBaseDeDatos.validTime(tfHoraEntrada.getText())){
            mensajeDeError += "hora de entrada no válida. Usar el formato HH:mm:ss!\n";
        }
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
            
            Medico medico = (Medico) cbMatricula.getSelectionModel().getSelectedItem();
            
            int matricula = medico.getMatricula();
  
            horario = new HorarioDeTrabajo();
           horario.setMatricula(matricula);
            horario.setDiaDeTrabajo(tfDiaDeTrabajo.getText());
            horario.setHoraDeEntrada(HoraUtilBaseDeDatos.parse(tfHoraEntrada.getText()));
            horario.setHoraDeSalida(HoraUtilBaseDeDatos.parse(tfHoraSalida.getText()));
            controladorDeHorarios.ingresar(horario);

        okClickeado = true;
        
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setContentText("ingresado exitosamente");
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

