package apartadoC;

public class Cuadrilatero extends Forma {
    protected double longitud;

    public Cuadrilatero(String color, double longitud) {
        super(color);
        this.longitud = longitud;
    }

    public double getLongitud() { return longitud; }
    public void setLongitud(double longitud) { this.longitud = longitud; }
}
