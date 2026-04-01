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
import programacion2ExamenFinal.clasesDeModelo.Turno;

/**
 *
 * @author F
 */
public class ControladorDeTurnos extends ControladorDeBaseDeDatos{

    private String borrarTabla = "DROP TABLE IF EXISTS `turnos`";
  //MAL  private String crearTabla = "CREATE TABLE IF NOT EXISTS `turnos`(`codigo` int(9) NOT NULL AUTO_INCREMENT,`matricula` int(8) NOT NULL,`dni` int(8) NOT NULL,`motivo` varchar(50) NOT NULL,`fechaHora` datetime NOT NULL,PRIMARY KEY(`codigo`,`matricula`,`dni`),KEY `FK_matricula`(`matricula`),KEY `FK_dni`(`dni`), CONSTRAINT `FK_matricula` FOREIGN KEY(`matricula`) REFERENCES `medicos`(`matricula`) ON DELETE NO ACTION ON UPDATE NO ACTION, CONSTRAINT `FK_dni` FOREIGN KEY(`dni`) REFERENCES `pacientes`(`dni`) ON DELETE NO ACTION ON UPDATE NO ACTION)";
    private String crearTabla = "CREATE TABLE IF NOT EXISTS `turnos`(`codigo` int(9) NOT NULL AUTO_INCREMENT,`matricula` int(8) NOT NULL,`dni` int(8) NOT NULL,`motivo` varchar(50) NOT NULL,`fechaHora` datetime NOT NULL,PRIMARY KEY(`codigo`),KEY `FK_matricula`(`matricula`),KEY `FK_dni`(`dni`), CONSTRAINT `FK_matricula` FOREIGN KEY(`matricula`) REFERENCES `medicos`(`matricula`) ON DELETE NO ACTION ON UPDATE NO ACTION, CONSTRAINT `FK_dni` FOREIGN KEY(`dni`) REFERENCES `pacientes`(`dni`) ON DELETE NO ACTION ON UPDATE NO ACTION)";
    private String buscarTodos= "SELECT T.codigo AS `codigo`,T.matricula AS `matricula`,M.nombre AS `nombreMedico`,M.apellido AS `apellidoMedico`,M.especialidad AS `especialidadMedico`,T.dni AS `dni`,P.nombre AS `nombrePaciente`,P.apellido AS `apellidoPaciente`,T.motivo AS `motivo`,T.fechaHora AS `fechaHora` FROM `turnos` AS T INNER JOIN `medicos` AS M ON T.matricula = M.matricula INNER JOIN `pacientes` AS P ON T.dni = P.dni ORDER BY `codigo`";
    private String buscarCuantosPorMatricula = "SELECT COUNT(`codigo`) FROM `turnos` WHERE `matricula` = %s";
    private String buscarCuantosPorDni = "SELECT COUNT(`codigo`) FROM `turnos` WHERE `dni` = %s";
    private String buscarCuantosPorEspecialidad = "SELECT COUNT(`codigo`) FROM `turnos` AS T INNER JOIN `medicos` AS M ON T.matricula = M.matricula WHERE M.especialidad = '%s'";
    private String ingresar="INSERT INTO `turnos`(`codigo`,`matricula`,`dni`,`motivo`,`fechaHora`) VALUES(%s,%s,%s,'%s','%s')";
    private String actualizar= "UPDATE `turnos` SET `motivo`='%s',`fechaHora`='%s' WHERE `codigo`=%s AND `matricula`=%s AND `dni`=%s";
    private String eliminar= "DELETE FROM `turnos` WHERE `codigo`=%s AND `matricula`=%s AND `dni`=%s";
    private String buscarTurnoComoMedico = "SELECT T.codigo AS `codigo`,T.matricula AS `matricula`,M.nombre AS `nombreMedico`,M.apellido AS `apellidoMedico`,M.especialidad AS `especialidadMedico`,T.dni AS `dni`,P.nombre AS `nombrePaciente`,P.apellido AS `apellidoPaciente`,T.motivo AS `motivo`,T.fechaHora AS `fechaHora` FROM `turnos` AS T INNER JOIN `medicos` AS M ON T.matricula = M.matricula INNER JOIN `pacientes` AS P ON T.dni = P.dni WHERE T.codigo=%s AND T.matricula=%s AND T.dni=%s AND TIMESTAMPDIFF(HOUR,`fechaHora`,NOW()) <= 72  ORDER BY `codigo`";
    
    private Connection conexion = null;
    
