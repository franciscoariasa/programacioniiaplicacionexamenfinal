/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package programacion2ExamenFinal.clasesDeModelo;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.LongProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import programacion2ExamenFinal.utils.AdaptadorFechaLocal;

/**
 *
 * @author F
 */
public class Paciente extends Persona{
    
    private IntegerProperty dni;
    private StringProperty nombre;
    private StringProperty apellido;
    private StringProperty mutual;
    private ObjectProperty<LocalDate>fechaDeNacimiento;
    private StringProperty direccion;
    private LongProperty telefono;

    @Override
    public void trabajar() {
   
         Alert alerta = new Alert(Alert.AlertType.INFORMATION);
         alerta.setHeaderText("Paciente");
        alerta.setContentText("Trabajo todo el tiempo, tengo que reagendar para ir a ver al doctor");
        alerta.showAndWait();
    }

    @Override
    public void presentarse() {
       
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setHeaderText("Paciente");
        alerta.setContentText("Buenos dias, soy el paciente y vengo a ver al doctor");
        alerta.showAndWait();
    }
    
    public Paciente(int dni,String nombre,String apellido,String mutual){
        
        this.dni = new SimpleIntegerProperty(dni);
        this.nombre = new SimpleStringProperty(nombre);
        this.apellido = new SimpleStringProperty(apellido);
        this.mutual = new SimpleStringProperty(mutual);
        this.fechaDeNacimiento = new SimpleObjectProperty<LocalDate>();
        this.direccion = new SimpleStringProperty("");
        this.telefono = new SimpleLongProperty();

    }
        public Paciente(){
        this(0,null,null,null);
    }


    
     public IntegerProperty dniProperty(){
        return dni;
    }
    public int getDni(){
        return dni.get();
    }
    public void setDni(int dni){
        this.dni.set(dni);
    }
    public StringProperty nombreProperty(){
        return nombre;
    }
    public String getNombre(){
        return nombre.get();
    }
    public void setNombre(String nombre){
        this.nombre.set(nombre);
    }
    public StringProperty apellidoProperty(){
        return apellido;
    }
    public String getApellido(){
        return apellido.get();
    }
    public void setApellido(String apellido){
        this.apellido.set(apellido);
    }
    public StringProperty mutualProperty(){
        return mutual;
    }
    public String getMutual(){
        return mutual.get();
    }
    public void setMutual(String mutual){
        this.mutual.set(mutual);
    }
    
    @XmlJavaTypeAdapter(AdaptadorFechaLocal.class)
    public LocalDate getFechaDeNacimiento(){
       return fechaDeNacimiento.get();
    }
    public void setFechaDeNacimiento(LocalDate fechaDeNacimiento){
        this.fechaDeNacimiento.set(fechaDeNacimiento);
    }
    public ObjectProperty<LocalDate>fechaDeNacimientoProperty(){
        return fechaDeNacimiento;
    }
      public StringProperty direccionProperty(){
        return direccion;
    }
    public String getDireccion(){
        return direccion.get();
    }
    public void setDireccion(String direccion){
        this.direccion.set(direccion);
    }
    public LongProperty telefonoProperty(){
        return telefono;
    }
    public long getTelefono(){
        return telefono.get();
    }
    public void setTelefono(long telefono){
        this.telefono.set(telefono);
    }

  
      public static void llenarComboBoxDocumentos(Connection conexion,ObservableList<Paciente>documentos){
       
        try {
            Statement sentencia = conexion.createStatement();
            ResultSet resultado = sentencia.executeQuery("SELECT `dni`,`nombre`,`apellido`,`mutual` FROM `pacientes` ORDER BY `dni`");
            
            while(resultado.next()){
                documentos.add(new Paciente(resultado.getInt(1),resultado.getString(2),resultado.getString(3),resultado.getString(4)));
                //resultado.getString("mutual")
            }
        } catch (SQLException ex) {
            Logger.getLogger(Paciente.class.getName()).log(Level.SEVERE, null, ex);
        }
   }
   
   @Override
   public String toString(){
       return Integer.toString(dni.get()) + " " + nombre.get() + " " + apellido.get() + " " + mutual.get();
   }

}
