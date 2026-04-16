import java.util.List;

public class Tutor extends Persona {

    private String cedula;
    private List<Alumno> hijos;

    public Tutor() {
    }

    public String getCedula() {
        return this.cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public List<Alumno> getHijos() {
        return this.hijos;
    }

    public void setHijos(List<Alumno> hijos) {
        this.hijos = hijos;
    }

}
