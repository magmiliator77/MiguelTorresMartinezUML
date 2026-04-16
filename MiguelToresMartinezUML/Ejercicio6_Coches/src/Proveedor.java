import java.util.List;

public class Proveedor {

    private String nombre;
    private String telefono;
    private String direccion;
    private List<Pieza> piezas;

    public Proveedor() {
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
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

    public String getDatosContacto() {
        // TODO Auto-generated method stub
        return "";
    }

}
