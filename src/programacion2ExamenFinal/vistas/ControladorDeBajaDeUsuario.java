/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package programacion2ExamenFinal.vistas;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import programacion2ExamenFinal.AppPrincipal;
import programacion2ExamenFinal.clasesDeModelo.Usuario;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeBaseDeDatos;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeUsuarios;


public class ControladorDeBajaDeUsuario {
    
     
    @FXML
    private TextField tfId;
    
    @FXML
    private PasswordField pfContrasenia;
    
    private AppPrincipal aplicacion;

    private Stage escenario;
    
    private Usuario usuario;
    
    private boolean okClickeado = false;
    
    ControladorDeUsuarios controladorDeUsuarios = new ControladorDeUsuarios(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
    
      public void setAplicacion(AppPrincipal aplicacion){
        this.aplicacion = aplicacion;
    }
    public void setEscenario(Stage escenario){
        this.escenario = escenario;
    }
    
    public void setUsuario(Usuario usuario){
        this.usuario = usuario;
        
       tfId.setText(Integer.toString(usuario.getId()));
   
       pfContrasenia.setText(usuario.getContrasenia());

    }
    public boolean estaClickeado(){
        return okClickeado;
    }
    private boolean esEntradaValida(){
       
         String mensajeDeError = "";
         
         if(tfId.getText() == null || tfId.getText().length() == 0){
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
    private void btEliminar(){
         
        if(esEntradaValida()){
            usuario.setId(Integer.parseInt(tfId.getText()));
            usuario.setContrasenia(pfContrasenia.getText());

            controladorDeUsuarios.darseDeBaja(Integer.parseInt(tfId.getText()), pfContrasenia.getText());
   
     
           okClickeado = true;
            escenario.close();
      
    }
        
    }
    @FXML
    private void btCancelar(){
        escenario.close();
    }
}
