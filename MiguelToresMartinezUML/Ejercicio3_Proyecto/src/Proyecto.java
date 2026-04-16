import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Proyecto {
    private Date fechaInicio;
    private Date fechaFin;
    private String descripcion;
    private List<Empleado> empleados;
    private Lugar lugar;

    public Proyecto(Date fechaInicio, Date fechaFin, String descripcion) {
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.descripcion = descripcion;
        this.empleados = new ArrayList<>();
        this.lugar = null;
    }

    public Date getFechaInicio() { return fechaInicio; }
    public Date getFechaFin() { return fechaFin; }
    public String getDescripcion() { return descripcion; }
    public List<Empleado> getEmpleados() { return empleados; }
    public Lugar getLugar() { return lugar; }
    public void setLugar(Lugar lugar) { this.lugar = lugar; }

    public void anadirEmpleado(Empleado e) {
        this.empleados.add(e);
    }
}
