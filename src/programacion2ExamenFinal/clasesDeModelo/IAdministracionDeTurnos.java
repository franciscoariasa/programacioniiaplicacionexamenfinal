/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package programacion2ExamenFinal.clasesDeModelo;

/**
 *
 * @author F
 */
public interface IAdministracionDeTurnos {
    
 
    boolean modificarTurno(Turno turno);
    
    boolean cancelarTurno(int codigo, int matricula, int dni);
}
