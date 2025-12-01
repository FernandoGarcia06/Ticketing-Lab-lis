import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class HistorialIncidencia {
    private LocalDateTime fechaHora;
    private String estado;
    
    private String nota;
    

    public HistorialIncidencia(LocalDateTime fechaHora, String estado, String nota) {
        this.estado = estado;
        this.fechaHora = fechaHora;
        this.nota = nota;
        
    }

    public LocalDateTime getFechaHora(){
        return fechaHora;
    }

    public String getEstado(){
        return estado;
    }

    public String getNota(){
        return nota;
    }


    public String toString(){
        String fecha = fechaHora.format(DateTimeFormatter.ofPattern("yyyy-MM-dd  HH:mm"));
        
        return fecha + "  Estado: " + estado  + "  Nota: " + nota;
    }

    

    
}
