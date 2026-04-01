/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package programacion2ExamenFinal.vistas;

import impl.org.controlsfx.i18n.Localization;
import java.util.Locale;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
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
public class ControladorDeVistasAbmPacientes {
    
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
    
   
    
    public ControladorDeVistasAbmPacientes(){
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

    }
    public void setApp(AppPrincipal aplicacion){
        this.aplicacion = aplicacion;
        
        tbPacientes.setItems(aplicacion.getDatosDePacientes());
    }
        
    
    
    
    
    //Alta-baja-modificacion de medicos
    @FXML
    private void btAgregar(){
         Paciente paciente = new Paciente();
    boolean okClickeado = aplicacion.mostrarNuevoDialogoDePaciente(paciente);
    if (okClickeado) {
        aplicacion.getDatosDePacientes().add(paciente);
        aplicacion.refrescarPacientes();
  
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
       
       Paciente pacienteSeleccionado = tbPacientes.getSelectionModel().getSelectedItem();
    if (pacienteSeleccionado != null) {
        boolean okClickeado = aplicacion.mostrarDialogoDeEdicionDePaciente(pacienteSeleccionado);
        if (okClickeado) {
            mostrarPacientes(pacienteSeleccionado);
            aplicacion.refrescarPacientes();
        }

    } else {
        // Nothing selected.
        
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        
        alerta.setTitle("no seleccionado");
        alerta.setHeaderText("no se selecciono paciente para cambiar sus datos.");
        alerta.setContentText("por favor, selecciona un paciente para cambiarle los datos.");
        alerta.initStyle(StageStyle.UTILITY);
        alerta.showAndWait();
    }
}
      
      
    
    @FXML
    private void btEliminar(){
         int selectedIndex = tbPacientes.getSelectionModel().getSelectedIndex();
    
    if(selectedIndex >= 0){

   ControladorDePacientes controladorDePacientes = new ControladorDePacientes(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
   
    controladorDePacientes.eliminar(Integer.parseInt(lbDni.getText()));

    tbPacientes.getItems().remove(selectedIndex);
    
    Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
    alerta.setTitle("Eliminando");
    alerta.setHeaderText("paciente eliminado con éxito");
    alerta.showAndWait();
    aplicacion.refrescarPacientes();
    }else {
  
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        
        alerta.setTitle("no seleccionada.");
        alerta.setHeaderText("no se seleccionó un paciente");
        alerta.setContentText("por favor selecciona un paciente de la tabla");
        alerta.showAndWait();
        
                    
        }
    }

    @FXML
    private void btVolver(){
        aplicacion.menuDeAdministrador();
    }

}
