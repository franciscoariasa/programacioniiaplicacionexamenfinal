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
import java.time.LocalTime;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import programacion2ExamenFinal.clasesDeModelo.HorarioDeTrabajo;


public class ControladorDeHorariosDeTrabajo extends ControladorDeBaseDeDatos{
    
    private Connection conexion = null;
    
    private String borrarTabla = "DROP TABLE IF EXISTS `horariosDeTrabajo`";
    //MAL private String crearTabla = "CREATE TABLE IF NOT EXISTS `horariosDeTrabajo`(`matricula` int(8) NOT NULL,`diaDeTrabajo` varchar(45) NOT NULL,`horaDeEntrada` time NOT NULL,`horaDeSalida` time NOT NULL,PRIMARY KEY(`matricula`,`diaDeTrabajo`,`horaDeEntrada`),KEY `FK_matricula`(`matricula`),CONSTRAINT `FK_matricula` FOREIGN KEY(`matricula`) REFERENCES `medicos`(`matricula`) ON DELETE NO ACTION ON UPDATE NO ACTION)";
    private String crearTabla = "CREATE TABLE IF NOT EXISTS `horariosDeTrabajo`(`matricula` int(8) NOT NULL,`diaDeTrabajo` varchar(45) NOT NULL,`horaDeEntrada` time NOT NULL,`horaDeSalida` time NOT NULL,KEY `FK_matricula`(`matricula`),CONSTRAINT `FK_matricula` FOREIGN KEY(`matricula`) REFERENCES `medicos`(`matricula`) ON DELETE NO ACTION ON UPDATE NO ACTION)";
    private String buscarCuantos = "SELECT COUNT(*) FROM `horariosdetrabajo` WHERE `matricula`=%s";
    private String buscarTodos = "SELECT * FROM `horariosDeTrabajo` ORDER BY `matricula` ASC";
    private String ingresar = "INSERT INTO `horariosDeTrabajo`(`matricula`, `diaDeTrabajo`, `horaDeEntrada`, `horaDeSalida`) VALUES(%s,'%s','%s','%s')";
    private String actualizar= "UPDATE `horariosDeTrabajo` SET `horaDeSalida`='%s' WHERE `matricula` = %s AND `diaDeTrabajo`='%s' AND `horaDeEntrada`='%s'";
    private String eliminar= "DELETE FROM `horariosDeTrabajo` WHERE `matricula` = %s AND `diaDeTrabajo`='%s' AND `horaDeEntrada`='%s'";

  /*  private final String usuario= "root";
    
   private final String pass = "francisco";
    
   private final String bd= "clinica";
    
   private final String url = "jdbc:mysql://localhost:3306/" + bd + "?autoReconnect=true&useSSL=false&useUnicode=true&useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=GMT-3";

*/
    
   
    
