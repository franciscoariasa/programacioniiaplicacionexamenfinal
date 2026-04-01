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
import org.apache.commons.codec.digest.DigestUtils;
import programacion2ExamenFinal.clasesDeModelo.Usuario;

/**
 *
 * @author F
 */
public final class ControladorDeUsuarios extends ControladorDeBaseDeDatos{

    private Connection conexion = null;
    
    private String borrarTabla = "DROP TABLE IF EXISTS `usuarios`";
    private String crearTabla = "CREATE TABLE IF NOT EXISTS `usuarios` (`id` int(11) NOT NULL AUTO_INCREMENT, `usuario` varchar(30) NOT NULL, `contrasenia` varchar(45) NOT NULL, `esAdmin` boolean NOT NULL,PRIMARY KEY(`id`))";
    private String buscarPorId = "SELECT `id` FROM `usuarios` WHERE `id`= %s";
    private String buscarTodos = "SELECT * FROM `usuarios`";
    private String registrarse = "INSERT INTO `usuarios`(`id`,`usuario`,`contrasenia`,`esAdmin`) VALUES (%s,'%s','%s',%s)";
    private String cambiarContrasenia = "UPDATE `usuarios` SET `contrasenia`= '%s' WHERE `id`= %s";
    private String darseDeBaja = "DELETE FROM `usuarios` WHERE `id`= %s AND `contrasenia`='%s'";
    
    private final String usuario= "root";
    
   private final String pass = "francisco";
    
   private final String bd= "clinica";
    
   private final String url = "jdbc:mysql://localhost:3306/" + bd + "?autoReconnect=true&useSSL=false&useUnicode=true&useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=GMT-3";
    
    
    
