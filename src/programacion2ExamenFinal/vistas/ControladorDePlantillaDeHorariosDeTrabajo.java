
package programacion2ExamenFinal.vistas;

import java.io.File;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.stage.FileChooser;
import javafx.stage.StageStyle;
import programacion2ExamenFinal.AppPrincipal;
import programacion2ExamenFinal.clasesDeModelo.Persona;
import programacion2ExamenFinal.clasesDeReporte.DisplayReporteDeHorarios;

/**
 *
 * @author F
 */
public class ControladorDePlantillaDeHorariosDeTrabajo {
    
        
      private AppPrincipal aplicacionPrincipal;

    private List<Persona> personas;
    
     ControladorDeVistasAbmHorarios controladorDeHorarios = new ControladorDeVistasAbmHorarios();
     
    
    public void setAplicacion(AppPrincipal aplicacion){
        this.aplicacionPrincipal = aplicacion;
    }
    
     @FXML
    private void btNuevo(){
        aplicacionPrincipal.getDatosDeHorariosDeTrabajo().clear();
        aplicacionPrincipal.setRutaDeArchivoDeHorarios(null);
        
    }
    @FXML
    private void btGuardarComo(){
           FileChooser archivoEscogedor = new FileChooser();
       

        // Set extension filter
        FileChooser.ExtensionFilter filtroDeExtension = new FileChooser.ExtensionFilter(
                "XML files (*.xml)", "*.xml");
        archivoEscogedor.getExtensionFilters().add(filtroDeExtension);

        // Show save file dialog
        File archivo = archivoEscogedor.showSaveDialog(aplicacionPrincipal.getEscenaPrincipal());

        if (archivo != null) {
            // Make sure it has the correct extension
            if (!archivo.getPath().endsWith(".xml")) {
                archivo = new File(archivo.getPath() + ".xml");
            }

            aplicacionPrincipal.guardarDatosHorariosEnArchivo(archivo);
          Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
            alerta.initOwner(aplicacionPrincipal.getEscenaPrincipal());
            alerta.setTitle("Guardado");
            alerta.setHeaderText("archivo guardado con éxito.");
            alerta.setContentText("ruta del archivo: " + archivo.getPath());
            alerta.initStyle(StageStyle.UNDECORATED);
            alerta.showAndWait();
           
        }
    }
    @FXML
    private void btGuardar(){
         File archivoDeHorarios = aplicacionPrincipal.getRutaDeArchivoDeHorarios();
        if (archivoDeHorarios != null) {

            aplicacionPrincipal.guardarDatosHorariosEnArchivo(archivoDeHorarios);
              
             Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.initOwner(aplicacionPrincipal.getEscenaPrincipal());
            alerta.setTitle("Guardado");
            alerta.setHeaderText("archivo guardado con éxito.");
            alerta.setContentText("ruta del archivo: " + archivoDeHorarios);
            alerta.initStyle(StageStyle.UNDECORATED);
            alerta.showAndWait();
           
        } else {
            btGuardarComo();
        }
        
    }
    @FXML
    private void btAbrir(){
         FileChooser archivoEscogedor = new FileChooser();

        // Set extension filter
        FileChooser.ExtensionFilter filtroDeExtension = new FileChooser.ExtensionFilter(
                "XML files (*.xml)", "*.xml");
        archivoEscogedor.getExtensionFilters().add(filtroDeExtension);

        // Show save file dialog
        File archivo = archivoEscogedor.showOpenDialog(aplicacionPrincipal.getEscenaPrincipal());
       
        

        if (archivo != null) {
            aplicacionPrincipal.cargarDatosHorariosDesdeArchivo(archivo);
            Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
            alerta.setTitle("Cargado");
            alerta.setHeaderText("archivo cargado exitosamente");
            alerta.setContentText("ruta del archivo: " + archivo.getPath());
            alerta.initStyle(StageStyle.UNDECORATED);
            alerta.showAndWait();
        }
    }

    @FXML
    private void btGestionarReporte(){
        
        DisplayReporteDeHorarios displayHorarios = new DisplayReporteDeHorarios();

        displayHorarios.mostrarHorariosDeTrabajo();
    }
    @FXML
    private void btPresentarse(){
        
         personas = aplicacionPrincipal.getPersonas();
         
         for(Persona p:this.personas){
             p.presentarse();
         }
    
    }
    @FXML
    private void btTrabajar(){
        
            personas = aplicacionPrincipal.getPersonas();
            
            for(Persona k:this.personas){
                k.trabajar();
            }
     
    }
}
