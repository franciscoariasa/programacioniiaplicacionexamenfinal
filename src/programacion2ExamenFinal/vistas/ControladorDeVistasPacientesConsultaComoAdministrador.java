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
import programacion2ExamenFinal.clasesDeModelo.Paciente;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeBaseDeDatos;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDePacientes;
import programacion2ExamenFinal.utils.FechaUtil;

/**
 *
 * @author F
 */
public class ControladorDeVistasPacientesConsultaComoAdministrador {
    
    @FXML
    private Label lbBuscar;
    @FXML
    private TextField tfBuscar;
    
     @FXML
    private TableView<Paciente> tbPacientes;
    
    @FXML
    private TableColumn<Paciente,Integer>tbcDni;
    @FXML
    private TableColumn<Paciente,String>tbcNombre;
    @FXML
    private TableColumn<Paciente,String>tbcApellido;
    @FXML
    private TableColumn<Paciente,String>tbcObraSocial;
    @FXML
    private Label lbDni;
    @FXML
    private Label lbNombre;
    @FXML
    private Label lbApellido;
    @FXML
    private Label lbFechaNacimiento;
    @FXML
    private Label lbDireccion;
    @FXML
    private Label lbTelefono;
    @FXML
    private Label lbObraSocial;
    
    private AppPrincipal aplicacion;
    
    ControladorDePacientes controladorDePacientes = new ControladorDePacientes(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
    
    ObservableList<Paciente> pacientes = FXCollections.observableArrayList();
    
   
    
    public ControladorDeVistasPacientesConsultaComoAdministrador(){
        Localization.setLocale(new Locale("en","ES"));
      
    }
    private void mostrarPacientes(Paciente paciente) {
      
    if (paciente != null) {
        // Fill the labels with info from the person object.
        
        lbDni.setText(Integer.toString(paciente.getDni()));
        lbNombre.setText(paciente.getNombre());
        lbApellido.setText(paciente.getApellido());
        lbFechaNacimiento.setText(FechaUtil.format(paciente.getFechaDeNacimiento()));
        lbDireccion.setText(paciente.getDireccion());
        lbTelefono.setText(Long.toString(paciente.getTelefono()));
        lbObraSocial.setText(paciente.getMutual());

        // TODO: We need a way to convert the birthday into a String! 
        // birthdayLabel.setText(...);
    } else {
        // Person is null, remove all the text.
      lbDni.setText("");
        lbNombre.setText("");
        lbApellido.setText("");
        lbFechaNacimiento.setText("");
        lbDireccion.setText("");
        lbTelefono.setText("");
        lbObraSocial.setText("");
    }
    }
      @FXML
    private void initialize(){
     
   
        pacientes.addAll(controladorDePacientes.buscarTodos());
        
        tbPacientes.setItems(pacientes);
       /// Initialize the person table with the two columns.
    
        tbcDni.setCellValueFactory(cellData -> cellData.getValue().dniProperty().asObject());
        tbcNombre.setCellValueFactory(cellData -> cellData.getValue().nombreProperty());
        tbcApellido.setCellValueFactory(cellData -> cellData.getValue().apellidoProperty());
        tbcObraSocial.setCellValueFactory(cellData -> cellData.getValue().mutualProperty());
        
        
        
      //limpia los detalles personales
        mostrarPacientes(null);
        
       
        // Listen for selection changes and show the person details when changed.
    
     tbPacientes.getSelectionModel().selectedItemProperty().addListener(
             (observable, oldValue, newValue) -> mostrarPacientes(newValue));
     
      lbBuscar.setText("Buscar por documento de identidad");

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
        
       FilteredList filtro = new FilteredList(pacientes,e->true);
        
        tfBuscar.textProperty().addListener((observable,oldValue, newValue) ->
        
        { filtro.setPredicate((Predicate<? super Paciente>) (Paciente paciente) ->{
        
            if(newValue.isEmpty() || newValue == null){
                return true;
            }
         
            else if(String.valueOf(paciente.getDni()).contains(newValue)){
                return true;
            }
        
        return false;
        
        });
        
        }
        );
        
        SortedList sorteo = new SortedList(filtro);
        
        sorteo.comparatorProperty().bind(tbPacientes.comparatorProperty());
        
        tbPacientes.setItems(sorteo);
    }
    @FXML
    private void btCuantosPacientes(){
        int resultado = controladorDePacientes.buscarCuantos();
         
         if(resultado == 1){
             
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        
        alerta.initStyle(StageStyle.UNDECORATED);

        alerta.setContentText("Hay en total: " + resultado + " paciente");
        
        alerta.showAndWait();
             
         }
         else{
          
       Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        
        alerta.initStyle(StageStyle.UNDECORATED);

        alerta.setContentText("Hay en total: " + resultado + " pacientes");
        
        alerta.showAndWait();
         }
    }
    
}
