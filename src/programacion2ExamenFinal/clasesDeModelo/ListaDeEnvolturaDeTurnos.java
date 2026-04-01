
package programacion2ExamenFinal.clasesDeModelo;

import java.util.List;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "turnos")
public class ListaDeEnvolturaDeTurnos {
    
    
    private List<Turno> turnos;

    @XmlElement(name = "turno")
    public List<Turno> getTurnos() {
        return turnos;
    }

    public void setTurnos(List<Turno> turnos) {
        this.turnos = turnos;
    }
}
