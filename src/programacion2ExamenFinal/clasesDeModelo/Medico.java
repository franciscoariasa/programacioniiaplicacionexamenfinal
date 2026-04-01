
package programacion2ExamenFinal.clasesDeModelo;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.LongProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeBaseDeDatos;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeTurnos;


public class Medico extends Persona implements IAdministracionDeTurnos{
    
    private IntegerProperty matricula;
    private StringProperty nombre;
    private StringProperty apellido;
    private StringProperty especialidad;
    private LongProperty telefono;
    private StringProperty correo;
    private ObservableList<HorarioDeTrabajo>horarios;

    @Override
    public void trabajar() {
 
         Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setHeaderText("Medico");
        alerta.setContentText("Trabajo durante medio dia solamente, y tengo feriados para descansar");
        alerta.showAndWait();
      
    }

    @Override
    public void presentarse() {
       
         Alert alerta = new Alert(Alert.AlertType.INFORMATION);
         alerta.setHeaderText("Medico");
        alerta.setContentText("Buenos dias paciente, soy el medico y lo voy a revisar");
        alerta.showAndWait();
     
    }

    public Medico(){

        this(0,null,null,null);
  
    }
    
    public Medico(int matricula,String nombre,String apellido,String especialidad){
        this.matricula = new SimpleIntegerProperty(matricula);
        this.nombre = new SimpleStringProperty(nombre);
        this.apellido = new SimpleStringProperty(apellido);
        this.especialidad = new SimpleStringProperty(especialidad);
        this.telefono = new SimpleLongProperty();
        this.correo = new SimpleStringProperty("");
        this.horarios = FXCollections.observableArrayList();
    }
  
    public IntegerProperty matriculaProperty(){
        return matricula;
    }
    public int getMatricula(){
        return matricula.get();
    }
    public void setMatricula(int matricula){
        this.matricula.set(matricula);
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
    public StringProperty especialidadProperty(){
        return especialidad;
    }
    public String getEspecialidad(){
        return especialidad.get();
    }
    public void setEspecialidad(String especialidad){
        this.especialidad.set(especialidad);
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
    public StringProperty correoProperty(){
        return correo;
    }
    public String getCorreo(){
        return correo.get();
    }
    public void setCorreo(String correo){
        this.correo.set(correo);
    }
    public ObservableList<HorarioDeTrabajo> getHorarios(){
        return horarios;
    }
    public void setHorarios(ObservableList<HorarioDeTrabajo>horarios){
        this.horarios = horarios;
    }
   
     public static void llenarComboBoxMatriculas(Connection conexion,ObservableList<Medico>matriculas){
       
        try {
            Statement sentencia = conexion.createStatement();
            ResultSet resultado = sentencia.executeQuery("SELECT `matricula`,`nombre`,`apellido`,`especialidad` FROM `medicos` ORDER BY `matricula`");
            
            while(resultado.next()){
                matriculas.add(new Medico(resultado.getInt(1),resultado.getString(2),resultado.getString(3),resultado.getString(4)));

            }
        } catch (SQLException ex) {
            Logger.getLogger(Medico.class.getName()).log(Level.SEVERE, null, ex);
        }
   }
   
   @Override
   public String toString(){
       return Integer.toString(matricula.get()) + " " + nombre.get() + " " + apellido.get() + " " + especialidad.get();
   }
   @Override
    public boolean modificarTurno(Turno turno) {
  
        ControladorDeTurnos controladorDeTurnos = new ControladorDeTurnos(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
        
       if(controladorDeTurnos.turnoBuscadoPorMedico(turno.getCodigo(),turno.getMatricula(),turno.getDni())){
           controladorDeTurnos.actualizar(turno);
           Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
            alerta.setTitle("Medico");
            alerta.setHeaderText("el turno ha sido modificado por el medico");
             alerta.showAndWait();
            return true;
       }
       else{
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error");
            alerta.setHeaderText("No se puede modificar el turno");
             alerta.showAndWait();
            
       }
        return false;
    }

    @Override
    public boolean cancelarTurno(int codigo, int matricula, int dni) {
    
        ControladorDeTurnos controladorDeTurnos = new ControladorDeTurnos(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
        
        if(controladorDeTurnos.turnoBuscadoPorMedico(codigo, matricula, dni)){
            
            controladorDeTurnos.eliminar(codigo, matricula,dni);
             Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
              alerta.setTitle("Eliminando");
              alerta.setHeaderText("turno cancelado por el medico");
              alerta.showAndWait();
            return true;
        }
        else{
            
             Alert alerta = new Alert(Alert.AlertType.ERROR);
              alerta.setTitle("Error");
              alerta.setHeaderText("no se puede cancelar el turno");
              alerta.showAndWait();
            
        }
        return false;
    }
}
