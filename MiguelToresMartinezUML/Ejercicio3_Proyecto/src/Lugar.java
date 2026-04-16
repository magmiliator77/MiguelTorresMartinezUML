public class Lugar {
    private String numIdentificado;
    private String direccion;
    private String localidad;
    private String provincia;

    public Lugar(String numIdentificado, String direccion, String localidad, String provincia) {
        this.numIdentificado = numIdentificado;
        this.direccion = direccion;
        this.localidad = localidad;
        this.provincia = provincia;
    }

    public String getNumIdentificado() { return numIdentificado; }
    public String getDireccion() { return direccion; }
    public String getLocalidad() { return localidad; }
    public String getProvincia() { return provincia; }
}
