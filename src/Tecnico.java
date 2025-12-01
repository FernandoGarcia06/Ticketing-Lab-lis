import java.util.ArrayList;
import java.util.List;

public class Tecnico extends Usuario {
    private List<Incidencia> incidenciasAsignadas;

    public Tecnico(String nombre, String tipoUsuario){
        super(nombre, tipoUsuario);
        this.incidenciasAsignadas = new ArrayList<>();
    }

    public List<Incidencia> getIncidenciasAsignadas() {
        return incidenciasAsignadas;
    }

    public void asignarIncidencia(Incidencia incidencia) {
        if (incidencia != null) {
            incidenciasAsignadas.add(incidencia);
        }
    }

    public int contarIncidenciasAsignadas() {
        return incidenciasAsignadas.size();
    }

   
    public String toString() {
        return "TECNICO:  " + getNombre() +  "\n  Incidencias asignadas:  " + contarIncidenciasAsignadas() ;
    }
}
