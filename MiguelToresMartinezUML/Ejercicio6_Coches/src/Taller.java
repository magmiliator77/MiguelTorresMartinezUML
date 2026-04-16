import java.util.List;

public class Taller {

    private String nombre;
    private String cif;
    private String telefono;
    private String direccion;
    private List<Pieza> piezas;

    public Taller() {
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCif() {
        return this.cif;
    }

    public void setCif(String cif) {
        this.cif = cif;
    }

    public String getTelefono() {
        return this.telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return this.direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public List<Pieza> getPiezas() {
        return this.piezas;
    }

    public void setPiezas(List<Pieza> piezas) {
        this.piezas = piezas;
    }

    public String getDatos() {
        // TODO Auto-generated method stub
        return "";
    }

}
