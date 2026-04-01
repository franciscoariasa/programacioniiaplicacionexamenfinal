/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package programacion2ExamenFinal.vistas;

import impl.org.controlsfx.i18n.Localization;
import java.util.Locale;
import java.util.function.Predicate;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.stage.StageStyle;
import programacion2ExamenFinal.AppPrincipal;
import programacion2ExamenFinal.clasesDeModelo.Turno;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeBaseDeDatos;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeTurnos;
import programacion2ExamenFinal.utils.FechaHoraUtil;

/**
 *
 * @author F
 */
public class ControladorDeVistasTurnosConsultaComoAdministrador {
    
    @FXML
    private TableView<Turno>tbTurnos;
    @FXML
    private TableColumn<Turno,Integer>tbcCodigo;
    @FXML
    private TableColumn<Turno,Integer>tbcMatricula;
    @FXML
    private TableColumn<Turno,Integer>tbcDni;
    @FXML
    private TableColumn<Turno,String>tbcEspecialidad;
    
    @FXML
    private Label lbCodigo;
    @FXML
    private Label lbMatricula;
    @FXML
    private Label lbNombreMedico;
    @FXML
    private Label lbApellidoMedico;
    @FXML
    private Label lbEspecialidad;
    @FXML
    private Label lbDni;
    @FXML
    private Label lbNombrePaciente;
    @FXML
    private Label lbApellidoPaciente;
    @FXML
    private Label lbMotivo;
    @FXML
    private Label lbFechaHora;
    
     @FXML
    private Label lbBuscar;
    @FXML
    private TextField tfBuscar;

    private AppPrincipal aplicacion;    
    
