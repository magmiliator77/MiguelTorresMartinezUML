import java.util.List;

public class Pieza {

    private String codigo;
    private double precioCompra;
    private double precioVenta;
    private Proveedor proveedor;
    private List<Taller> talleres;

    public Pieza() {
    }

    public String getCodigo() {
        return this.codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public double getPrecioCompra() {
        return this.precioCompra;
    }

    public void setPrecioCompra(double precioCompra) {
        this.precioCompra = precioCompra;
    }

    public double getPrecioVenta() {
        return this.precioVenta;
    }

    public void setPrecioVenta(double precioVenta) {
        this.precioVenta = precioVenta;
    }

    public Proveedor getProveedor() {
        return this.proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public List<Taller> getTalleres() {
        return this.talleres;
    }

    public void setTalleres(List<Taller> talleres) {
        this.talleres = talleres;
    }

    public void modificarPrecioCompra() {
        // TODO Auto-generated method stub
    }

    public void modificarPrecioVenta() {
        // TODO Auto-generated method stub
    }

    public void comprar() {
        // TODO Auto-generated method stub
    }

    public void vender() {
        // TODO Auto-generated method stub
    }

}
