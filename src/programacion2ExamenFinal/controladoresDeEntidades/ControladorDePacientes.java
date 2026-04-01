
package programacion2ExamenFinal.controladoresDeEntidades;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import javafx.stage.StageStyle;
import programacion2ExamenFinal.clasesDeModelo.Paciente;


public class ControladorDePacientes extends ControladorDeBaseDeDatos{

   private String borrarTabla = "DROP TABLE IF EXISTS `pacientes`";
  //MAL private String crearTabla = "CREATE TABLE IF NOT EXISTS `pacientes`(`dni` int(8) NOT NULL,`nombre` varchar(45) NOT NULL,`apellido` varchar(45) NOT NULL,`fechaDeNacimiento` date NOT NULL,`direccion` varchar(45) NOT NULL,`telefono` bigint(10) NOT NULL,`obraSocial` varchar(45) NOT NULL,PRIMARY KEY(`dni`))";
   private String crearTabla = "CREATE TABLE IF NOT EXISTS `pacientes`(`dni` int(8) NOT NULL,`nombre` varchar(45) NOT NULL,`apellido` varchar(45) NOT NULL,`mutual` varchar(45) NOT NULL,`fechaDeNacimiento` date NOT NULL,`direccion` varchar(45) NOT NULL,`telefono` bigint(10) NOT NULL)";
   private String buscarTodos = "SELECT * FROM `pacientes`";
   private String buscarCuantos = "SELECT COUNT(`dni`) FROM `pacientes`";
   private String ingresar = "INSERT INTO `pacientes`(`dni`,`nombre`,`apellido`,`mutual`,`fechaDeNacimiento`,`direccion`,`telefono`) VALUES (%s,'%s','%s','%s','%s','%s',%s)";
   private String actualizar = "UPDATE `pacientes` SET `nombre`='%s',`apellido`='%s',`mutual`='%s',`fechaDeNacimiento`='%s',`direccion`='%s',`telefono`=%s WHERE `dni`=%s";
   private String eliminar = "DELETE FROM `pacientes` WHERE `dni`=%s";
    
    private Connection conexion = null;
 
    
    public ControladorDePacientes(String USUARIO,String URL,String PASS){
        
        super(USUARIO,URL,PASS);
          try {
           Class.forName("com.mysql.jdbc.Driver");
           conexion = DriverManager.getConnection(URL,USUARIO,PASS);
                  
       } catch (ClassNotFoundException ex) {
           Logger.getLogger(ControladorDePacientes.class.getName()).log(Level.SEVERE, null, "problemas al conectar a la bd: clinica");
       } catch (SQLException ex) {
           Logger.getLogger(ControladorDePacientes.class.getName()).log(Level.SEVERE, null, "problemas al conectar a la bd: clinica");
       }
    }
    @Override
    public Connection getConexion() {
       return conexion;
    }

    @Override
    public void setConexion(Connection conexion) {
        this.conexion = conexion;
    }

    @Override
    public boolean borrarTabla() {
               String SQLEliminar = borrarTabla;
           
            Statement sentencia = null;
        try{
           sentencia = getConexion().createStatement();
            sentencia.execute(SQLEliminar);
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDePacientes.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            try{
                if(null != sentencia){
                    sentencia.close();
                }
            }      catch (SQLException ex) {
                       Logger.getLogger(ControladorDePacientes.class.getName()).log(Level.SEVERE, null, ex);
                   }
        }
        
        return false;
     
    }

    @Override
    public boolean crearTabla() {
         
        Statement sentencia = null;
          try {
           
            String sqlCrear = crearTabla;
            
           sentencia = getConexion().createStatement();
            sentencia.execute(sqlCrear);
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDePacientes.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
              try{
                  if(null != sentencia){
                      sentencia.close();
                  }
              } catch (SQLException ex) {
                Logger.getLogger(ControladorDePacientes.class.getName()).log(Level.SEVERE, null, ex);
            }
          }
          return false;
    }

    @Override
    public void desconectarse() {
        
        if(null != conexion){
           try {
                conexion.close();
           } catch (SQLException ex) {
                Logger.getLogger(ControladorDePacientes.class.getName()).log(Level.SEVERE, null, ex);
            }finally{
                if( conexion != null){
                       try {
                            conexion.close();
                             }       catch (SQLException ex) {
                                      Logger.getLogger(ControladorDePacientes.class.getName()).log(Level.SEVERE, null, ex);
                                             }
                                            }
                                           }
                                          }
        
        
    }
   
