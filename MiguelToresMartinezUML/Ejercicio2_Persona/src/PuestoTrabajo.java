import java.util.Date;

public class PuestoTrabajo {
    private String nombre;
    private Date fechaInicio;
    private Date fechaFin;
    private double salario;

    public PuestoTrabajo(String nombre, Date fechaInicio, Date fechaFin, double salario) {
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.salario = salario;
    }

    public String getNombre() { return nombre; }
    public Date getFechaInicio() { return fechaInicio; }
    public Date getFechaFin() { return fechaFin; }
    public double getSalario() { return salario; }
}
