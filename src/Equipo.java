public class Equipo {
    private int idEquipo;
    

    public Equipo(int idEquipo){
        this.idEquipo = idEquipo;
        
    }

    public int getIdEquipo(){
        return idEquipo;
    }

    public String toString(){
        return "Equipo ID: " + idEquipo;
    }
    
}
