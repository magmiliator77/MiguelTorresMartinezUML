import java.util.List;

public class Profesor extends Persona {

    private String dni;
    private List<Grupo> grupos;

    public Profesor() {
    }

    public String getDni() {
        return this.dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public List<Grupo> getGrupos() {
        return this.grupos;
    }

    public void setGrupos(List<Grupo> grupos) {
        this.grupos = grupos;
    }

}
