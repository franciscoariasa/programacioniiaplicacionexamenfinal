
package programacion2ExamenFinal.clasesDeModelo;

import java.time.LocalTime;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import programacion2ExamenFinal.utils.AdaptadorHoraLocal;

public class HorarioDeTrabajo {
    
    private IntegerProperty matricula;
    private StringProperty diaDeTrabajo;
    private ObjectProperty<LocalTime>horaDeEntrada;
    private ObjectProperty<LocalTime>horaDeSalida;
    
    public HorarioDeTrabajo(){
        this(0,null,null,null);
    }
    public HorarioDeTrabajo(int matricula,String diaDeTrabajo,LocalTime horaEntrada,LocalTime horaDeSalida){
        this.matricula = new SimpleIntegerProperty(matricula);
        this.diaDeTrabajo = new SimpleStringProperty(diaDeTrabajo);
        this.horaDeEntrada = new SimpleObjectProperty<LocalTime>(horaEntrada);
        this.horaDeSalida = new SimpleObjectProperty<LocalTime>(horaDeSalida);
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
    public StringProperty diaDeTrabajoProperty(){
        return diaDeTrabajo;
    }
    public String getDiaDeTrabajo(){
        return diaDeTrabajo.get();
    }
    public void setDiaDeTrabajo(String diaDeTrabajo){
        this.diaDeTrabajo.set(diaDeTrabajo);
    }
    @XmlJavaTypeAdapter(AdaptadorHoraLocal.class)
   public LocalTime getHoraDeEntrada(){
       return horaDeEntrada.get();
   }  
   public void setHoraDeEntrada(LocalTime horaDeEntrada){
       this.horaDeEntrada.set(horaDeEntrada);
   }
   public ObjectProperty<LocalTime> horaDeEntradaProperty(){
       return horaDeEntrada;
   }
   @XmlJavaTypeAdapter(AdaptadorHoraLocal.class)
   public LocalTime getHoraDeSalida(){
       return horaDeSalida.get();
   }
   public void setHoraDeSalida(LocalTime horaDeSalida){
       this.horaDeSalida.set(horaDeSalida);
   }
   public ObjectProperty<LocalTime> horaDeSalidaProperty(){
       return horaDeSalida;
   }
   
}
