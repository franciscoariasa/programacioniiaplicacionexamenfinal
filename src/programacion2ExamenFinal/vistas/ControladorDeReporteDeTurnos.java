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
import javafx.scene.control.TextField;
import javafx.stage.StageStyle;
import programacion2ExamenFinal.AppPrincipal;
import programacion2ExamenFinal.clasesDeReporte.DisplayReporteDeTurnos;
import programacion2ExamenFinal.utils.FechaHoraUtil;
import programacion2ExamenFinal.utils.FechaHoraUtilBaseDeDatos;

/**
 *
 * @author F
 */
public class ControladorDeReporteDeTurnos {
    
    
    @FXML
    private TextField tfDesde;
    @FXML
    private TextField tfHasta;
    
    private AppPrincipal aplicacionPrincipal;
    
    public void setAplicacion(AppPrincipal aplicacion){
        this.aplicacionPrincipal = aplicacion;
    }
    @FXML
    private void btCancelar(){
        aplicacionPrincipal.inicializarPlantillaAbmTurno();
        aplicacionPrincipal.mostrarVistaTurnos();
    }
    @FXML
    private void btGenerarReporte(){
        LocalDateTime desde = FechaHoraUtil.parse(tfDesde.getText());
        LocalDateTime hasta = FechaHoraUtil.parse(tfHasta.getText());
        
        tfDesde.setText(String.valueOf(desde));
        
        tfHasta.setText(String.valueOf(hasta));
  
        
        DisplayReporteDeTurnos displayTurnos = new DisplayReporteDeTurnos();
        
        if(desde == null && hasta == null){
             
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            
            alerta.initStyle(StageStyle.UNDECORATED);
            
            alerta.setContentText("datos nulos");
            
            alerta.showAndWait();
        }
        else if(desde == null || hasta == null){
            
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            
            alerta.initStyle(StageStyle.UNDECORATED);
            
            alerta.setContentText("datos nulos");
            
            alerta.showAndWait();
        }
        else{
            displayTurnos.mostrarTurnos(desde, hasta);
        }
     
    }
    
}
