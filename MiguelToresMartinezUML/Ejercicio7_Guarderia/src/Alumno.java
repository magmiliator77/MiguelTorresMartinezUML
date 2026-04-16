import java.util.Date;
import java.sql.Time;
import java.util.List;

public class Alumno {

    private String nombre;
    private String apellidos;
    private Date fechaNacimiento;
    private Time horaEntrada;
    private Time horaSalida;
    private Grupo grupo;
    private List<Tutor> tutores;

    public Alumno() {
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return this.apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public Date getFechaNacimiento() {
        return this.fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public Time getHoraEntrada() {
        return this.horaEntrada;
    }

    public void setHoraEntrada(Time horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    public Time getHoraSalida() {
        return this.horaSalida;
    }

    public void setHoraSalida(Time horaSalida) {
        this.horaSalida = horaSalida;
    }

    public Grupo getGrupo() {
        return this.grupo;
    }

    public void setGrupo(Grupo grupo) {
        this.grupo = grupo;
    }

    public List<Tutor> getTutores() {
        return this.tutores;
    }

    public void setTutores(List<Tutor> tutores) {
        this.tutores = tutores;
    }

    public String getHorarios() {
        // TODO Auto-generated method stub
        return "";
    }

    public String getTelefonoTutor() {
        // TODO Auto-generated method stub
        return "";
    }

}
