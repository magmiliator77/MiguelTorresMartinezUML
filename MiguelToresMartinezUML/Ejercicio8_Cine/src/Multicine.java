import java.util.List;

public class Multicine {

    private String nombre;
    private double precioPreferente;
    private double precioNoPreferente;
    private List<Sala> salas;

    public Multicine() {
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioPreferente() {
        return this.precioPreferente;
    }

    public void setPrecioPreferente(double precioPreferente) {
        this.precioPreferente = precioPreferente;
    }

    public double getPrecioNoPreferente() {
        return this.precioNoPreferente;
    }

    public void setPrecioNoPreferente(double precioNoPreferente) {
        this.precioNoPreferente = precioNoPreferente;
    }

    public List<Sala> getSalas() {
        return this.salas;
    }

    public void setSalas(List<Sala> salas) {
        this.salas = salas;
    }

    public void cambiarPrecioPreferente() {
        // TODO Auto-generated method stub
    }

    public void cambiarPrecioNoPreferente() {
        // TODO Auto-generated method stub
    }

}
