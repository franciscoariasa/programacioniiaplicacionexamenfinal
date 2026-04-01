
package programacion2ExamenFinal.clasesDeModelo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeBaseDeDatos;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeTurnos;


public class CodigoAutoIncremental {
    
    
    
     public int codigoAutoIncremental (){
        int codigo = 1;
        
        PreparedStatement ps = null;
        ResultSet rs = null;
        ControladorDeTurnos controlador = new ControladorDeTurnos(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
        try {
            ps = controlador.getConexion().prepareStatement("SELECT MAX(`codigo`) FROM `turnos`");
            rs = ps.executeQuery();
            
            while (rs.next()){
                codigo = rs.getInt(1) + 1;
            }
        }catch (Exception e){
           JOptionPane.showMessageDialog(null,"Error al incrementar" + e.getMessage());
        }finally{
            try{
                if(null != rs && null != ps){
                    rs.close();
                    ps.close();
                }
            } catch (SQLException ex) {
                Logger.getLogger(CodigoAutoIncremental.class.getName()).log(Level.SEVERE, null, ex);
            }
       
        }
        
        
     return codigo;
    }
    
}
