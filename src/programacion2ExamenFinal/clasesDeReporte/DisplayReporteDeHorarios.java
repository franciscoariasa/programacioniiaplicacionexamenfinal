/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package programacion2ExamenFinal.clasesDeReporte;

/**
 *
 * @author F
 */
public class DisplayReporteDeHorarios extends ReporteDeHorarios{
    
     public void mostrarHorariosDeTrabajo() {
        reporteDeHorarios = "reporteDeHorariosDeTrabajo.jrxml";
        sql = "SELECT * FROM `horariosdetrabajo`";
        mostrarReporteDeHorarios();
    }
}
