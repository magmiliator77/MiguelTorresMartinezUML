package apartadoC;

public class Rectangulo extends Cuadrilatero {
    private double base;
    private double altura;

    public Rectangulo(String color, double longitud, double base, double altura) {
        super(color, longitud);
        this.base = base;
        this.altura = altura;
    }

    public double getBase() { return base; }
    public void setBase(double base) { this.base = base; }
    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }
}
