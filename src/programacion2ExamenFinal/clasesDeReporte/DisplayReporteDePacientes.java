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
public class DisplayReporteDePacientes extends ReporteDePacientes{
    
      public void mostrarPacientes() {
        reporteDePacientes = "reporteDePacientes.jrxml";
        sql = "SELECT * FROM `pacientes`";
        mostrarReporteDePacientes();
    }
}
