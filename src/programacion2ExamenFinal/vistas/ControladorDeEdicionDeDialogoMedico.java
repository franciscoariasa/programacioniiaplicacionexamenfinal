
package programacion2ExamenFinal.vistas;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import programacion2ExamenFinal.clasesDeModelo.Medico;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeBaseDeDatos;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeMedicos;


public class ControladorDeEdicionDeDialogoMedico {
    
    
      
    @FXML
    private Label lbMatricula;
    @FXML
    private TextField tfNombre;
    @FXML
    private TextField tfApellido;
    @FXML
    private TextField tfEspecialidad;
    @FXML
    private TextField tfTelefono;
    @FXML
    private TextField tfCorreo;
    
    private Stage escenarioDialogo;
    private Medico medico;
    private boolean okClickeado = false;
    
    
    
    public void setEscenarioDeDialogo(Stage escenarioDialogo) {
        this.escenarioDialogo = escenarioDialogo;
    }
    
    public void setMedico(Medico medico) {
        this.medico = medico;

        lbMatricula.setText(Integer.toString(medico.getMatricula()));
        tfNombre.setText(medico.getNombre());
        tfApellido.setText(medico.getApellido());
        tfEspecialidad.setText(medico.getEspecialidad());
        tfTelefono.setText(Long.toString(medico.getTelefono()));
        tfCorreo.setText(medico.getCorreo());
    
    }
    
    public boolean estaClickeado() {
        return okClickeado;
    }
    @FXML
    private void btOk(){
        
        if(esEntradaValida()){
        
            ControladorDeMedicos controladorDeMedicos = new ControladorDeMedicos(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
            
            
            medico.setMatricula(Integer.parseInt(lbMatricula.getText()));
            medico.setNombre(tfNombre.getText());
            medico.setApellido(tfApellido.getText());
            medico.setEspecialidad(tfEspecialidad.getText());
            medico.setTelefono(Long.parseLong(tfTelefono.getText()));
            medico.setCorreo(tfCorreo.getText());
            
             controladorDeMedicos.actualizar(medico);
             
        
        okClickeado = true;
        
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setContentText("información modificada exitosamente");
        alerta.initStyle(StageStyle.UNDECORATED);
        alerta.showAndWait();
        escenarioDialogo.close();
        
        }
    }
    @FXML
    private void btCancelar(){
        escenarioDialogo.close();
    }
    private boolean esEntradaValida() {
        String mensajeDeError = "";

        if(tfNombre.getText() == null || tfNombre.getText().length() == 0){
            mensajeDeError += "nombre no válido!\n";
        }
       /* else{
            //try to parse the id into an int
            try{
                Integer.parseInt(campoId.getText());
            }catch(NumberFormatException e){
                mensajeDeError += "id no válido (debe ser un Integer)!\n";
            }
        } */
        if (tfApellido.getText() == null || tfApellido.getText().length() == 0) {
            mensajeDeError += "apellido no válido!\n"; 
        }
        if (tfEspecialidad.getText() == null || tfEspecialidad.getText().length() == 0) {
            mensajeDeError += "especialidad no válida!\n"; 
        }
        if (tfTelefono.getText() == null || tfTelefono.getText().length() == 0) {
            mensajeDeError += "dirección no válida!\n"; 
        }else{
            //try to parse the id into an int
            try{
                Long.parseLong(tfTelefono.getText());
            }catch(NumberFormatException e){
                mensajeDeError += "teléfono no válido (debe ser un Long)!\n";
            }
        }
        if (tfCorreo.getText() == null || tfCorreo.getText().length() == 0) {
            mensajeDeError += "correo no válido!\n"; 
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
 
    
    
    
    
    
    
    
    
    
    
}