    public ControladorDeHorariosDeTrabajo(String USUARIO,String URL, String PASS){
        
        super(USUARIO,URL,PASS);
        
          try {
           Class.forName("com.mysql.jdbc.Driver");
           conexion = DriverManager.getConnection(URL,USUARIO,PASS);
                  
       } catch (ClassNotFoundException ex) {
           Logger.getLogger(ControladorDeHorariosDeTrabajo.class.getName()).log(Level.SEVERE, null, "problemas al conectar a la bd: clinica");
       } catch (SQLException ex) {
           Logger.getLogger(ControladorDeHorariosDeTrabajo.class.getName()).log(Level.SEVERE, null, "problemas al conectar a la bd: clinica");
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
            Logger.getLogger(ControladorDeHorariosDeTrabajo.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            try{
                if(null != sentencia){
                    sentencia.close();
                }
            }      catch (SQLException ex) {
                       Logger.getLogger(ControladorDeHorariosDeTrabajo.class.getName()).log(Level.SEVERE, null, ex);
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
            Logger.getLogger(ControladorDeHorariosDeTrabajo.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
              try{
                  if(null != sentencia){
                      sentencia.close();
                  }
              } catch (SQLException ex) {
                Logger.getLogger(ControladorDeHorariosDeTrabajo.class.getName()).log(Level.SEVERE, null, ex);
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
                Logger.getLogger(ControladorDeHorariosDeTrabajo.class.getName()).log(Level.SEVERE, null, ex);
            }finally{
                if( conexion != null){
                       try {
                            conexion.close();
                             }       catch (SQLException ex) {
                                      Logger.getLogger(ControladorDeHorariosDeTrabajo.class.getName()).log(Level.SEVERE, null, ex);
                                             }
                                            }
                                           }
                                          }
        
                 }
   
 

     public ObservableList<HorarioDeTrabajo> buscarTodos(){
        
           
          Statement sentencia = null;
          ResultSet obtencion = null;
        try {
            String sqlBuscar = buscarTodos;
            
            sentencia = getConexion().createStatement();
            obtencion = sentencia.executeQuery(sqlBuscar);
            
            ObservableList<HorarioDeTrabajo> horarios = FXCollections.observableArrayList();
            
            if(obtencion != null){
                while(obtencion.next()){
                    HorarioDeTrabajo horario = new HorarioDeTrabajo();   
                  horario.setMatricula(obtencion.getInt(1));
                  horario.setDiaDeTrabajo(obtencion.getString(2));
                  horario.setHoraDeEntrada(obtencion.getTime(3).toLocalTime());
                  horario.setHoraDeSalida(obtencion.getTime(4).toLocalTime());
                    horarios.add(horario);
                    
                    
                }
                return horarios;
            }
        
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDeHorariosDeTrabajo.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            if(null != obtencion && null != sentencia){
                try {
                    obtencion.close();
                    sentencia.close();
                } catch (SQLException ex) {
                    Logger.getLogger(ControladorDeHorariosDeTrabajo.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        return null;
      
    }
    public int buscarCuantos(int matricula){

       int auxiliar = 0;
       
       int cantidadHorarios = 0;
     
       
       Statement sentenciaCuantos = null;
       
       ResultSet resultado = null;
       
        try {
              String sql = String.format(buscarCuantos,matricula);
            sentenciaCuantos = getConexion().createStatement();
            resultado = sentenciaCuantos.executeQuery(sql);
            
            while(resultado.next()){
                auxiliar = resultado.getInt(1);
            }
            cantidadHorarios = auxiliar;
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDeHorariosDeTrabajo.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            try{
            if(null != resultado && null != sentenciaCuantos){
              
                    resultado.close();
                    sentenciaCuantos.close();
            }
                } catch (SQLException ex) {
                    Logger.getLogger(ControladorDeHorariosDeTrabajo.class.getName()).log(Level.SEVERE, null, ex);
                }
                
            }
        
       
       return cantidadHorarios;
       
   }
    public boolean ingresar(HorarioDeTrabajo horario){
     
           Statement sentenciaAgregar = null;
        try {
        
                 String SQLAgregar = String.format(ingresar,horario.getMatricula(),horario.getDiaDeTrabajo(),horario.getHoraDeEntrada(),horario.getHoraDeSalida());    
                 sentenciaAgregar = getConexion().createStatement();
                 sentenciaAgregar.execute(SQLAgregar);
               
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDeHorariosDeTrabajo.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            
            try{
            if(null != sentenciaAgregar){

                sentenciaAgregar.close();
              }
            }catch (SQLException ex) {
            Logger.getLogger(ControladorDeHorariosDeTrabajo.class.getName()).log(Level.SEVERE, null, ex);
        }
        }
          return false;
    
    }
    
    public boolean actualizar(HorarioDeTrabajo horario){
 
           Statement sentenciaActualizar = null;
        try {
        
                String SQLActualizar = String.format(actualizar,horario.getHoraDeSalida(),horario.getMatricula(),horario.getDiaDeTrabajo(),horario.getHoraDeEntrada());           
                sentenciaActualizar = getConexion().createStatement();
                sentenciaActualizar.execute(SQLActualizar);
               
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDeHorariosDeTrabajo.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            
            try{
            if(null != sentenciaActualizar){

                sentenciaActualizar.close();
              }
            }catch (SQLException ex) {
            Logger.getLogger(ControladorDeHorariosDeTrabajo.class.getName()).log(Level.SEVERE, null, ex);
        }
        }
          return false;
      }
    
    public boolean eliminar(int matricula,String diaDeTrabajo,LocalTime horaDeEntrada){
        Statement sentenciaEliminar = null;
          try {
            String SQLEliminar = String.format(eliminar, matricula, diaDeTrabajo, horaDeEntrada);
            sentenciaEliminar = getConexion().createStatement();
            sentenciaEliminar.execute(SQLEliminar);
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDeHorariosDeTrabajo.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
              if(null != sentenciaEliminar){
                  try {
                      sentenciaEliminar.close();
                  } catch (SQLException ex) {
                      Logger.getLogger(ControladorDeHorariosDeTrabajo.class.getName()).log(Level.SEVERE, null, ex);
                  }
              }
          }
        return false;
    }
    
   
    }
   
    

