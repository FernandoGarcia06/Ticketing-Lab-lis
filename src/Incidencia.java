
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

public class Incidencia {
    
    private int id;
    private String descripcion;
    private String tipo;
    private String estado;
    private String prioridad;
    private Equipo equipo;
    private Usuario reportante;
    private Tecnico tecnicoAsignado;
    private LocalDateTime fechaCreacion;
    private LocalDateTime ultimoCambio;
    private List<HistorialIncidencia> historial;

    public Incidencia(int id,String descripcion,String prioridad,String tipo,Equipo equipo,Usuario reportante) {

        this.id= id;
        this.descripcion= descripcion;
        this.tipo = tipo;
        this.prioridad= prioridad;
        this.equipo= equipo;
        this.reportante= reportante;

        
        this.estado = "ABIERTA";                
        this.fechaCreacion = LocalDateTime.now();
        this.ultimoCambio = this.fechaCreacion;
        this.historial = new ArrayList<>();

         agregarHistorial(new HistorialIncidencia(
                fechaCreacion,
                estado,         
                "Incidencia creada"
        ));

        
    }

        //Registrar los cambios en el historial
     public void registrarCambio(String nuevoEstado, String nota) {
        this.estado = nuevoEstado;
        this.ultimoCambio = LocalDateTime.now();




        HistorialIncidencia h = new HistorialIncidencia(
                this.ultimoCambio,
                this.estado,
                nota
        );
        agregarHistorial(h);
    }
                //Sobrecarga

    public void cambiarPrioridad(String nuevaPrioridad, String nota) {
        this.prioridad = nuevaPrioridad;
        this.ultimoCambio = LocalDateTime.now();

        HistorialIncidencia h = new HistorialIncidencia(
                this.ultimoCambio,
                this.estado, 
                "Cambio de prioridad a " + nuevaPrioridad + ". " + nota
        );
        agregarHistorial(h);
    }




        //Obtencion de lo ultimo registrado en el historial

      public HistorialIncidencia getUltimoHistorial() {
        if (historial.isEmpty()) {
            return null;
        }
        return historial.get(historial.size() - 1);

    }




    public void agregarHistorial(HistorialIncidencia h) {
        this.historial.add(h);
    }



        // Asignartecnico
    public void asignarTecnico(Tecnico tecnico, String nota) {
        this.tecnicoAsignado = tecnico;
        this.ultimoCambio = LocalDateTime.now();

        if (tecnico != null) {
            tecnico.asignarIncidencia(this);
        }

        HistorialIncidencia h = new HistorialIncidencia(
                this.ultimoCambio,
                this.estado,
                "Técnico asignado: " + tecnico.getNombre() + ". " + nota
        );
        agregarHistorial(h);
    }

    public Tecnico getTecnicoAsignado() {
        return tecnicoAsignado;
    }


    public int getId() {
        return id; 
    }

    public String getDescripcion(){
        return descripcion;
    } 

    public String getTipo(){
        return tipo;
    }

     public String getEstado(){
        return estado;
    }

    public String getPrioridad(){
        return prioridad;
    }

    public Equipo getEquipo(){
        return equipo;
    }

     public Usuario getReportante(){
        return reportante;
    }

        //Ver todo el historial
    public List<HistorialIncidencia> getHistorial() {
        return historial;

    }
  //ver el ultimo cambio de la incidencia

    public LocalDateTime getUltimoCambio() {
    return ultimoCambio;
}


    
    public String toString(){
        return
        "Incidencia: " + id +
        "\n Del equipo: " + equipo.getIdEquipo() +
        "\n Problema de tipo: " + tipo +
        "\n Descripcion: " + descripcion +
        "\n Prioridad: " + prioridad +
        "\n Estado de la incidencia: " + estado +
        "\n Reporta: " + reportante.getNombre();

    }



}
