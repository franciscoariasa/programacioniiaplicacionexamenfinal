/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package programacion2ExamenFinal.clasesDeModelo;

import java.time.LocalDateTime;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import programacion2ExamenFinal.utils.AdaptadorFechaHoraLocal;

/**
 *
 * @author F
 */
public class Turno {
    
    private IntegerProperty codigo;
    private IntegerProperty matricula;
    private StringProperty nombreMedico;
    private StringProperty apellidoMedico;
    private StringProperty especialidadMedico;
    private IntegerProperty dni;
    private StringProperty nombrePaciente;
    private StringProperty apellidoPaciente;
    private StringProperty motivo;
    private ObjectProperty<LocalDateTime>fechaHora;

    public Turno(){
        this(0,0,0,null);
    }
    public Turno(int codigo,int matricula,int dni,String especialidadMedico){
        this.codigo = new SimpleIntegerProperty(codigo);
        this.matricula = new SimpleIntegerProperty(matricula);
        this.nombreMedico = new SimpleStringProperty("");
        this.apellidoMedico = new SimpleStringProperty("");
        this.especialidadMedico = new SimpleStringProperty(especialidadMedico);
        this.dni = new SimpleIntegerProperty(dni);
        this.nombrePaciente = new SimpleStringProperty("");
        this.apellidoPaciente = new SimpleStringProperty("");
        this.motivo = new SimpleStringProperty("");
        this.fechaHora = new SimpleObjectProperty<LocalDateTime>();
    }
    
    public IntegerProperty codigoProperty(){
        return codigo;
    }
    public int getCodigo(){
        return codigo.get();
    }
    public void setCodigo(int codigo){
        this.codigo.set(codigo);
    }
     public IntegerProperty matriculaProperty(){
        return matricula;
    }
    public int getMatricula(){
        return matricula.get();
    }
    public void setMatricula(int matricula){
        this.matricula.set(matricula);
    }
    public StringProperty nombreMedicoProperty(){
        return nombreMedico;
    }
    public String getNombreMedico(){
        return nombreMedico.get();
    }
    public void setNombreMedico(String nombreMedico){
        this.nombreMedico.set(nombreMedico);
    }
      public StringProperty apellidoMedicoProperty(){
        return apellidoMedico;
    }
    public String getApellidoMedico(){
        return apellidoMedico.get();
    }
    public void setApellidoMedico(String apellidoMedico){
        this.apellidoMedico.set(apellidoMedico);
    }
    public StringProperty especialidadMedicoProperty(){
             return especialidadMedico;
    }
    public String getEspecialidadMedico(){
        return especialidadMedico.get();
    }
    public void setEspecialidadMedico(String especialidadMedico){
        this.especialidadMedico.set(especialidadMedico);
    }
     public IntegerProperty dniProperty(){
        return dni;
    }
    public int getDni(){
        return dni.get();
    }
    public void setDni(int dni){
        this.dni.set(dni);
    }
      public StringProperty nombrePacienteProperty(){
        return nombrePaciente;
    }
    public String getNombrePaciente(){
        return nombrePaciente.get();
    }
    public void setNombrePaciente(String nombrePaciente){
        this.nombrePaciente.set(nombrePaciente);
    }
        public StringProperty apellidoPacienteProperty(){
        return apellidoPaciente;
    }
    public String getApellidoPaciente(){
        return apellidoPaciente.get();
    }
    public void setApellidoPaciente(String apellidoPaciente){
        this.apellidoPaciente.set(apellidoPaciente);
    }
     public StringProperty motivoProperty(){
        return motivo;
    }
    public String getMotivo(){
        return motivo.get();
    }
    public void setMotivo(String motivo){
        this.motivo.set(motivo);
    }
    
   @XmlJavaTypeAdapter(AdaptadorFechaHoraLocal.class) 
    public LocalDateTime getFechaHora(){
        return fechaHora.get();
    }
    public void setFechaHora(LocalDateTime fechaHora){
        this.fechaHora.set(fechaHora);
    }
    public ObjectProperty<LocalDateTime> fechaHoraProperty(){
    return fechaHora;
}
}
