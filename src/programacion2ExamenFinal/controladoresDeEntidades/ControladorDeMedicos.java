/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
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
import programacion2ExamenFinal.clasesDeModelo.HorarioDeTrabajo;
import programacion2ExamenFinal.clasesDeModelo.Medico;

/**
 *
 * @author F
 */
public class ControladorDeMedicos extends ControladorDeBaseDeDatos{

    private String borrarTabla = "DROP TABLE IF EXISTS `medicos`";
   //MAL private String crearTabla = "CREATE TABLE IF NOT EXISTS `medicos`(`matricula` int(8) NOT NULL ,`nombre` varchar(45) NOT NULL,`apellido` varchar(45) NOT NULL,`especialidad` varchar(45) NOT NULL,`telefono` bigint(10) NOT NULL,`correo` varchar(45) NOT NULL,PRIMARY KEY(`matricula`))";
    private String crearTabla = "CREATE TABLE IF NOT EXISTS `medicos`(`matricula` int(8) NOT NULL ,`nombre` varchar(45) NOT NULL,`apellido` varchar(45) NOT NULL,`especialidad` varchar(45) NOT NULL,`telefono` bigint(10) NOT NULL,`correo` varchar(45) NOT NULL)";
    private String buscarTodos = "SELECT * FROM `medicos`";
    private String buscarHorariosPorMedico = "SELECT H.matricula,H.diaDeTrabajo,H.horaDeEntrada,H.horaDeSalida FROM `horariosDeTrabajo` AS H INNER JOIN `medicos` AS M ON M.matricula = H.matricula WHERE M.matricula = %s";
    private String buscarCuantos = "SELECT COUNT(`matricula`) FROM `medicos`";
    private String ingresar = "INSERT INTO `medicos`(`matricula`, `nombre`, `apellido`, `especialidad`, `telefono`,`correo`) VALUES(%s,'%s', '%s', '%s',%s,'%s')";
    private String actualizar= "UPDATE `medicos` SET `nombre`='%s',`apellido`='%s',`especialidad`='%s',`telefono`=%s,`correo`='%s' WHERE `matricula`=%s";
    private String eliminar= "DELETE FROM `medicos` WHERE `matricula` = %s";

    private Connection conexion = null;
    
  
    
