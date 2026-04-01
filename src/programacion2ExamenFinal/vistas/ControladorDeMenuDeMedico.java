
package programacion2ExamenFinal.vistas;

import javafx.fxml.FXML;
 //import javafx.stage.Stage;
import programacion2ExamenFinal.AppPrincipal;

public class ControladorDeMenuDeMedico {
    
    private AppPrincipal aplicacion;
    
  //  private Stage ventana;
    
    public void setAplicacion(AppPrincipal aplicacion){
        this.aplicacion = aplicacion;
    }
  /*  public void setVentana(Stage escenario){
        this.ventana = escenario;
    }  */
    @FXML
    private void btCerrarSesion(){
        aplicacion.inicio();
    }
    @FXML
    private void btConsultarMedicos(){
        
        aplicacion.consultaDeMedicosComoMedico();
    }
    @FXML
    private void btConsultarPacientes(){
        aplicacion.consultaDePacientesComoMedico();
    }
    @FXML
    private void btConsultarTurnos(){
        aplicacion.consultaDeTurnosComoMedico();
    }
    @FXML
    private void btBajaModificacionturnos(){
        
        aplicacion.inicializarPlantillaBajaModificacionComoMedico();
        aplicacion.mostrarVistaTurnosParaMedico();
    }
}
