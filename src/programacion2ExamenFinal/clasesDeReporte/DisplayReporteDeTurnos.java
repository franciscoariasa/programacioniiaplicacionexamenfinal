/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package programacion2ExamenFinal.clasesDeReporte;

import java.time.LocalDateTime;

/**
 *
 * @author F
 */
public class DisplayReporteDeTurnos extends ReporteDeTurnos{
    
      public void mostrarTurnos(LocalDateTime fechaDesde,LocalDateTime fechaHasta) {
        reporteDeTurnos = "reporteDeTurnos.jrxml";
        sql = "SELECT T.codigo AS `codigo`,T.matricula AS `matricula`,M.nombre AS `nombreMedico`,M.apellido AS `apellidoMedico`,M.especialidad AS `especialidadMedico`,T.dni AS `dni`,P.nombre AS `nombrePaciente`,P.apellido AS `apellidoPaciente`,T.motivo AS `motivo`,T.fechaHora AS `fechaHora` FROM `turnos` AS T INNER JOIN `medicos` AS M ON T.matricula = M.matricula INNER JOIN `pacientes` AS P ON T.dni = P.dni WHERE `fechaHora` >='" + fechaDesde + "' AND `fechaHora` <='" + fechaHasta + "' ORDER BY `fechaHora`";
        mostrarReporteDeTurnos(fechaDesde,fechaHasta);
    }
    
}
