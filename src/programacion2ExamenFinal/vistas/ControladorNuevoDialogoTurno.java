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
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import programacion2ExamenFinal.clasesDeModelo.CodigoAutoIncremental;
import programacion2ExamenFinal.clasesDeModelo.Medico;
import programacion2ExamenFinal.clasesDeModelo.Paciente;
import programacion2ExamenFinal.clasesDeModelo.Turno;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeBaseDeDatos;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeMedicos;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDePacientes;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeTurnos;
import programacion2ExamenFinal.utils.FechaHoraUtil;
import programacion2ExamenFinal.utils.FechaHoraUtilBaseDeDatos;

/**
 *
 * @author F
 */
public class ControladorNuevoDialogoTurno implements Initializable{
    
   @FXML
    private Label lbCodigo;
   @FXML
   private ComboBox cbMatricula;
   @FXML
   private ComboBox cbDni;
   @FXML
   private TextField tfMotivo;
   @FXML
   private TextField tfFechaHora;
   
    @FXML
    private ObservableList<Medico> matriculas;
    
    @FXML
    private ObservableList<Paciente>documentos;
 
    private Stage escenarioDialogo;
    private Turno turno;
    private boolean okClickeado = false;
    
    CodigoAutoIncremental codigoAutoIncremental = new CodigoAutoIncremental();
    
    public void setEscenarioDeDialogo(Stage escenarioDialogo) {
        this.escenarioDialogo = escenarioDialogo;
    }
    
    public void setTurno(Turno turno) {
        this.turno = turno;

        lbCodigo.setText(Integer.toString(codigoAutoIncremental.codigoAutoIncremental()));
        cbMatricula.setValue(turno.getMatricula());
        cbDni.setValue(turno.getDni());
        tfMotivo.setText(turno.getMotivo());
        tfFechaHora.setText(FechaHoraUtil.format(turno.getFechaHora()));
        tfFechaHora.setPromptText("dd.MM.yyyy HH:mm:ss");
       
    }
    public boolean estaClickeado() {
        return okClickeado;
    }
    @FXML
    private void btOk(){
        
  
        
        if(esEntradaValida()){
        
            ControladorDeTurnos controladorDeTurnos = new ControladorDeTurnos(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
            
            Medico medico = (Medico) cbMatricula.getSelectionModel().getSelectedItem();
            
            int matricula = medico.getMatricula();
            
            Paciente paciente = (Paciente) cbDni.getSelectionModel().getSelectedItem();
            
            int dni = paciente.getDni();
            
            turno.setCodigo(codigoAutoIncremental.codigoAutoIncremental());
            turno.setMatricula(matricula);
            turno.setDni(dni);
            turno.setMotivo(tfMotivo.getText());
            turno.setFechaHora(FechaHoraUtil.parse(tfFechaHora.getText()));
           controladorDeTurnos.ingresar(turno);
           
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
    private boolean esEntradaValida() {
        String mensajeDeError = "";

         if(cbMatricula.getValue() == null || cbMatricula.getValue().toString().length() == 0){
            mensajeDeError += "matricula no válida. !\n";
        }
         
         if(cbDni.getValue() == null || cbDni.getValue().toString().length() == 0){
             mensajeDeError += "documento no válido. !\n";
         }
        if(tfMotivo.getText() == null || tfMotivo.getText().length() == 0){
            mensajeDeError += "motivo no válido!\n";
        }
        if(tfFechaHora.getText() == null || tfFechaHora.getText().length() == 0){
            mensajeDeError += "fechaHora no válida!\n";
        }
        else{
            if(!FechaHoraUtil.validDate(tfFechaHora.getText())){
            mensajeDeError += "fechaHora no válida. Usar el formato dd.mm.yyyy HH:mm:ss!\n";
        }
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

    @Override
    public void initialize(URL location, ResourceBundle resources) {
      //matriculas
        ControladorDeMedicos controladorDeMedicos = new ControladorDeMedicos(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
        matriculas = FXCollections.observableArrayList();
        
        Medico.llenarComboBoxMatriculas(controladorDeMedicos.getConexion(), matriculas);
        cbMatricula.setItems(matriculas);
        controladorDeMedicos.desconectarse();
        //Documentos
        ControladorDePacientes controladorDePacientes = new ControladorDePacientes(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
        
        documentos = FXCollections.observableArrayList();
        
        Paciente.llenarComboBoxDocumentos(controladorDePacientes.getConexion(), documentos);
        
        cbDni.setItems(documentos);
        
        controladorDePacientes.desconectarse();
        
    }
    
    
    
}
