
package programacion2ExamenFinal.vistas;


import impl.org.controlsfx.i18n.Localization;
import java.util.Locale;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TablePosition;
import javafx.scene.control.TableView;
import javafx.stage.StageStyle;
import programacion2ExamenFinal.AppPrincipal;
import programacion2ExamenFinal.clasesDeModelo.Medico;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeBaseDeDatos;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeMedicos;

public class ControladorDeVistasAbmDeMedicos {
    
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
    
    private AppPrincipal aplicacion;
    
   
    
    public ControladorDeVistasAbmDeMedicos(){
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

    }
    public void setApp(AppPrincipal aplicacion){
        this.aplicacion = aplicacion;
        
        tbMedicos.setItems(aplicacion.getDatosDeMedicos());
    }
        
    
    
    
    
    //Alta-baja-modificacion de medicos
    @FXML
    private void btAgregar(){
         Medico medico = new Medico();
    boolean okClickeado = aplicacion.mostrarNuevoDialogoDeMedico(medico);
    if (okClickeado) {
        aplicacion.getDatosDeMedicos().add(medico);
        aplicacion.refrescarMedicos();
    }
    }
    @FXML
    private void btModificar(){
   /*  
     //Si pongo 0 en el get, .get(0) voy a seleccionar el registro, es decir, toma el indice, el 0 en este caso vendría síendo el primer campo, o mas bien, el identificador del registro.
     TablePosition posicion = tbMedicos.getSelectionModel().getSelectedCells().get(0);
        
        
         int registro = posicion.getRow();
         
         //Aqui cuando dice getColumns().get() el numero que ponga dentro del .get() va a hacer referencia a la columna seleccionada, es decir, selecciono el campo dererminado de la columna determinada, si pongo 1 en el .get(), es decir, .get(1), selecciono la segunda columna. Y si es .get(0) selecciono la primer columna.
    //     Object valorCelda =tbMedicos.getColumns().get(1).getCellObservableValue(registro).getValue();
         
        Object valorCelda = tbMedicos.getColumns().get(0).getCellObservableValue(registro).getValue();
         String valorCadena = valorCelda.toString();

        
       int valorMatricula = Integer.parseInt(valorCadena);
        
      //  System.out.println("valor de matricula: " + valorMatricula);
      
      */
   //HorarioDeTrabajo horario = new HorarioDeTrabajo();
   
       //     horario.setMatricula(valorMatricula);
       Medico medicoSeleccionado = tbMedicos.getSelectionModel().getSelectedItem();
    if (medicoSeleccionado != null) {
        boolean okClickeado = aplicacion.mostrarDialogoDeEdicionDeMedico(medicoSeleccionado);
        if (okClickeado) {
            mostrarMedicos(medicoSeleccionado);
            aplicacion.refrescarMedicos();
        }

    } else {
        // Nothing selected.
        
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        
        alerta.setTitle("no seleccionado");
        alerta.setHeaderText("no se selecciono medico para cambiar sus datos.");
        alerta.setContentText("por favor, selecciona un medico para cambiarle los datos.");
        alerta.initStyle(StageStyle.UTILITY);
        alerta.showAndWait();
    }
}
      
      
    
    @FXML
    private void btEliminar(){
         int selectedIndex = tbMedicos.getSelectionModel().getSelectedIndex();
    
    if(selectedIndex >= 0){
  
   ControladorDeMedicos controladorDeMedicos = new ControladorDeMedicos(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());

   controladorDeMedicos.eliminar(Integer.parseInt(lbMatricula.getText()));
    tbMedicos.getItems().remove(selectedIndex);
    
    Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
    alerta.setTitle("Eliminando");
    alerta.setHeaderText("medico eliminado con éxito");
    alerta.showAndWait();
    aplicacion.refrescarMedicos();
    }else {
  
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        
        alerta.setTitle("no seleccionada.");
        alerta.setHeaderText("no se seleccionó un medico");
        alerta.setContentText("por favor selecciona un medico de la tabla");
        alerta.showAndWait();
        
                    
        }
    }
    @FXML
    private void btHorarios(){
        
   
            int selectedIndex = tbMedicos.getSelectionModel().getSelectedIndex();
            
            if(selectedIndex >= 0){
                
       ControladorDeMedicos controladorDeMedicos = new ControladorDeMedicos(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
                
       TablePosition posicion = tbMedicos.getSelectionModel().getSelectedCells().get(0);
        
        
         int registro = posicion.getRow();
         
         //Aqui cuando dice getColumns().get() el numero que ponga dentro del .get() va a hacer referencia a la columna seleccionada, es decir, selecciono el campo dererminado de la columna determinada, si pongo 1 en el .get(), es decir, .get(1), selecciono la segunda columna. Y si es .get(0) selecciono la primer columna.
    //     Object valorCelda =tbMedicos.getColumns().get(1).getCellObservableValue(registro).getValue();
         
        Object valorCelda = tbMedicos.getColumns().get(0).getCellObservableValue(registro).getValue();
         String valorCadena = valorCelda.toString();

        
       int valorMatricula = Integer.parseInt(valorCadena);
   
                
           aplicacion.inicializarPlantillaAbmHorarios();
           aplicacion.mostrarVistaHorarios(controladorDeMedicos.buscarHorariosPorMatricula(valorMatricula),valorMatricula);
           
           
            }
            else{
               Alert alerta = new Alert(Alert.AlertType.ERROR);
               alerta.setTitle("error");
               alerta.setHeaderText("no se seleccionó medico para ver sus horarios");
               alerta.setContentText("por favor, selecciona un médico para ver sus horarios");
               alerta.showAndWait();
            }
     
      }
   
     
    

    @FXML
    private void btVolver(){
        aplicacion.menuDeAdministrador();
    }

}
