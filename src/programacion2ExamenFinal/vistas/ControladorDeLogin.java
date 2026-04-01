
package programacion2ExamenFinal.vistas;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.StageStyle;
import programacion2ExamenFinal.AppPrincipal;
import programacion2ExamenFinal.clasesDeModelo.Usuario;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeBaseDeDatos;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeUsuarios;


public class ControladorDeLogin implements Initializable{
    
    @FXML
    private Label error;
    @FXML
    private TextField tfUsuario;
    @FXML
    private PasswordField pfContrasenia;
   // @FXML
  //  private CheckBox esAdmin;

    private AppPrincipal app;

    private ObservableList<ControladorDeBaseDeDatos> controladores;
    
    ControladorDeUsuarios controladorUsuarios = new ControladorDeUsuarios(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
    
    public void setApp(AppPrincipal aplicacion){
        this.app = aplicacion;
    }
    
    
    /*
    public boolean estaClickeado(){
        return clickeado;
    }
 */
    
    private boolean esEntradaValida() {
        String mensajeDeError = "";
        
        if(tfUsuario.getText() == null || tfUsuario.getText().length() == 0){
            mensajeDeError += "usuario no ingresado!\n";
        }
      
        if (pfContrasenia.getText() == null || pfContrasenia.getText().length() == 0) {
            mensajeDeError += "contraseña no válida!\n"; 
        }
       
        if (mensajeDeError.length() == 0) {
            return true;
        } else {
            // Show the error message.
            
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            
            alerta.setTitle("inválido");
            alerta.setHeaderText("tipear bien los campos");
            alerta.setContentText("datos erróneos");
            alerta.initStyle(StageStyle.UNDECORATED);
            alerta.showAndWait();
            
            return false;
        }
    }
    @FXML
    private void conectar(){
     
      controladorUsuarios.getConexion();
      
     if(esEntradaValida()){
      
      String user = tfUsuario.getText();
      
      String contrasenia = pfContrasenia.getText();
      
      Usuario usuario = new Usuario();
      
      usuario.setUsuario(user);
      
      usuario.setContrasenia(contrasenia);
      
    //  boolean privilegio = esAdmin.isSelected();
      
      /*
       if(controladorUsuarios.acceder(user, contrasenia,privilegio)==true && privilegio==true){
            app.menuDeAdministrador();
            Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
            alerta.setTitle("Conectado");
            alerta.setContentText("Se ha iniciado sesión como administrador");
            alerta.initStyle(StageStyle.UNDECORATED);
            alerta.showAndWait();
        }
        else if(controladorUsuarios.acceder(user, contrasenia,privilegio)== true && privilegio == false){
            app.menuDeMedico();
            Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
            alerta.setTitle("conectado");
            alerta.setContentText("Se ha iniciado sesión como no administrador");
            alerta.initStyle(StageStyle.UNDECORATED);
            alerta.showAndWait();
        }
        else if ((controladorUsuarios.acceder(user,contrasenia,privilegio)== false) && (privilegio==true || privilegio==false)){
            Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("error");
                alert.setContentText("no existe el usuario");
                alert.initStyle(StageStyle.UNDECORATED);
                alert.showAndWait();
                error.setText("Error, usuario y/o contraseña incorrectos. " + " \n " + "Vuelva a intentarlo");

        }
    */
      
      /*Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
       
       alerta.setHeaderText("validacion");
       alerta.setContentText(String.valueOf(esAdmin.isSelected()));
       
       alerta.showAndWait();   
*/
      if(controladorUsuarios.verificarUsuario(user, contrasenia) == true && controladorUsuarios.verificarPermiso(user, contrasenia) == true){

          app.menuDeAdministrador();

      }
      else if(controladorUsuarios.verificarUsuario(user, contrasenia) == true && controladorUsuarios.verificarPermiso(user, contrasenia) == false){
          app.menuDeMedico();
      }
     
      else{
          
             error.setText("Error, usuario y/o contraseña incorrectos. " + " \n " + "Vuelva a intentarlo");
          
      }
      
     }
    }

    
    @FXML
    private void salir(){
        
        controladores = app.getControladores();
        
        for(ControladorDeBaseDeDatos k:this.controladores){
            k.desconectarse();
        }
        System.exit(0);
    }
    @FXML
    private void olvidoPassword(){
        
        Usuario user = new Usuario();
        
        app.mostrarEdicionDialogoUsuario(user);
        
        app.refrescarUsuarios();
        
    }
    @FXML
    private void registrarse(){
        
        Usuario user = new Usuario();
        
      boolean okClickeado = app.mostrarNuevoDialogoUsuario(user);

       
       if(okClickeado){
           app.getDatosDeUsuarios().add(user);
           app.refrescarUsuarios();
       } 
        
    }
    @FXML
    private void darseDeBaja(){
        
        Usuario user = new Usuario();
        
        app.mostrarBajaDialogoUsuario(user);
        app.refrescarUsuarios();
        
    }
     @Override
    public void initialize(URL url, ResourceBundle rb) {

    }

}