    private final String usuario= "root";
    
   private final String pass = "francisco";
    
   private final String bd= "clinica";
    
   private final String url = "jdbc:mysql://localhost:3306/" + bd + "?autoReconnect=true&useSSL=false&useUnicode=true&useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=GMT-3";
    
    public ControladorDeTurnos(String USUARIO,String URL,String PASS){
        
        super(USUARIO,URL,PASS);
          try {
           Class.forName("com.mysql.jdbc.Driver");
           conexion = DriverManager.getConnection(URL,USUARIO,PASS);
                  
       } catch (ClassNotFoundException ex) {
           Logger.getLogger(ControladorDeTurnos.class.getName()).log(Level.SEVERE, null, "problemas al conectar a la bd: clinica");
       } catch (SQLException ex) {
           Logger.getLogger(ControladorDeTurnos.class.getName()).log(Level.SEVERE, null, "problemas al conectar a la bd: clinica");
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
            Logger.getLogger(ControladorDeTurnos.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            try{
                if(null!=sentencia){
                    sentencia.close();
                }
            } catch (SQLException ex) {
                 Logger.getLogger(ControladorDeTurnos.class.getName()).log(Level.SEVERE, null, ex);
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
            Logger.getLogger(ControladorDeTurnos.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
              try{
                  if(null != sentencia){
                      sentencia.close();
                  }
              } catch (SQLException ex) {
                Logger.getLogger(ControladorDeTurnos.class.getName()).log(Level.SEVERE, null, ex);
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
                Logger.getLogger(ControladorDeTurnos.class.getName()).log(Level.SEVERE, null, ex);
            }finally{
                if( conexion != null){
                       try {
                            conexion.close();
                             }       catch (SQLException ex) {
                                      Logger.getLogger(ControladorDeTurnos.class.getName()).log(Level.SEVERE, null, ex);
                                             }
                                            }
                                           }
                                          }
        
    }
    
   
  
   
    public ObservableList<Turno>buscarTodos(){
 
          Statement sentencia = null;
          ResultSet obtencion = null;
        try {
            String sqlBuscarTodos = buscarTodos;
            
            sentencia = getConexion().createStatement();
            obtencion = sentencia.executeQuery(sqlBuscarTodos);
            
            ObservableList<Turno> turnos = FXCollections.observableArrayList();
            
            if(obtencion != null){
                while(obtencion.next()){
                 
                     Turno turno = new Turno();
                   
                   turno.setCodigo(obtencion.getInt(1));
                   turno.setMatricula(obtencion.getInt(2));
                   turno.setNombreMedico(obtencion.getString(3));
                   turno.setApellidoMedico(obtencion.getString(4));
                   turno.setEspecialidadMedico(obtencion.getString(5));
                   turno.setDni(obtencion.getInt(6));
                   turno.setNombrePaciente(obtencion.getString(7));
                   turno.setApellidoPaciente(obtencion.getString(8));
                   turno.setMotivo(obtencion.getString(9));
                   turno.setFechaHora(obtencion.getTimestamp(10).toLocalDateTime());
                    
                    turnos.add(turno);
                    
                }
                return turnos;
            }
        
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDeTurnos.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            if(null != obtencion && null != sentencia){
                try {
                    obtencion.close();
                    sentencia.close();
                } catch (SQLException ex) {
                    Logger.getLogger(ControladorDeTurnos.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        return null;

    }
    public int buscarCuantosPorMatricula(int matricula){

       int auxiliar = 0;
       
       int cantidadTurnos = 0;
       String sql = String.format(buscarCuantosPorMatricula,matricula);
       
       Statement sentenciaCuantos = null;
       
       ResultSet resultado = null;
       
        try {
            sentenciaCuantos = getConexion().createStatement();
            resultado = sentenciaCuantos.executeQuery(sql);
            
            while(resultado.next()){
                auxiliar = resultado.getInt(1);
            }
            cantidadTurnos = auxiliar;
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDeTurnos.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            try{
            if(null != resultado && null != sentenciaCuantos){
              
                    resultado.close();
                    sentenciaCuantos.close();
            }
                } catch (SQLException ex) {
                    Logger.getLogger(ControladorDeTurnos.class.getName()).log(Level.SEVERE, null, ex);
                }
                
            }
        
       
       return cantidadTurnos;
       
   }
   public int buscarCuantosPorDni(int dni){

       int auxiliar = 0;
       
       int cantidadTurnos = 0;
       String sql = String.format(buscarCuantosPorDni,dni);
       
       Statement sentenciaCuantos = null;
       
       ResultSet resultado = null;
       
        try {
            sentenciaCuantos = getConexion().createStatement();
            resultado = sentenciaCuantos.executeQuery(sql);
            
            while(resultado.next()){
                auxiliar = resultado.getInt(1);
            }
            cantidadTurnos = auxiliar;
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDeTurnos.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            try{
            if(null != resultado && null != sentenciaCuantos){
              
                    resultado.close();
                    sentenciaCuantos.close();
            }
                } catch (SQLException ex) {
                    Logger.getLogger(ControladorDeTurnos.class.getName()).log(Level.SEVERE, null, ex);
                }
                
            }
        
       
       return cantidadTurnos;
       
   }
    public int buscarCuantosPorEspecialidad(String especialidad){

       int auxiliar = 0;
       
       int cantidadTurnos = 0;
       String sql = String.format(buscarCuantosPorEspecialidad,especialidad);
       
       Statement sentenciaCuantos = null;
       
       ResultSet resultado = null;
       
        try {
            sentenciaCuantos = getConexion().createStatement();
            resultado = sentenciaCuantos.executeQuery(sql);
            
            while(resultado.next()){
                auxiliar = resultado.getInt(1);
            }
            cantidadTurnos = auxiliar;
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDeTurnos.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            try{
            if(null != resultado && null != sentenciaCuantos){
              
                    resultado.close();
                    sentenciaCuantos.close();
            }
                } catch (SQLException ex) {
                    Logger.getLogger(ControladorDeTurnos.class.getName()).log(Level.SEVERE, null, ex);
                }
                
            }
        
       
       return cantidadTurnos;
       
   }
    public boolean ingresar(Turno turno){

           Statement sentenciaAgregar = null;
        try {
        
                  String SQLAgregar = String.format(ingresar,turno.getCodigo(),turno.getMatricula(),turno.getDni(),turno.getMotivo(),turno.getFechaHora());              
                  sentenciaAgregar = getConexion().createStatement();
                  sentenciaAgregar.execute(SQLAgregar);
               
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDeTurnos.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            
            try{
            if(null != sentenciaAgregar){

                sentenciaAgregar.close();
              }
            }catch (SQLException ex) {
            Logger.getLogger(ControladorDeTurnos.class.getName()).log(Level.SEVERE, null, ex);
        }
        }
          return false;
      } 
    public boolean actualizar(Turno turno){
 
           Statement sentenciaActualizar = null;
        try {
        
                String SQLActualizar = String.format(actualizar,turno.getMotivo(),turno.getFechaHora(),turno.getCodigo(),turno.getMatricula(),turno.getDni());           
                sentenciaActualizar = getConexion().createStatement();
                sentenciaActualizar.execute(SQLActualizar);
               
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDeTurnos.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            
            try{
            if(null != sentenciaActualizar){

                sentenciaActualizar.close();
              }
            }catch (SQLException ex) {
            Logger.getLogger(ControladorDeTurnos.class.getName()).log(Level.SEVERE, null, ex);
        }
        }
          return false;
      }
    public boolean eliminar(int codigo, int matricula, int dni){
        Statement sentenciaEliminar = null;
          try {
            String SQLEliminar = String.format(eliminar, codigo,matricula,dni);
            sentenciaEliminar = getConexion().createStatement();
            sentenciaEliminar.execute(SQLEliminar);
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDeTurnos.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
              if(sentenciaEliminar != null){
                  try {
                      sentenciaEliminar.close();
                  } catch (SQLException ex) {
                      Logger.getLogger(ControladorDeTurnos.class.getName()).log(Level.SEVERE, null, ex);
                  }
              }
          }
        return false;
    }

    public boolean turnoBuscadoPorMedico(int codigo, int matricula, int dni){
        
        
         Statement sentencia = null;
          ResultSet obtencion = null;
        try {
            String sqlBuscarTodos = String.format(buscarTurnoComoMedico, codigo,matricula,dni);
            
            sentencia = getConexion().createStatement();
            obtencion = sentencia.executeQuery(sqlBuscarTodos);
            
            if(obtencion.next()){
                return true;
            }
           
            
        
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDeTurnos.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            if(null != obtencion && null != sentencia){
                try {
                    obtencion.close();
                    sentencia.close();
                } catch (SQLException ex) {
                    Logger.getLogger(ControladorDeTurnos.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        return false;
    }
   
    
    
    
    
    
    
}
    
