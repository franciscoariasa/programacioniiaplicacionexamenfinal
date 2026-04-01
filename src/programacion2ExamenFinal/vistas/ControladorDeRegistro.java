/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package programacion2ExamenFinal.vistas;

import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import programacion2ExamenFinal.AppPrincipal;
import programacion2ExamenFinal.clasesDeModelo.IdAutoIncremental;
import programacion2ExamenFinal.clasesDeModelo.Usuario;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeBaseDeDatos;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeUsuarios;

/**
 *
 * @author F
 */
public class ControladorDeRegistro {
    
    @FXML
    private Label lbId;
    @FXML
    private TextField tfAlias;
    @FXML
    private PasswordField pfContrasenia;
    @FXML
    private CheckBox cbEsAdmin;
    
    private Stage escenario;
    
    private Usuario usuario;
    
    private boolean okClickeado = false;
    
    private AppPrincipal aplicacion;
    
    IdAutoIncremental id = new IdAutoIncremental();
    
    ControladorDeUsuarios controladorDeUsuarios = new ControladorDeUsuarios(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());

    public void setAplicacion(AppPrincipal aplicacion){
        this.aplicacion = aplicacion;
    }
    public void setEscenario(Stage escenario){
        this.escenario = escenario;
    }
    
    public void setUsuario(Usuario usuario){
        this.usuario = usuario;
        
       lbId.setText(Integer.toString(id.idAutoIncremental()));
       
       tfAlias.setText(usuario.getUsuario());
       
       pfContrasenia.setText(usuario.getContrasenia());
       
       cbEsAdmin.setSelected(usuario.getEsAdmin());
    }
    public boolean estaClickeado(){
        return okClickeado;
    }
    private boolean esEntradaValida(){
       
         String mensajeDeError = "";
         
         if(tfAlias.getText() == null || tfAlias.getText().length() == 0){
             mensajeDeError += "alias no válido!\n";
         }
          if(pfContrasenia.getText() == null || pfContrasenia.getText().length() == 0){
              mensajeDeError += "contrasennia no válida°\n";
          }
        
        if (mensajeDeError.length() == 0) {
            return true;
        } else {
            // Muestra el mensaje de error.
            
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            
            alerta.setTitle("Inválido");
            alerta.setHeaderText("tipear bien los campos.");
            alerta.initStyle(StageStyle.UNDECORATED);
            alerta.showAndWait();
            
            return false;
        }
          
    }
    @FXML
    private void btCancelar(){
        escenario.close();
    }
    @FXML
    private void btRegistrarse(){
        
        if(esEntradaValida()){
            usuario.setId(id.idAutoIncremental());
            usuario.setUsuario(tfAlias.getText());
            usuario.setContrasenia(pfContrasenia.getText());
            usuario.setEsAdmin(cbEsAdmin.isSelected());
            
            try{
                controladorDeUsuarios.registrarse(usuario);
                
                Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
                
                alerta.setContentText("usuario registrado exitosamente");
                alerta.initStyle(StageStyle.UNDECORATED);
                alerta.showAndWait();
            } catch (SQLException ex) {
                Logger.getLogger(ControladorDeRegistro.class.getName()).log(Level.SEVERE, null, ex);
            }
            okClickeado = true;
            escenario.close();
      
        }
    }
}