    public ControladorDeUsuarios(String USUARIO,String URL,String PASS){
        
        super(USUARIO,URL,PASS);
         try {
           Class.forName("com.mysql.jdbc.Driver");
           conexion = DriverManager.getConnection(URL,USUARIO,PASS);
                  
       } catch (ClassNotFoundException ex) {
           Logger.getLogger(ControladorDeUsuarios.class.getName()).log(Level.SEVERE, null, "problemas al conectar a la bd: clinica");
       } catch (SQLException ex) {
           Logger.getLogger(ControladorDeUsuarios.class.getName()).log(Level.SEVERE, null, "problemas al conectar a la bd: clinica");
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
            Logger.getLogger(ControladorDeUsuarios.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            try{
                if(null != sentencia){
                    sentencia.close();
                }
            }   catch (SQLException ex) {
                    Logger.getLogger(ControladorDeUsuarios.class.getName()).log(Level.SEVERE, null, ex);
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
            Logger.getLogger(ControladorDeUsuarios.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
              try{
                  if(null != sentencia){
                      sentencia.close();
                  }
              } catch (SQLException ex) {
                Logger.getLogger(ControladorDeUsuarios.class.getName()).log(Level.SEVERE, null, ex);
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
                Logger.getLogger(ControladorDeUsuarios.class.getName()).log(Level.SEVERE, null, ex);
            }finally{
                if( conexion != null){
                    try {
                        conexion.close();
                    } catch (SQLException ex) {
                        Logger.getLogger(ControladorDeUsuarios.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
            }
        }
        
    }
   
    public boolean registrarse(Usuario u) throws SQLException {

        Statement sentencia = null;
        String contraseniaEncriptadaConMd5 = DigestUtils.md5Hex(u.getContrasenia());
        try {
           
            String SQL = String.format(registrarse, u.getId(), u.getUsuario(), contraseniaEncriptadaConMd5, u.getEsAdmin());
            sentencia = getConexion().createStatement();
            sentencia.execute(SQL);
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDeUsuarios.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            try{
            if(null != sentencia){
                sentencia.close();
        }
            }catch(SQLException ex){
                Logger.getLogger(ControladorDeUsuarios.class.getName()).log(Level.SEVERE, null, ex);
            }
                
        }
        return false;
 
      }
    public boolean buscarPorId(int id){
        
        Statement sentencia = null;
        
        ResultSet obtencion = null;
        
        boolean resultado = false;

        try {
              String sql = String.format(buscarPorId, id);
            sentencia = conexion.createStatement();
            obtencion = sentencia.executeQuery(sql);
            
            if(obtencion.next()){
                return true;
            }
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDeUsuarios.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            if(null != obtencion && null != sentencia){
                try {
                    obtencion.close();
                    sentencia.close();
                } catch (SQLException ex) {
                    Logger.getLogger(ControladorDeUsuarios.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        return false;
    }

    public ObservableList<Usuario> buscarTodos(){
          
          Statement sentencia = null;
          ResultSet obtencion = null;
        try {
            String sqlBuscarTodos = buscarTodos;
            
            sentencia = getConexion().createStatement();
            obtencion = sentencia.executeQuery(sqlBuscarTodos);
            
            ObservableList<Usuario> usuarios = FXCollections.observableArrayList();
            
            if(obtencion != null){
                while(obtencion.next()){
                    Usuario usuario = new Usuario();
                   
                    usuario.setId(obtencion.getInt(1));
                    usuario.setUsuario(obtencion.getString(2));
                    usuario.setContrasenia(obtencion.getString(3));
                    usuario.setEsAdmin(obtencion.getBoolean(4));
                    
                    usuarios.add(usuario);
                    
                    
                }
                return usuarios;
            }
        
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDeUsuarios.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            if(null != obtencion && null != sentencia){
                try {
                    obtencion.close();
                    sentencia.close();
                } catch (SQLException ex) {
                    Logger.getLogger(ControladorDeUsuarios.class.getName()).log(Level.SEVERE, null, ex);
                } 
            }
        }
                return null;
        }
        
        
    
        public boolean cambiarContrasenia(Usuario u){

            String contraseniaEncriptada = DigestUtils.md5Hex(u.getContrasenia());
        
          String SQL = String.format(cambiarContrasenia,contraseniaEncriptada,u.getId());
          
          Statement sentencia = null;
          

        try {

           if(buscarPorId(u.getId())){
               
                        sentencia = getConexion().createStatement();
                         sentencia.execute(SQL); 
                          Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
                         alerta.setContentText("Se ha actualizado la contraseña correctamente");
                         alerta.initStyle(StageStyle.UNDECORATED);
                          alerta.showAndWait();
     
           }
           else{
                 Alert alerta = new Alert(Alert.AlertType.ERROR);
                        alerta.setTitle("Error");
                        alerta.setHeaderText("no se encontró el id");
                        alerta.initStyle(StageStyle.UNDECORATED);
                        alerta.showAndWait(); 
           }

            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDeUsuarios.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            if(null != sentencia ){
                try {
                    sentencia.close();
                } catch (SQLException ex) {
                    Logger.getLogger(ControladorDeUsuarios.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
       
          return false;
      }

         public boolean darseDeBaja(int id,String contrasenia){
       
          Statement sentencia = null;
          
          String contraseniaEncriptada = DigestUtils.md5Hex(contrasenia);

          try {
            String SQL = String.format(darseDeBaja, id,contraseniaEncriptada);
            
            if(buscarPorId(id)){
                 sentencia = getConexion().createStatement();
                 sentencia.execute(SQL);
                 Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
                 alerta.setContentText("usuario eliminado exitosamente");
                 alerta.initStyle(StageStyle.UNDECORATED);
                 alerta.showAndWait();
            }
            else{
                Alert alerta = new Alert(Alert.AlertType.ERROR);
                alerta.setTitle("error");
                alerta.setContentText("usuario no encontrado o usuario y/o contraseña incorrectos");
                alerta.initStyle(StageStyle.UNDECORATED);
                alerta.showAndWait();
            }
           
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ControladorDeUsuarios.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
              if(null != sentencia){
                  try {
                      sentencia.close();
                  } catch (SQLException ex) {
                      Logger.getLogger(ControladorDeUsuarios.class.getName()).log(Level.SEVERE, null, ex);
                  }
              }
          }
        return false;
      }
     public boolean verificarUsuario(String usuario,String contrasenia){
         boolean resultado = false;
       
         Statement sentencia = null;
         ResultSet obtencion = null;
         try {
         String contraseniaEncriptada = DigestUtils.md5Hex(contrasenia);
            sentencia = conexion.createStatement();
            obtencion = sentencia.executeQuery("SELECT `usuario`,`contrasenia` FROM `usuarios` WHERE `usuario`='" + usuario + "' AND `contrasenia`='" + contraseniaEncriptada + "'");
          //  if ((usuario.equals(obtencion.getString("usuario"))) && (contraseniaEncriptada.equals(obtencion.getString("contrasenia")))) {
           if(obtencion.next()){
                resultado = true;
            } else {
                resultado = false;
           }
        } catch (SQLException e) {
       Logger.getLogger(ControladorDeUsuarios.class.getName()).log(Level.SEVERE, null, e);
        }finally{
             try{
                 if(null != obtencion && null != sentencia){
                 obtencion.close();
                 sentencia.close();
                 }
             } catch (SQLException ex) {
                 Logger.getLogger(ControladorDeUsuarios.class.getName()).log(Level.SEVERE, null, ex);
             }
         }
        return resultado;
    }

   /*  public boolean verificarPermisos(String usuario, boolean privilegios){
         boolean resultado = false;
       
         Statement sentencia = null;
         ResultSet obtencion = null;
         try {
            sentencia = conexion.createStatement();
            obtencion = sentencia.executeQuery("SELECT * FROM `usuarios` WHERE `usuario`='" + usuario + "' AND `esAdmin`=" +privilegios+ "");
          //  if ((usuario.equals(obtencion.getString("usuario"))) && (contraseniaEncriptada.equals(obtencion.getString("contrasenia")))) {
           if(obtencion.next()){
                resultado = true;
            } else {
                resultado = false;
           }
        } catch (SQLException e) {
       Logger.getLogger(ControladorDeUsuarios.class.getName()).log(Level.SEVERE, null, e);
        }finally{
             try{
                 if(null != obtencion && null != sentencia){
                 obtencion.close();
                 sentencia.close();
                 }
             } catch (SQLException ex) {
                 Logger.getLogger(ControladorDeUsuarios.class.getName()).log(Level.SEVERE, null, ex);
             }
         }
        return resultado;
    }
*/
     public boolean verificarPermiso(String usuario,String contrasenia){
         
         
            boolean resultado = false;
       
         Statement sentencia = null;
         ResultSet obtencion = null;
         try {
         String contraseniaEncriptada = DigestUtils.md5Hex(contrasenia);
            sentencia = conexion.createStatement();
            obtencion = sentencia.executeQuery("SELECT `esAdmin` FROM `usuarios` WHERE `usuario`='" + usuario + "' AND `contrasenia`='" + contraseniaEncriptada + "'");
          
            
         if (obtencion.next() && obtencion.getBoolean("esAdmin") == true) {
             resultado = true;

         }
         else{
             resultado = false;
         }
         
        } catch (SQLException e) {
       Logger.getLogger(ControladorDeUsuarios.class.getName()).log(Level.SEVERE, null, e);
        }finally{
             try{
                 if(null != obtencion && null != sentencia){
                 obtencion.close();
                 sentencia.close();
                 }
             } catch (SQLException ex) {
                 Logger.getLogger(ControladorDeUsuarios.class.getName()).log(Level.SEVERE, null, ex);
             }
         }
    
         return resultado;
     }
   
}


    
    

    
    

