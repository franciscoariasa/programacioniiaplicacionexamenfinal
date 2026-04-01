/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package programacion2ExamenFinal.vistas;

import impl.org.controlsfx.i18n.Localization;
import java.time.LocalTime;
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
import javafx.scene.control.TablePosition;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.stage.StageStyle;
import programacion2ExamenFinal.AppPrincipal;
import programacion2ExamenFinal.clasesDeModelo.HorarioDeTrabajo;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeBaseDeDatos;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeHorariosDeTrabajo;
import programacion2ExamenFinal.utils.HoraUtilBaseDeDatos;

/**
 *
 * @author F
 */
public class ControladorDeVistasHorariosConsultaComoAdministrador {
    
    
   @FXML
    private TableView<HorarioDeTrabajo> tbHorarios;
    
    @FXML
    private TableColumn<HorarioDeTrabajo,Integer>tbcMatricula;
    @FXML
    private TableColumn<HorarioDeTrabajo,String>tbcDiaTrabajo;
    @FXML
    private TableColumn<HorarioDeTrabajo,LocalTime>tbcHoraEntrada;
    @FXML
    private TableColumn<HorarioDeTrabajo,LocalTime>tbcHoraSalida;
    @FXML
    private Label lbMatricula;
    @FXML
    private Label lbDiaTrabajo;
    @FXML
    private Label lbHoraEntrada;
    @FXML
    private Label lbHoraSalida;
    
    @FXML
    private Label lbBuscar;
    
    @FXML
    private TextField tfBuscar;

    private AppPrincipal aplicacionPrincipal;
    

   ControladorDeHorariosDeTrabajo controladorDeHorarios = new ControladorDeHorariosDeTrabajo(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
    
   ObservableList<HorarioDeTrabajo> horarios = FXCollections.observableArrayList();

      public void setApp(AppPrincipal aplicacion){
            
        this.aplicacionPrincipal = aplicacion;
    }
 
        public ControladorDeVistasHorariosConsultaComoAdministrador(){
             Localization.setLocale(new Locale("en","ES"));
       
        }
  
       //Alta-baja-modificacion de medicos
    
    @FXML
    private void btVolver(){
          aplicacionPrincipal.consultaDeMedicosComoAdministrador();
    }
    
    
     private void mostrarHorarios(HorarioDeTrabajo horario) {
      
    if (horario != null) {
        // Fill the labels with info from the person object.
        lbMatricula.setText(Integer.toString(horario.getMatricula()));
        lbDiaTrabajo.setText(horario.getDiaDeTrabajo());
        lbHoraEntrada.setText(HoraUtilBaseDeDatos.format(horario.getHoraDeEntrada()));
        lbHoraSalida.setText(HoraUtilBaseDeDatos.format(horario.getHoraDeSalida()));
        
    } else {
        // Person is null, remove all the text.
       lbMatricula.setText("");
        lbDiaTrabajo.setText("");
        lbHoraEntrada.setText("");
        lbHoraSalida.setText("");
    }
    }

    @FXML
    public void initialize() {
 
            horarios.addAll(controladorDeHorarios.buscarTodos());
            tbHorarios.setItems(horarios);
            tbcMatricula.setCellValueFactory(cellData -> cellData.getValue().matriculaProperty().asObject());
            tbcDiaTrabajo.setCellValueFactory(cellData -> cellData.getValue().diaDeTrabajoProperty());
            tbcHoraEntrada.setCellValueFactory(cellData -> cellData.getValue().horaDeEntradaProperty());
            tbcHoraSalida.setCellValueFactory(cellData -> cellData.getValue().horaDeSalidaProperty());
            
            //limpia los detalles personales
        mostrarHorarios(null);
        
       
        // Listen for selection changes and show the person details when changed.
    
     tbHorarios.getSelectionModel().selectedItemProperty().addListener(
             (observable, oldValue, newValue) -> mostrarHorarios(newValue));
            
     lbBuscar.setText("Buscar por matricula");
    }
    
     @FXML
    private void tfBuscar(KeyEvent event){
        
       FilteredList filtro = new FilteredList(horarios,e->true);
        
        tfBuscar.textProperty().addListener((observable,oldValue, newValue) ->
        
        { filtro.setPredicate((Predicate<? super HorarioDeTrabajo>) (HorarioDeTrabajo horario) ->{
        
            if(newValue.isEmpty() || newValue == null){
                return true;
            }

            else if(String.valueOf(horario.getMatricula()).contains(newValue)){
                return true;
            }
        
        return false;
        
        });
        
        }
        );
        
        SortedList sorteo = new SortedList(filtro);
        
        sorteo.comparatorProperty().bind(tbHorarios.comparatorProperty());
        
        tbHorarios.setItems(sorteo);
    }
    @FXML
    private void btCantidadDeHorariosPorMedico(){
        
             int selectedIndex = tbHorarios.getSelectionModel().getSelectedIndex();
    
    if(selectedIndex >= 0){
        
       controladorDeHorarios = new ControladorDeHorariosDeTrabajo(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
    
      //Aqui cuando dice getColumns().get() el numero que ponga dentro del .get() va a hacer referencia a la columna seleccionada, es decir, selecciono el campo dererminado de la columna determinada, si pongo 1 en el .get(), es decir, .get(1), selecciono la segunda columna. Y si es .get(0) selecciono la primer columna.
    //     Object valorCelda =tbMedicos.getColumns().get(1).getCellObservableValue(registro).getValue();
        TablePosition posicion = tbHorarios.getSelectionModel().getSelectedCells().get(0);
        
        int registro = posicion.getRow();
        Object valorCeldaMatricula = tbHorarios.getColumns().get(0).getCellObservableValue(registro).getValue();
         String valorCadenaMatricula = valorCeldaMatricula.toString();
         
         int matricula = Integer.parseInt(valorCadenaMatricula);
        

         int resultado = controladorDeHorarios.buscarCuantos(matricula);
         
         if(resultado == 1){
             
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        
        alerta.initStyle(StageStyle.UNDECORATED);
        
        alerta.setHeaderText("medico con matricula número: " + matricula);
        
        alerta.setContentText("este médico tiene: " + resultado + " horario de trabajo.");
        
        alerta.showAndWait();
             
         }
         else{
             Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
             
             alerta.initStyle(StageStyle.UNDECORATED);
        
        alerta.setHeaderText("medico con matricula número: " + matricula);
        
        alerta.setContentText("este médico tiene: " + resultado + " horarios de trabajo.");
        
        alerta.showAndWait();
         }
        
    }


    }
}