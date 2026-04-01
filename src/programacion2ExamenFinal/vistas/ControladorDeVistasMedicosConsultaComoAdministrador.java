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
import programacion2ExamenFinal.clasesDeModelo.Medico;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeBaseDeDatos;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeMedicos;

/**
 *
 * @author F
 */
public class ControladorDeVistasMedicosConsultaComoAdministrador {
    
     
    @FXML
    private TableView<Medico> tbMedicos;
    
    @FXML
    private TableColumn<Medico,Integer>tbcMatricula;
    @FXML
    private TableColumn<Medico,String>tbcNombre;
    @FXML
    private TableColumn<Medico,String>tbcApellido;
    @FXML
    private TableColumn<Medico,String>tbcEspecialidad;
    @FXML
    private Label lbMatricula;
    @FXML
    private Label lbNombre;
    @FXML
    private Label lbApellido;
    @FXML
    private Label lbEspecialidad;
    @FXML
    private Label lbTelefono;
    @FXML
    private Label lbCorreo;
    
    @FXML
    private Label lbBuscar;
    
    @FXML
    private TextField tfBuscar;
    
    private AppPrincipal aplicacion;
    
    ControladorDeMedicos controladorDeMedicos = new ControladorDeMedicos(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
    
    ObservableList<Medico> medicos = FXCollections.observableArrayList();
   
    public ControladorDeVistasMedicosConsultaComoAdministrador(){
        Localization.setLocale(new Locale("en","ES"));
      
    }
   
    private void mostrarMedicos(Medico medico) {
      
    if (medico != null) {
        // Fill the labels with info from the person object.
        lbMatricula.setText(Integer.toString(medico.getMatricula()));
        lbNombre.setText(medico.getNombre());
        lbApellido.setText(medico.getApellido());
        lbEspecialidad.setText(medico.getEspecialidad());
        lbTelefono.setText(Long.toString(medico.getTelefono()));
        lbCorreo.setText(medico.getCorreo());

        // TODO: We need a way to convert the birthday into a String! 
        // birthdayLabel.setText(...);
    } else {
        // Person is null, remove all the text.
        lbMatricula.setText("");
        lbNombre.setText("");
        lbApellido.setText("");
        lbEspecialidad.setText("");
        lbTelefono.setText("");
        lbCorreo.setText("");
    }
    }
      @FXML
    private void initialize(){
     
        medicos.addAll(controladorDeMedicos.buscarTodos());
        tbMedicos.setItems(medicos);
       /// Initialize the person table with the two columns.
        tbcMatricula.setCellValueFactory(cellData -> cellData.getValue().matriculaProperty().asObject());
        tbcNombre.setCellValueFactory(cellData -> cellData.getValue().nombreProperty());
        tbcApellido.setCellValueFactory(cellData -> cellData.getValue().apellidoProperty());
        tbcEspecialidad.setCellValueFactory(cellData -> cellData.getValue().especialidadProperty());
        
      //limpia los detalles personales
        mostrarMedicos(null);
        
       
        // Listen for selection changes and show the person details when changed.
    
        
     tbMedicos.getSelectionModel().selectedItemProperty().addListener(
             (observable, oldValue, newValue) -> mostrarMedicos(newValue));
     
     lbBuscar.setText("Buscar por matricula");

    }
    public void setApp(AppPrincipal aplicacion){
        this.aplicacion = aplicacion;
        
    }
        
   
    @FXML
    private void btHorarios(){
   
        aplicacion.consultaDeHorariosComoAdministrador();
    }

    @FXML
    private void btVolver(){
        aplicacion.menuDeAdministrador();
    }
    
    @FXML
    private void tfBuscar(KeyEvent event){
        
       FilteredList filtro = new FilteredList(medicos,e->true);
        
        tfBuscar.textProperty().addListener((observable,oldValue, newValue) ->
        
        { filtro.setPredicate((Predicate<? super Medico>) (Medico medico) ->{
        
            if(newValue.isEmpty() || newValue == null){
                return true;
            }
            else if(String.valueOf(medico.getMatricula()).contains(newValue)){
                
                return true;
            }
        
        return false;
        
        });
        
        }
        );
        
        SortedList sorteo = new SortedList(filtro);
        
        sorteo.comparatorProperty().bind(tbMedicos.comparatorProperty());
        
        tbMedicos.setItems(sorteo);
    }
    @FXML
    private void btCuantosMedicos(){
        
        
       
        int resultado = controladorDeMedicos.buscarCuantos();
         
         if(resultado == 1){
             
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        
        alerta.initStyle(StageStyle.UNDECORATED);

        alerta.setContentText("Hay en total: " + resultado + " médico");
        
        alerta.showAndWait();
             
         }
         else{
          
       Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        
        alerta.initStyle(StageStyle.UNDECORATED);

        alerta.setContentText("Hay en total: " + resultado + " médicos");
        
        alerta.showAndWait();
         }
    }


}
