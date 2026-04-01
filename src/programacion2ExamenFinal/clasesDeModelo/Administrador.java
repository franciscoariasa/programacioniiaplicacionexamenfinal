/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package programacion2ExamenFinal.clasesDeModelo;

import javafx.scene.control.Alert;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeBaseDeDatos;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeTurnos;


public class Administrador extends Persona implements IAdministracionDeTurnos{


 
    @Override
    public void trabajar() {
       
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        
        alerta.setHeaderText("Administrador");
        alerta.setContentText("trabajo en horario de comercio de 9:00 hs-13:00 hs y de 16:00 hs- 21:00 hs de lunes a viernes");
        alerta.showAndWait();
    }

    @Override
    public void presentarse() {
       
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        
        alerta.setHeaderText("Administrador");
        alerta.setContentText("Soy el administrador del sistema");
        
        alerta.showAndWait();
    }

    @Override
    public boolean modificarTurno(Turno turno) {
  
        ControladorDeTurnos controladorDeTurnos = new ControladorDeTurnos(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
        
        if(controladorDeTurnos.actualizar(turno)){
            
            Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
            alerta.setTitle("Administrador");
            alerta.setHeaderText("el turno ha sido modificado por el administrador");
             alerta.showAndWait();
            return true;
        }
        return false;
    }

    @Override
    public boolean cancelarTurno(int codigo, int matricula, int dni) {
    
        ControladorDeTurnos controladorDeTurnos = new ControladorDeTurnos(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
        
        if(controladorDeTurnos.eliminar(codigo, matricula,dni)){
            
             Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
              alerta.setTitle("Eliminando");
              alerta.setHeaderText("turno cancelado por el administrador");
              alerta.showAndWait();
            return true;
        }
        return false;
    }
    
    
    
    
    
}
