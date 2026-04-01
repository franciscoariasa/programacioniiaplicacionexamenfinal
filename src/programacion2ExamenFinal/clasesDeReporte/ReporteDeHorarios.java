/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package programacion2ExamenFinal.clasesDeReporte;

import java.io.InputStream;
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
import programacion2ExamenFinal.controladoresDeEntidades.ControladorDeHorariosDeTrabajo;

/**
 *
 * @author F
 */
public class ReporteDeHorarios {
    
    String reporteDeHorarios = "/clasesDeReporte/";
    
    String sql;
    
    Map parametrosMapeador = new HashMap();
   
    protected void mostrarReporteDeHorarios(){
        try {
            ControladorDeHorariosDeTrabajo controladorDeHorariosDeTrabajo = new ControladorDeHorariosDeTrabajo(ControladorDeBaseDeDatos.getUSUARIO(),ControladorDeBaseDeDatos.getURL(),ControladorDeBaseDeDatos.getPASS());
            InputStream is = getClass().getResourceAsStream(reporteDeHorarios);

            JRDesignQuery jrDesignQuery = new JRDesignQuery();
            jrDesignQuery.setText(sql);

            JasperDesign jasperDesign = JRXmlLoader.load(is);
            jasperDesign.setQuery(jrDesignQuery);

            JasperReport jasperReport = JasperCompileManager.compileReport(jasperDesign);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parametrosMapeador, controladorDeHorariosDeTrabajo.getConexion());
            JasperViewer.viewReport(jasperPrint,false);

        } catch (JRException ex) {
            Logger.getLogger(ReporteDeHorarios.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
}
