
package programacion2ExamenFinal.vistas;

import impl.org.controlsfx.i18n.Localization;
import java.time.LocalTime;
import java.util.Locale;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import programacion2ExamenFinal.AppPrincipal;
import programacion2ExamenFinal.clasesDeModelo.HorarioDeTrabajo;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeBaseDeDatos;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeHorariosDeTrabajo;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeMedicos;
import programacion2ExamenFinal.utils.HoraUtilBaseDeDatos;



public class ControladorDeVistasAbmHorarios{
    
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
    

    private AppPrincipal aplicacionPrincipal;
    
    ControladorDeMedicos controladorDeMedicos = new ControladorDeMedicos(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
    

   
   ControladorDeHorariosDeTrabajo controladorDeHorarios = new ControladorDeHorariosDeTrabajo(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());

   HorarioDeTrabajo horario = new HorarioDeTrabajo();
   
   ObservableList<HorarioDeTrabajo> horarios = FXCollections.observableArrayList();
   
   ObservableList<HorarioDeTrabajo> datosDeHorarios = FXCollections.observableArrayList();

   private int matricula;

      public void setApp(AppPrincipal aplicacion){
            
        this.aplicacionPrincipal = aplicacion;
        
    //   tbHorarios.setItems(aplicacionPrincipal.getDatosDeHorariosDeTrabajo());

 
    }

    
       @FXML
    private void refrescarHorarios(int matricula){
        horarios.clear();
      
        controladorDeMedicos = new ControladorDeMedicos(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
        datosDeHorarios = controladorDeMedicos.buscarHorariosPorMatricula(matricula);
        
        horarios.setAll(datosDeHorarios);
        tbHorarios.setItems(horarios);
        
      // horarios.setAll(datosDeHorarios);
       
      // tbHorarios.setItems(horarios);
   
       // horarios.addAll(controladorDeMedicos.buscarHorariosPorMatricula(matricula));
        
        //tbHorarios.setItems(horarios);
    } 


        public ControladorDeVistasAbmHorarios(){
             Localization.setLocale(new Locale("en","ES"));  
        }
     
       //Alta-baja-modificacion de medicos
    @FXML
    private void btAgregar(){

    boolean okClickeado = aplicacionPrincipal.mostrarNuevoDialogoDeHorarios();
    if (okClickeado) {
      //  aplicacionPrincipal.getDatosDeHorariosDeTrabajo().add(horario);
      controladorDeMedicos.buscarHorariosPorMatricula(Integer.parseInt(lbMatricula.getText())).add(horario);
       // aplicacionPrincipal.refrescarHorarios();
      
       
       refrescarHorarios(Integer.parseInt(lbMatricula.getText()));
    }
    }
    public void mostrarHorariosPorMedico(ObservableList<HorarioDeTrabajo> horarios){
        
        this.horarios = horarios;
        
      //  tbcMatricula.setCellValueFactory(cellData -> cellData.getValue().matriculaProperty().asObject());
        tbcDiaTrabajo.setCellValueFactory(cellData -> cellData.getValue().diaDeTrabajoProperty());
        tbcHoraEntrada.setCellValueFactory(cellData -> cellData.getValue().horaDeEntradaProperty());
        tbcHoraSalida.setCellValueFactory(cellData -> cellData.getValue().horaDeSalidaProperty());
        
        
         mostrarHorarios(null);
         
         tbHorarios.getSelectionModel().selectedItemProperty().addListener(
             (observable, oldValue, newValue) -> mostrarHorarios(newValue));
    
          tbHorarios.setItems(horarios);


        
    }
    @FXML
    private void btModificar(){
   /*
     //Si pongo 0 en el get, .get(0) voy a seleccionar el registro, es decir, toma el indice, el 0 en este caso vendría síendo el primer campo, o mas bien, el identificador del registro.
     TablePosition posicion = tbHorarios.getSelectionModel().getSelectedCells().get(0);
        
        
         int registro = posicion.getRow();
         
         //Aqui cuando dice getColumns().get() el numero que ponga dentro del .get() va a hacer referencia a la columna seleccionada, es decir, selecciono el campo dererminado de la columna determinada, si pongo 1 en el .get(), es decir, .get(1), selecciono la segunda columna. Y si es .get(0) selecciono la primer columna.
    //     Object valorCelda =tbMedicos.getColumns().get(1).getCellObservableValue(registro).getValue();
         
        Object valorCelda = tbHorarios.getColumns().get(0).getCellObservableValue(registro).getValue();
         String valorCadena = valorCelda.toString();

        
       int valorMatricula = Integer.parseInt(valorCadena);

      //  System.out.println("valor de matricula: " + valorMatricula);
      
      
   //HorarioDeTrabajo horario = new HorarioDeTrabajo();
   
       //     horario.setMatricula(valorMatricula);
       */
      
       HorarioDeTrabajo horarioSeleccionado = tbHorarios.getSelectionModel().getSelectedItem();

       
      
       
     if(horarioSeleccionado != null){
         boolean okClickeado =  aplicacionPrincipal.mostrarDialogoDeEdicionHorarios(horarioSeleccionado); 
         
         if(okClickeado){
            
             mostrarHorarios(horarioSeleccionado);
           //   aplicacionPrincipal.refrescarHorarios();
           refrescarHorarios(horarioSeleccionado.getMatricula());
         }
         
     }
     else{
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        
        alerta.setTitle("no seleccionada.");
        alerta.setHeaderText("no se seleccionó un horario");
        alerta.setContentText("por favor selecciona un horario");
        alerta.showAndWait();
        
         
     }
       
    } 
    
    @FXML
    private void btEliminar(){
         int selectedIndex = tbHorarios.getSelectionModel().getSelectedIndex();
    
    if(selectedIndex >= 0){
        
       controladorDeHorarios = new ControladorDeHorariosDeTrabajo(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
    
      //Aqui cuando dice getColumns().get() el numero que ponga dentro del .get() va a hacer referencia a la columna seleccionada, es decir, selecciono el campo dererminado de la columna determinada, si pongo 1 en el .get(), es decir, .get(1), selecciono la segunda columna. Y si es .get(0) selecciono la primer columna.
    //     Object valorCelda =tbMedicos.getColumns().get(1).getCellObservableValue(registro).getValue();
   /*    TablePosition posicion = tbHorarios.getSelectionModel().getSelectedCells().get(0);
        
        int registro = posicion.getRow();

       /* Object valorCeldaMatricula = tbHorarios.getColumns().get(0).getCellObservableValue(registro).getValue();
         String valorCadenaMatricula = valorCeldaMatricula.toString();
         
         int matricula = Integer.parseInt(valorCadenaMatricula);
*/
   
        matricula = Integer.parseInt(lbMatricula.getText());
     
        String diaDeTrabajo = lbDiaTrabajo.getText();
        
        LocalTime horaDeEntrada = HoraUtilBaseDeDatos.parse(lbHoraEntrada.getText());


     //Si pongo 0 en el get, .get(0) voy a seleccionar el registro, es decir, toma el indice, el 0 en este caso vendría síendo el primer campo, o mas bien, el identificador del registro.
     //El .get(0) hace referencia a una convención de java.
   
        // Object valorCeldaDias = tbHorarios.getColumns().get(1).getCellObservableValue(registro).getValue();
        // String valorCadenaDias = valorCeldaDias.toString();
      
     //Si pongo 0 en el get, .get(0) voy a seleccionar el registro, es decir, toma el indice, el 0 en este caso vendría síendo el primer campo, o mas bien, el identificador del registro.
     //El .get(0) hace referencia a una convención de java.
  
         //Aqui cuando dice getColumns().get() el numero que ponga dentro del .get() va a hacer referencia a la columna seleccionada, es decir, selecciono el campo dererminado de la columna determinada, si pongo 1 en el .get(), es decir, .get(1), selecciono la segunda columna. Y si es .get(0) selecciono la primer columna.
    //     Object valorCelda =tbMedicos.getColumns().get(1).getCellObservableValue(registro).getValue();
         
       //Object valorCeldaHorarios = tbHorarios.getColumns().get(2).getCellObservableValue(registro).getValue();
       //  String valorCadenaHorarios = valorCeldaHorarios.toString();

       //  LocalTime horaEntrada = LocalTime.parse(valorCadenaHorarios);
       
   controladorDeHorarios.eliminar(matricula,diaDeTrabajo, horaDeEntrada);
 
    tbHorarios.getItems().remove(selectedIndex);

    Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
    alerta.setTitle("Eliminando");
    alerta.setHeaderText("horario eliminado con éxito");
    alerta.showAndWait();
    //aplicacionPrincipal.refrescarHorarios();
    refrescarHorarios(matricula);
    }else {
  
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        
        alerta.setTitle("no seleccionada.");
        alerta.setHeaderText("no se seleccionó un horario");
        alerta.setContentText("por favor selecciona un horario");
        alerta.showAndWait();
        
                    
        }
    }

    @FXML
    private void btVolver(){
        aplicacionPrincipal.inicializarPlantillaAbmMedico();
        aplicacionPrincipal.mostrarVistaMedicos();
    }
    
    
     private void mostrarHorarios(HorarioDeTrabajo horario) {
      
    if (horario != null) {
        // Fill the labels with info from the person object.
      //  lbMatricula.setText(Integer.toString(horario.getMatricula()));
        lbDiaTrabajo.setText(horario.getDiaDeTrabajo());
        lbHoraEntrada.setText(HoraUtilBaseDeDatos.format(horario.getHoraDeEntrada()));
        lbHoraSalida.setText(HoraUtilBaseDeDatos.format(horario.getHoraDeSalida()));
        
    } else {
        // Person is null, remove all the text.
      //  lbMatricula.setText("");
        lbDiaTrabajo.setText("");
        lbHoraEntrada.setText("");
        lbHoraSalida.setText("");
    }
    }
     public void mostrarMatricula(int matricula){
         
         this.matricula = matricula;
         
         lbMatricula.setText(Integer.toString(matricula));
     }
     

    @FXML
    public void initialize() {
    
      /*
            tbcMatricula.setCellValueFactory(cellData -> cellData.getValue().matriculaProperty().asObject());
            tbcDiaTrabajo.setCellValueFactory(cellData -> cellData.getValue().diaDeTrabajoProperty());
            tbcHoraEntrada.setCellValueFactory(cellData -> cellData.getValue().horaDeEntradaProperty());
            tbcHoraSalida.setCellValueFactory(cellData -> cellData.getValue().horaDeSalidaProperty());
            
            //limpia los detalles personales
        mostrarHorarios(null);
        
       
        // Listen for selection changes and show the person details when changed.
    
     tbHorarios.getSelectionModel().selectedItemProperty().addListener(
             (observable, oldValue, newValue) -> mostrarHorarios(newValue));

    } */
      mostrarHorariosPorMedico(horarios);
    
    }

}
