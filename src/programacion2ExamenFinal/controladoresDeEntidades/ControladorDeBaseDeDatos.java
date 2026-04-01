/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package programacion2ExamenFinal.controladoresDeEntidades;


import java.sql.Connection;


public abstract class ControladorDeBaseDeDatos {
    
  /* private final String usuario= "root";
    
   private final String pass = "francisco";
    
   private final String bd= "clinica";
    
   private final String url = "jdbc:mysql://localhost:3306/" + bd + "?autoReconnect=true&useSSL=false&useUnicode=true&useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=GMT-3";
   
    */
    protected static final String USUARIO = "root";
    
    protected static final String PASS = "francisco";
    
    protected static final String URL = "jdbc:mysql://localhost:3306/clinica?autoReconnect=true&useSSL=false&useUnicode=true&useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=GMT-3";
 
    public ControladorDeBaseDeDatos(String USUARIO,String PASS,String URL){
        
        USUARIO = ControladorDeBaseDeDatos.USUARIO;
        
        PASS = ControladorDeBaseDeDatos.PASS;
        
        URL = ControladorDeBaseDeDatos.URL;
        /*
        
       try {
           Class.forName("com.mysql.jdbc.Driver");
           conexion = DriverManager.getConnection(url, usuario, pass);
                  
       } catch (ClassNotFoundException ex) {
           Logger.getLogger(ControladorDeBaseDeDatos.class.getName()).log(Level.SEVERE, null, "problemas al conectar a la bd: clinica");
       } catch (SQLException ex) {
           Logger.getLogger(ControladorDeBaseDeDatos.class.getName()).log(Level.SEVERE, null, "problemas al conectar a la bd: clinica");
       }
*/
        
        
    }
    public abstract Connection getConexion();
    
    public abstract void setConexion(Connection conexion);
    
    public abstract boolean borrarTabla();
    
    public abstract boolean crearTabla();
   
    public abstract void desconectarse();
    
    public static final String getUSUARIO(){
        return USUARIO;
    }
    public static final String getURL(){
        return URL;
    }
    public static final String getPASS(){
        return PASS;
    }
}
