/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package programacion2ExamenFinal.vistas;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
 //import javafx.stage.Stage;
import programacion2ExamenFinal.AppPrincipal;

/**
 *
 * @author F
 */
public class ControladorDeMenuDeAdministrador {
    
    @FXML
    private Label lbNota;
    
    private AppPrincipal aplicacion;
    
   // private Stage ventana;
    
    public void setAplicacion(AppPrincipal aplicacion){
        this.aplicacion = aplicacion;
        
        initialize();
    }
    /*public void setVentana(Stage ventana){
        this.ventana = ventana;
    } */
    @FXML
    private void btCerrarSesion(){
        aplicacion.inicio();

    }
    @FXML
    private void btAbmMedico(){
        aplicacion.inicializarPlantillaAbmMedico();
        aplicacion.mostrarVistaMedicos();
    }
    @FXML
    private void btAbmPaciente(){
        aplicacion.inicializarPlantillaAbmPaciente();
        aplicacion.mostrarVistaPacientes();
    }
    @FXML
    private void btAbmTurno(){
        
        aplicacion.inicializarPlantillaAbmTurno();
        aplicacion.mostrarVistaTurnos();
    }
    @FXML
    private void btConsultaMedico(){
        
     aplicacion.consultaDeMedicosComoAdministrador();
    }
    @FXML
    private void btConsultaPaciente(){
        aplicacion.consultaDePacientesComoAdministrador();
    }
    @FXML
    private void btConsultaTurno(){
        aplicacion.consultaDeTurnosComoAdministrador();
    }
   
     @FXML
    private void initialize(){
     
        lbNota.setText("Nota: hay otras acciones no mencionadas " + " \n " +" como por ejemplo " + " \n" + " ver presentaciones y formas de trabajar");
    }
    
    
    
}
