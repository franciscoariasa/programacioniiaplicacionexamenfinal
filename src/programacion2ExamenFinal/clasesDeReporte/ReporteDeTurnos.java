/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package programacion2ExamenFinal.clasesDeReporte;

import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.view.JasperViewer;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeBaseDeDatos;
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeTurnos;

/**
 *
 * @author F
 */
public class ReporteDeTurnos {
    
    
       String reporteDeTurnos = "/clasesDeReporte/";
    
    String sql;
    
    Map parametrosMapeador = new HashMap();
   
    protected void mostrarReporteDeTurnos(LocalDateTime desde,LocalDateTime hasta){
        try {
            ControladorDeTurnos controladorDeTurnos = new ControladorDeTurnos(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
            InputStream is = getClass().getResourceAsStream(reporteDeTurnos);

            JRDesignQuery jrDesignQuery = new JRDesignQuery();
            jrDesignQuery.setText(sql);

            JasperDesign jasperDesign = JRXmlLoader.load(is);
            jasperDesign.setQuery(jrDesignQuery);

            JasperReport jasperReport = JasperCompileManager.compileReport(jasperDesign);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parametrosMapeador, controladorDeTurnos.getConexion());
            JasperViewer.viewReport(jasperPrint,false);

        } catch (JRException ex) {
            Logger.getLogger(ReporteDeMedicos.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
}