    ControladorDeTurnos controladorDeTurnos = new ControladorDeTurnos(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
    
    ObservableList<Turno> turnos = FXCollections.observableArrayList();
    
        public ControladorDeVistasTurnosConsultaComoAdministrador(){
        Localization.setLocale(new Locale("en","ES"));
      
    }
    private void mostrarTurnos(Turno turno) {
      
    if (turno != null) {
        // Fill the labels with info from the person object.
        
        lbCodigo.setText(Integer.toString(turno.getCodigo()));
        lbMatricula.setText(Integer.toString(turno.getMatricula()));
        lbNombreMedico.setText(turno.getNombreMedico());
        lbApellidoMedico.setText(turno.getApellidoMedico());
        lbEspecialidad.setText(turno.getEspecialidadMedico());
        lbDni.setText(Integer.toString(turno.getDni()));
        lbNombrePaciente.setText(turno.getNombrePaciente());
        lbApellidoPaciente.setText(turno.getApellidoPaciente());
        lbMotivo.setText(turno.getMotivo());
        lbFechaHora.setText(FechaHoraUtil.format(turno.getFechaHora()));
        
        // TODO: We need a way to convert the birthday into a String! 
        // birthdayLabel.setText(...);
    } else {
      
        lbCodigo.setText("");
        lbMatricula.setText("");
        lbNombreMedico.setText("");
        lbApellidoMedico.setText("");
        lbEspecialidad.setText("");
        lbDni.setText("");
        lbNombrePaciente.setText("");
        lbApellidoPaciente.setText("");
        lbMotivo.setText("");
        lbFechaHora.setText("");
        
    }
    }
      @FXML
    private void initialize(){
     
        turnos.addAll(controladorDeTurnos.buscarTodos());
        tbTurnos.setItems(turnos);
        
        tbcCodigo.setCellValueFactory(cellData -> cellData.getValue().codigoProperty().asObject());
        tbcMatricula.setCellValueFactory(cellData -> cellData.getValue().matriculaProperty().asObject());
        tbcDni.setCellValueFactory(cellData -> cellData.getValue().dniProperty().asObject());
        tbcEspecialidad.setCellValueFactory(cellData -> cellData.getValue().especialidadMedicoProperty());
       
        
      //limpia los detalles personales
        mostrarTurnos(null);
        
       
        // Listen for selection changes and show the person details when changed.
   
     tbTurnos.getSelectionModel().selectedItemProperty().addListener(
             (observable, oldValue, newValue) -> mostrarTurnos(newValue));
     
     lbBuscar.setText("Buscar por código, buscar " + "\n" + " por matricula, buscar por " + "\n" + " por documento de identidad o " + "\n" + "buscar por especialidad");

    }
    public void setApp(AppPrincipal aplicacion){
        this.aplicacion = aplicacion;

    }
    
    @FXML
    private void btVolver(){
        aplicacion.menuDeAdministrador();
    }
    @FXML
    private void tfBuscar(KeyEvent event){
        
       FilteredList filtro = new FilteredList(turnos,e->true);
        
        tfBuscar.textProperty().addListener((observable,oldValue, newValue) ->
        
        { filtro.setPredicate((Predicate<? super Turno>) (Turno turno) ->{
        
            if(newValue.isEmpty() || newValue == null){
                return true;
            }
            String filtroMinusculas = newValue.toLowerCase();
            
            if(String.valueOf(turno.getCodigo()).contains(newValue)){
                    return true;
                    }
            else if(String.valueOf(turno.getMatricula()).contains(newValue)){
                return true;
            }
            else if(String.valueOf(turno.getDni()).contains(newValue)){
                return true;
            }
            else if(turno.getEspecialidadMedico().toLowerCase().contains(filtroMinusculas)){
                return true;
            }
        
        return false;
        
        });
        
        }
        );
        
        SortedList sorteo = new SortedList(filtro);
        
        sorteo.comparatorProperty().bind(tbTurnos.comparatorProperty());
        
        tbTurnos.setItems(sorteo);
    }
    
   @FXML
   private void btCuantosTurnosPorEspecialidad(){
       
       int selectedIndex = tbTurnos.getSelectionModel().getSelectedIndex();
       
       if(selectedIndex >= 0){
           
           controladorDeTurnos = new ControladorDeTurnos(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
           
           int resultado = controladorDeTurnos.buscarCuantosPorEspecialidad(lbEspecialidad.getText());
           
            if(resultado == 1){
             
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        
        alerta.initStyle(StageStyle.UNDECORATED);

        alerta.setContentText("Hay en total: " + resultado + " turno por: " + lbEspecialidad.getText());
        
        alerta.showAndWait();
             
         }
         else{
          
       Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        
        alerta.initStyle(StageStyle.UNDECORATED);

        alerta.setContentText("Hay en total: " + resultado + " turnos por: " + lbEspecialidad.getText());
        
        alerta.showAndWait();
         }
       }
   }
   @FXML
   private void btCuantosTurnosPorPaciente(){
       
        int selectedIndex = tbTurnos.getSelectionModel().getSelectedIndex();
       
       if(selectedIndex >= 0){
           
           controladorDeTurnos = new ControladorDeTurnos(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
           
           int resultado = controladorDeTurnos.buscarCuantosPorDni(Integer.parseInt(lbDni.getText()));
           
                 if(resultado == 1){
             
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        
        alerta.initStyle(StageStyle.UNDECORATED);
        
        alerta.setHeaderText("Paciente: " + lbNombrePaciente.getText() + " " + lbApellidoPaciente.getText());

        alerta.setContentText("Este paciente tiene: " + resultado + " turno.");
        
        alerta.showAndWait();
             
         }
         else{
          
      Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        
        alerta.initStyle(StageStyle.UNDECORATED);
        
        alerta.setHeaderText("Paciente: " + lbNombrePaciente.getText() + " " + lbApellidoPaciente.getText());

        alerta.setContentText("Este paciente tiene: " + resultado + " turnos.");
        
        alerta.showAndWait();
             
         }
         
       }
   }
   @FXML
   private void btCuantosTurnosPorMedico(){
       
        int selectedIndex = tbTurnos.getSelectionModel().getSelectedIndex();
       
       if(selectedIndex >= 0){
           
           controladorDeTurnos = new ControladorDeTurnos(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
           
           int resultado = controladorDeTurnos.buscarCuantosPorMatricula(Integer.parseInt(lbMatricula.getText()));
           
                       if(resultado == 1){
             
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        
        alerta.initStyle(StageStyle.UNDECORATED);
        
        alerta.setHeaderText("Médico: " + lbNombreMedico.getText() + " " + lbApellidoMedico.getText());

        alerta.setContentText("Este médico tiene: " + resultado + " turno.");
        
        alerta.showAndWait();
             
         }
         else{
          
      Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        
        alerta.initStyle(StageStyle.UNDECORATED);
        
        alerta.setHeaderText("Médico: " + lbNombreMedico.getText() + " " + lbApellidoMedico.getText());

        alerta.setContentText("Este médico tiene: " + resultado + " turnos.");
        
        alerta.showAndWait();
             
         }
       }
   }
 
}
