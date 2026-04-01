
package programacion2ExamenFinal.clasesDeModelo;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.control.Alert;


public class Usuario extends Persona{
    private IntegerProperty id;
    private StringProperty usuario;
    private StringProperty contrasenia;
    private BooleanProperty esAdmin;
    
 
    public Usuario(){
        this(0, null, null, false);
    }
    public Usuario(int id,String usuario,String contrasenia,boolean esAdmin){
        
        this.id = new SimpleIntegerProperty(id);
        this.usuario = new SimpleStringProperty(usuario);
        this.contrasenia = new SimpleStringProperty(contrasenia);
        this.esAdmin = new SimpleBooleanProperty(esAdmin);
    }
    
        @Override
    public void trabajar() {
   
         Alert alerta = new Alert(Alert.AlertType.INFORMATION);
         alerta.setHeaderText("Usuario");
        alerta.setContentText("No trabajo, soy usuario, es decir, uso el sistema");
        alerta.showAndWait();
    }

    @Override
    public void presentarse() {
       
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setHeaderText("Usuario");
        alerta.setContentText("Soy el usuario del sistema, puedo ser médico o administrador");
        alerta.showAndWait();
    }

     public IntegerProperty idProperty() {
        return id;
    }
    public int getId(){
        return id.get();
    }
    public void setId(int id){
        this.id.set(id);
    }
    public StringProperty usuarioProperty(){
        return usuario;
    }
    public String getUsuario(){
        return usuario.get();
    }
    public void setUsuario(String usuario){
        this.usuario.set(usuario);
    }
    public StringProperty contraseniaProperty(){
        return contrasenia;
    }
    public String getContrasenia(){
        return contrasenia.get();
    }
    public void setContrasenia(String contrasenia){
        this.contrasenia.set(contrasenia);
    }
    public BooleanProperty esAdminProperty(){
        return esAdmin;
    }
    public boolean getEsAdmin(){
        return esAdmin.get();
    }
    public void setEsAdmin(boolean esAdmin){
        this.esAdmin.set(esAdmin);
    }
   
}
