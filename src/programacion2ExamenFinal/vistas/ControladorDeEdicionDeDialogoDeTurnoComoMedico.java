/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package programacion2ExamenFinal.vistas;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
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
public class ControladorDeEdicionDeDialogoDeTurnoComoMedico {
    
    @FXML
  private Label lbCodigo;
  @FXML
  private Label lbMatricula;
  @FXML
  private Label lbDni;
  @FXML
  private TextField tfMotivo;
  @FXML
  private TextField tfFechaHora;
  
 
    private Stage escenarioDialogo;
    private Turno turno;
    private boolean okClickeado = false;
    
    private AppPrincipal aplicacion;
    
    public void setEscenarioDeDialogo(Stage escenarioDialogo) {
        this.escenarioDialogo = escenarioDialogo;
    }
    
    public void setTurno(Turno turno) {
        this.turno = turno;
        
        lbCodigo.setText(Integer.toString(turno.getCodigo()));
        lbMatricula.setText(Integer.toString(turno.getMatricula()));
        lbDni.setText(Integer.toString(turno.getDni()));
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
            
            turno.setCodigo(Integer.parseInt(lbCodigo.getText()));
            turno.setMatricula(Integer.parseInt(lbMatricula.getText()));
            turno.setDni(Integer.parseInt(lbDni.getText()));
            turno.setMotivo(tfMotivo.getText());
            turno.setFechaHora(FechaHoraUtil.parse(tfFechaHora.getText()));
         
            
       /*     //horas actuales
            LocalDateTime actualEnLocalDateTime = LocalDateTime.now();
            
            Timestamp actualEnTimestamp = Timestamp.valueOf(actualEnLocalDateTime);
            
            long horasActuales = TimeUnit.MILLISECONDS.toHours(actualEnTimestamp.getTime());
            
            //horas del turno
            LocalDateTime tiempoTurnoEnLocalDateTime = (FechaHoraUtil.parse(tfFechaHora.getText()));
            
            Timestamp tiempoTurnoEnTimestamp = Timestamp.valueOf(tiempoTurnoEnLocalDateTime);
            
            long horasTurno = TimeUnit.MILLISECONDS.toHours(tiempoTurnoEnTimestamp.getTime());
            
            long diferenciaEnHorasTurnoEnLong = horasActuales - horasTurno;
            
            int diferenciaEnHoras = Math.toIntExact(diferenciaEnHorasTurnoEnLong);
            
           //Math.toIntExact(horasActuales)
            
           // if(diferenciaEnHoras <= 72 ){
*/
            
            IAdministracionDeTurnos iMedico = new Medico();
            
            iMedico.modificarTurno(turno);
       
                
              okClickeado = true;
       
               escenarioDialogo.close();
            
            }
          /*  else{
                Alert alerta = new Alert(Alert.AlertType.ERROR);
               alerta.setContentText("no se puede modificar el turno");
               alerta.initStyle(StageStyle.UNDECORATED);
               alerta.showAndWait();
               escenarioDialogo.close();
            } */

        
        }
    
    @FXML
    private void btCancelar(){
        escenarioDialogo.close();
    }
    private boolean esEntradaValida() {
        String mensajeDeError = "";

        if(tfMotivo.getText() == null || tfMotivo.getText().length() == 0){
            mensajeDeError += "motivo no válido!\n";
        }
        if(tfFechaHora.getText() == null || tfFechaHora.getText().length() == 0){
            mensajeDeError += "fechaHora no válida!\n";
        }
        else {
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

    public void initialize() {
     
    }
    
    
}