     public ObservableList<Paciente> buscarTodos(){
          
          Statement sentencia = null;
          ResultSet obtencion = null;
        try {
            String sqlBuscarTodos = buscarTodos;
            
            sentencia = getConexion().createStatement();
            obtencion = sentencia.executeQuery(sqlBuscarTodos);
            
            ObservableList<Paciente> pacientes = FXCollections.observableArrayList();
            
            if(obtencion != null){
                while(obtencion.next()){
                    Paciente paciente = new Paciente();
                    
                        
                   paciente.setDni(obtencion.getInt(1));
                   paciente.setNombre(obtencion.getString(2));
                   paciente.setApellido(obtencion.getString(3));
                   paciente.setMutual(obtencion.getString(4));
                   paciente.setFechaDeNacimiento(obtencion.getDate(5).toLocalDate());
                   paciente.setDireccion(obtencion.getString(6));
                   paciente.setTelefono(obtencion.getLong(7));
                   
                    
                    pacientes.add(paciente);
                    
                    
                }
                return pacientes;
            }
        
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDePacientes.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            if(null != obtencion && null != sentencia){
                try {
                    obtencion.close();
                    sentencia.close();
                } catch (SQLException ex) {
                    Logger.getLogger(ControladorDePacientes.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        return null;
      }
     
   public int buscarCuantos(){

       int auxiliar = 0;
       
       int cantidadPacientes = 0;
       String sql = buscarCuantos;
       
       Statement sentenciaCuantos = null;
       
       ResultSet resultado = null;
       
        try {
            sentenciaCuantos = getConexion().createStatement();
            resultado = sentenciaCuantos.executeQuery(sql);
            
            while(resultado.next()){
                auxiliar = resultado.getInt(1);
            }
            cantidadPacientes = auxiliar;
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDePacientes.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            try{
            if(null != resultado && null != sentenciaCuantos){
              
                    resultado.close();
                    sentenciaCuantos.close();
            }
                } catch (SQLException ex) {
                    Logger.getLogger(ControladorDePacientes.class.getName()).log(Level.SEVERE, null, ex);
                }
                
            }
        
       
       return cantidadPacientes;
       
   }
    
   public boolean ingresar(Paciente paciente){
 
      
         

       String sqlVerificacionDni = "SELECT `dni` FROM `pacientes` WHERE `dni`= " + paciente.getDni() + " ";
       
           Statement sentenciaAgregar = null;
           
           Statement sentenciaVerificacionDni = null;
        try {
        
                  String SQLAgregar = String.format(ingresar,paciente.getDni(),paciente.getNombre(),paciente.getApellido(),paciente.getMutual(),paciente.getFechaDeNacimiento(),paciente.getDireccion(),paciente.getTelefono());        
                  
                  sentenciaVerificacionDni = getConexion().createStatement();
                  ResultSet resultado = sentenciaVerificacionDni.executeQuery(sqlVerificacionDni);
                  
                    if(resultado.next()){
                      
                      Alert alerta = new Alert(Alert.AlertType.ERROR);
                      alerta.initStyle(StageStyle.UNDECORATED);
                      alerta.setHeaderText("error");
                      alerta.setContentText("Ya existe el documento de identidad");
                      alerta.showAndWait();
                      
                  }
                     else{
                     sentenciaAgregar = getConexion().createStatement();
                     sentenciaAgregar.execute(SQLAgregar);
                      Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
                      alerta.initStyle(StageStyle.UNDECORATED);
                      alerta.setHeaderText("ingresado");
                      alerta.setContentText("ingresado exitósamente");
                      alerta.showAndWait();
                      return true;
                  }
              
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDePacientes.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            
            try{
            if(null != sentenciaAgregar){

                sentenciaAgregar.close();
              }
            }catch (SQLException ex) {
            Logger.getLogger(ControladorDePacientes.class.getName()).log(Level.SEVERE, null, ex);
        }
        }
          return false;
      } 
   
       public boolean actualizar(Paciente paciente){
 
           Statement sentenciaActualizar = null;
        try {
        
                String SQLActualizar = String.format(actualizar,paciente.getNombre(),paciente.getApellido(),paciente.getMutual(),paciente.getFechaDeNacimiento(),paciente.getDireccion(),paciente.getTelefono(),paciente.getDni());           
                sentenciaActualizar = getConexion().createStatement();
                sentenciaActualizar.execute(SQLActualizar);
               
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDePacientes.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            
            try{
            if(null != sentenciaActualizar){

                sentenciaActualizar.close();
              }
            }catch (SQLException ex) {
            Logger.getLogger(ControladorDePacientes.class.getName()).log(Level.SEVERE, null, ex);
        }
        }
          return false;
      }
 public boolean eliminar(int dni){
        Statement sentenciaEliminar = null;
          try {
            String SQLEliminar = String.format(eliminar, dni);
            sentenciaEliminar = getConexion().createStatement();
            sentenciaEliminar.execute(SQLEliminar);
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDePacientes.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
              if(null != sentenciaEliminar){
                  try {
                      sentenciaEliminar.close();
                  } catch (SQLException ex) {
                      Logger.getLogger(ControladorDePacientes.class.getName()).log(Level.SEVERE, null, ex);
                  }
              }
          }
        return false;
    }
   
}