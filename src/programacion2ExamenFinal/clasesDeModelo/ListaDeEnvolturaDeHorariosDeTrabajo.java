
package programacion2ExamenFinal.clasesDeModelo;

import java.util.List;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "horariosDeTrabajo")
public class ListaDeEnvolturaDeHorariosDeTrabajo {

      private List<HorarioDeTrabajo> horariosDeTrabajo;

    @XmlElement(name = "horarioDeTrabajo")
    public List<HorarioDeTrabajo> getHorariosDeTrabajo() {
        return horariosDeTrabajo;
    }

    public void setHorariosDeTrabajo(List<HorarioDeTrabajo> horariosDeTrabajo) {
        this.horariosDeTrabajo = horariosDeTrabajo;
    }
    
    
    
    
}
