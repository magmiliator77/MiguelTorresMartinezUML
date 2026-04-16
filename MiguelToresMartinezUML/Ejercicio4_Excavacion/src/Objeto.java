public abstract class Objeto {

    protected String codigo;
    protected String datacion;
    protected String dimensiones;
    protected String descripcion;
    protected String material;
    protected Excavacion excavacion;

    public Objeto() {
    }

    public String getCodigo() {
        return this.codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDatacion() {
        return this.datacion;
    }

    public void setDatacion(String datacion) {
        this.datacion = datacion;
    }

    public String getDimensiones() {
        return this.dimensiones;
    }

    public void setDimensiones(String dimensiones) {
        this.dimensiones = dimensiones;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getMaterial() {
        return this.material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public Excavacion getExcavacion() {
        return this.excavacion;
    }

    public void setExcavacion(Excavacion excavacion) {
        this.excavacion = excavacion;
    }

}
