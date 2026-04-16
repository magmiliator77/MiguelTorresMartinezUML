public class Empleado {
    private String nombre;
    private String apellidos;
    private String rolAsignado;

    public Empleado(String nombre, String apellidos, String rolAsignado) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.rolAsignado = rolAsignado;
    }

    public String getNombre() { return nombre; }
    public String getApellidos() { return apellidos; }
    public String getRolAsignado() { return rolAsignado; }
}
