import java.util.List;

public class Sala {

    private int numero;
    private Multicine multicine;
    private List<Asiento> asientos;
    private Pelicula pelicula;

    public Sala() {
    }

    public int getNumero() {
        return this.numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public Multicine getMulticine() {
        return this.multicine;
    }

    public void setMulticine(Multicine multicine) {
        this.multicine = multicine;
    }

    public List<Asiento> getAsientos() {
        return this.asientos;
    }

    public void setAsientos(List<Asiento> asientos) {
        this.asientos = asientos;
    }

    public Pelicula getPelicula() {
        return this.pelicula;
    }

    public void setPelicula(Pelicula pelicula) {
        this.pelicula = pelicula;
    }

    public void visualizarSala() {
        // TODO Auto-generated method stub
    }

    public void asignarPelicula() {
        // TODO Auto-generated method stub
    }

}
