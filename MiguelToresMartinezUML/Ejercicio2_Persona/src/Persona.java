import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Persona {
    private String nombre;
    private String apellido1;
    private String apellido2;
    private Date fechaNacimiento;
    private char sexo;
    private String numIdentificacion;
    private List<PuestoTrabajo> puestos;

    public Persona(String nombre, String apellido1, String apellido2,
                   Date fechaNacimiento, char sexo, String numIdentificacion) {
        this.nombre = nombre;
        this.apellido1 = apellido1;
        this.apellido2 = apellido2;
        this.fechaNacimiento = fechaNacimiento;
        this.sexo = sexo;
        this.numIdentificacion = numIdentificacion;
        this.puestos = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public String getApellido1() { return apellido1; }
    public String getApellido2() { return apellido2; }
    public Date getFechaNacimiento() { return fechaNacimiento; }
    public char getSexo() { return sexo; }
    public String getNumIdentificacion() { return numIdentificacion; }
    public List<PuestoTrabajo> getPuestos() { return puestos; }

    public void anadirPuesto(PuestoTrabajo p) {
        this.puestos.add(p);
    }
}
