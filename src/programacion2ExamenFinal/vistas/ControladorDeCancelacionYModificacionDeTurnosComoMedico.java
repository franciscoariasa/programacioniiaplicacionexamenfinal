/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package programacion2ExamenFinal.vistas;

import impl.org.controlsfx.i18n.Localization;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TablePosition;
import javafx.scene.control.TableView;
import javafx.stage.StageStyle;
import programacion2ExamenFinal.AppPrincipal;
import programacion2ExamenFinal.clasesDeModelo.Medico;
import programacion2ExamenFinal.clasesDeModelo.Turno;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeBaseDeDatos;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeTurnos;
import programacion2ExamenFinal.utils.FechaHoraUtil;
import programacion2ExamenFinal.clasesDeModelo.IAdministracionDeTurnos;

/**
 *
 * @author F
 */
public class ControladorDeCancelacionYModificacionDeTurnosComoMedico {
    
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

    private AppPrincipal aplicacion;    
    
    private ControladorDeTurnos controladorDeTurnos;
    
        public ControladorDeCancelacionYModificacionDeTurnosComoMedico(){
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
     
   
        tbcCodigo.setCellValueFactory(cellData -> cellData.getValue().codigoProperty().asObject());
        tbcMatricula.setCellValueFactory(cellData -> cellData.getValue().matriculaProperty().asObject());
        tbcDni.setCellValueFactory(cellData -> cellData.getValue().dniProperty().asObject());
        tbcEspecialidad.setCellValueFactory(cellData -> cellData.getValue().especialidadMedicoProperty());
       
        
      //limpia los detalles personales
        mostrarTurnos(null);
        
       
        // Listen for selection changes and show the person details when changed.
    
     tbTurnos.getSelectionModel().selectedItemProperty().addListener(
             (observable, oldValue, newValue) -> mostrarTurnos(newValue));

    }
    public void setApp(AppPrincipal aplicacion){
        this.aplicacion = aplicacion;
        
        tbTurnos.setItems(aplicacion.getDatosDeTurnos());
    }
        
    
    
    
    
    //Baja-modificacion de medicos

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
       
       Turno turnoSeleccionado = tbTurnos.getSelectionModel().getSelectedItem();
       
       
       if(turnoSeleccionado != null){
           boolean okClickeado = aplicacion.mostrarDialogoDeEdicionDeTurnoComoMedico(turnoSeleccionado);
           if(okClickeado){
               mostrarTurnos(turnoSeleccionado);
               aplicacion.refrescarTurnos();
           }
       }   else {
        // Nothing selected.
        
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        
        alerta.setTitle("no seleccionado");
        alerta.setHeaderText("no se selecciono turno para cambiar sus datos.");
        alerta.setContentText("por favor, selecciona un turno para cambiarle los datos.");
        alerta.initStyle(StageStyle.UTILITY);
        alerta.showAndWait();
    }
}
      
      
    
    @FXML
    private void btEliminar(){
        
        int selectedIndex = tbTurnos.getSelectionModel().getSelectedIndex();
        
        if(selectedIndex >= 0){
            
            controladorDeTurnos = new ControladorDeTurnos(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
            
            TablePosition posicion = tbTurnos.getSelectionModel().getSelectedCells().get(0);
            
            int registro = posicion.getRow();
            
            //Codigo 0
            Object valorCeldaCodigo = tbTurnos.getColumns().get(0).getCellObservableValue(registro).getValue();
            
            String valorCadenaCodigo = valorCeldaCodigo.toString();
            
            int codigo = Integer.parseInt(valorCadenaCodigo);
            
            
            //matricula 1
            
            Object valorCeldaMatricula = tbTurnos.getColumns().get(1).getCellObservableValue(registro).getValue();
            
            String valorCadenaMatricula = valorCeldaMatricula.toString();
            
            int matricula = Integer.parseInt(valorCadenaMatricula);
            
            //dni 2
            
            Object valorCeldaDni = tbTurnos.getColumns().get(2).getCellObservableValue(registro).getValue();
            
            String valorCadenaDni = valorCeldaDni.toString();
            
            int dni = Integer.parseInt(valorCadenaDni);
            
         /*   //horas actuales
            LocalDateTime actualEnLocalDateTime = LocalDateTime.now();
            
            Timestamp actualEnTimestamp = Timestamp.valueOf(actualEnLocalDateTime);
            
            long horasActuales = TimeUnit.MILLISECONDS.toHours(actualEnTimestamp.getTime());
            
            //horas del turno
            LocalDateTime tiempoTurnoEnLocalDateTime = (FechaHoraUtil.parse(lbFechaHora.getText()));
            
            Timestamp tiempoTurnoEnTimestamp = Timestamp.valueOf(tiempoTurnoEnLocalDateTime);
            
            long horasTurno = TimeUnit.MILLISECONDS.toHours(tiempoTurnoEnTimestamp.getTime());
            
            long diferenciaEnHorasTurnoEnLong = horasActuales - horasTurno;
            
            int diferenciaEnHoras = Math.toIntExact(diferenciaEnHorasTurnoEnLong);
            
           //Math.toIntExact(horasActuales)
            
            if(diferenciaEnHoras <= 72){ */
   
            IAdministracionDeTurnos iMedico = new Medico();
            
            iMedico.cancelarTurno(codigo, matricula, dni);
                
           //  controladorDeTurnos.eliminar(codigo, matricula, dni);
            
            tbTurnos.getItems().remove(selectedIndex);
                
              aplicacion.refrescarTurnos();
            
            }
            else{
                Alert alerta = new Alert(Alert.AlertType.ERROR);
               alerta.setTitle("Error");
               alerta.setHeaderText("no se ha seleccionado turno");
               alerta.setContentText("por favor, selecciona un turno");
               
               alerta.showAndWait();
            }
            
          
            
        }

  
    
  
    @FXML
    private void btVolver(){
        aplicacion.menuDeMedico();
    }

    
}