    public ControladorDeMedicos(String USUARIO,String URL,String PASS){
        
        super(USUARIO,URL,PASS);
          try {
           Class.forName("com.mysql.jdbc.Driver");
           conexion = DriverManager.getConnection(URL,USUARIO,PASS);
                  
       } catch (ClassNotFoundException ex) {
           Logger.getLogger(ControladorDeMedicos.class.getName()).log(Level.SEVERE, null, "problemas al conectar a la bd: clinica");
       } catch (SQLException ex) {
           Logger.getLogger(ControladorDeMedicos.class.getName()).log(Level.SEVERE, null, "problemas al conectar a la bd: clinica");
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
            Logger.getLogger(ControladorDeMedicos.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            try{
                if(null != sentencia){
                    sentencia.close();
                }
            }       catch (SQLException ex) {
                        Logger.getLogger(ControladorDeMedicos.class.getName()).log(Level.SEVERE, null, ex);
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
            Logger.getLogger(ControladorDeMedicos.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
              try{
                  if(null != sentencia){
                      sentencia.close();
                  }
              } catch (SQLException ex) {
                Logger.getLogger(ControladorDeMedicos.class.getName()).log(Level.SEVERE, null, ex);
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
                Logger.getLogger(ControladorDeMedicos.class.getName()).log(Level.SEVERE, null, ex);
            }finally{
                if( conexion != null){
                       try {
                            conexion.close();
                             }       catch (SQLException ex) {
                                      Logger.getLogger(ControladorDeMedicos.class.getName()).log(Level.SEVERE, null, ex);
                                             }
                                            }
                                           }
                                          }
        
                 }
    
   
   
   public ObservableList<Medico> buscarTodos(){
          
          Statement sentencia = null;
          ResultSet obtencion = null;
        try {
            String sqlBuscarTodos = buscarTodos;
            
            sentencia = getConexion().createStatement();
            obtencion = sentencia.executeQuery(sqlBuscarTodos);
            
            ObservableList<Medico> medicos = FXCollections.observableArrayList();
            
            if(obtencion != null){
                while(obtencion.next()){
                    Medico medico = new Medico();
                    
                    medico.setMatricula(obtencion.getInt(1));
                   medico.setNombre(obtencion.getString(2));
                   medico.setApellido(obtencion.getString(3));
                   medico.setEspecialidad(obtencion.getString(4));
                   medico.setTelefono(obtencion.getLong(5));
                   medico.setCorreo(obtencion.getString(6));
                    
                    medicos.add(medico);
                    
                    
                }
                return medicos;
            }
        
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDeMedicos.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            if(null != obtencion && null != sentencia){
                try {
                    obtencion.close();
                    sentencia.close();
                } catch (SQLException ex) {
                    Logger.getLogger(ControladorDeMedicos.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        return null;
      }
   
   public ObservableList<HorarioDeTrabajo> buscarHorariosPorMatricula(int matricula){
          
          Statement sentencia = null;
          ResultSet obtencion = null;
        try {
            String sqlBuscarTodos = String.format(buscarHorariosPorMedico,matricula);
            
            sentencia = getConexion().createStatement();
            obtencion = sentencia.executeQuery(sqlBuscarTodos);
            
            ObservableList<HorarioDeTrabajo> horarios = FXCollections.observableArrayList();
            
            if(obtencion != null){
                while(obtencion.next()){
                    HorarioDeTrabajo horario = new HorarioDeTrabajo();
                    
                    horario.setMatricula(obtencion.getInt(1));
                    horario.setDiaDeTrabajo(obtencion.getString(2));
                    horario.setHoraDeEntrada(obtencion.getTime(3).toLocalTime());
                    horario.setHoraDeSalida(obtencion.getTime(4).toLocalTime());
                   //out of index 4 > 3
                  //  horario.setDiaDeTrabajo(obtencion.getString("diaDeTrabajo"));
                    //horario.setHoraDeEntrada(obtencion.getTime("horaDeEntrada").toLocalTime());
                  //  horario.setHoraDeSalida(obtencion.getTime("horaDeSalida").toLocalTime());
                    
                    
                    horarios.add(horario);
                    
                  
                }
                return horarios;
      
            }
        
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDeMedicos.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            if(null != obtencion && null != sentencia){
                try {
                    obtencion.close();
                    sentencia.close();
                } catch (SQLException ex) {
                    Logger.getLogger(ControladorDeMedicos.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        return null;
      }
   
   public int buscarCuantos(){

       int auxiliar = 0;
       
       int cantidadMedicos = 0;
       String sql = buscarCuantos;
       
       Statement sentenciaCuantos = null;
       
       ResultSet resultado = null;
       
        try {
            sentenciaCuantos = getConexion().createStatement();
            resultado = sentenciaCuantos.executeQuery(sql);
            
            while(resultado.next()){
                auxiliar = resultado.getInt(1);
            }
            cantidadMedicos = auxiliar;
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDeMedicos.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            try{
            if(null != resultado && null != sentenciaCuantos){
              
                    resultado.close();
                    sentenciaCuantos.close();
            }
                } catch (SQLException ex) {
                    Logger.getLogger(ControladorDeMedicos.class.getName()).log(Level.SEVERE, null, ex);
                }
                
            }
        
       
       return cantidadMedicos;
       
   }
  
   
   public boolean ingresar(Medico medico){

       String sqlVerificacionMatricula = "SELECT `matricula` FROM `medicos` WHERE `matricula`= " + medico.getMatricula() + " ";
           Statement sentenciaAgregar = null;
           
           Statement sentenciaVerificacionMatricula = null;
        try {
            
                  String SQLAgregar = String.format(ingresar,medico.getMatricula(),medico.getNombre(),medico.getApellido(),medico.getEspecialidad(),medico.getTelefono(),medico.getCorreo());    
                  
                  sentenciaVerificacionMatricula = getConexion().createStatement();
                  ResultSet resultado = sentenciaVerificacionMatricula.executeQuery(sqlVerificacionMatricula);
                  
                  if(resultado.next()){
                      
                      Alert alerta = new Alert(Alert.AlertType.ERROR);
                      alerta.initStyle(StageStyle.UNDECORATED);
                      alerta.setHeaderText("error");
                      alerta.setContentText("Ya existe la matricula");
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
            Logger.getLogger(ControladorDeMedicos.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            
            try{
            if(null != sentenciaAgregar){

                sentenciaAgregar.close();
              }
            }catch (SQLException ex) {
            Logger.getLogger(ControladorDeMedicos.class.getName()).log(Level.SEVERE, null, ex);
        }
        }
          return false;
      }
       
       public boolean actualizar(Medico medico){
           
           Statement sentenciaActualizar = null;
        try {
        
                String SQLActualizar = String.format(actualizar,medico.getNombre(),medico.getApellido(),medico.getEspecialidad(),medico.getTelefono(),medico.getCorreo(),medico.getMatricula());           
                sentenciaActualizar = getConexion().createStatement();
                sentenciaActualizar.execute(SQLActualizar);
               
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDeMedicos.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            
            try{
            if(null != sentenciaActualizar){

                sentenciaActualizar.close();
              }
            }catch (SQLException ex) {
            Logger.getLogger(ControladorDeMedicos.class.getName()).log(Level.SEVERE, null, ex);
        }
        }
          return false;
      }
       
       public boolean eliminar(int matricula){
        Statement sentenciaEliminar = null;
          try {
            String SQLEliminar = String.format(eliminar, matricula);
            sentenciaEliminar = getConexion().createStatement();
            sentenciaEliminar.execute(SQLEliminar);
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDeMedicos.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
              if(null != sentenciaEliminar){
                  try {
                      sentenciaEliminar.close();
                  } catch (SQLException ex) {
                      Logger.getLogger(ControladorDeMedicos.class.getName()).log(Level.SEVERE, null, ex);
                  }
              }
          }
        return false;
    }
       
       
       
       
       
   }
