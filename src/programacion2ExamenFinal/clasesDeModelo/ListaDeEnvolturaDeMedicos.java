
package programacion2ExamenFinal.clasesDeModelo;

import java.util.List;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "medicos")
public class ListaDeEnvolturaDeMedicos {
    
    
    private List<Medico> medicos;

    @XmlElement(name = "medico")
    public List<Medico> getMedicos() {
        return medicos;
    }

    public void setMedicos(List<Medico> medicos) {
        this.medicos = medicos;
    }
    
}
