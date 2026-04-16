package apartadoC;

public class Circulo extends Conica {
    private double diametro;

    public Circulo(String color, double diametro) {
        super(color);
        this.diametro = diametro;
    }

    public double getDiametro() { return diametro; }
    public void setDiametro(double diametro) { this.diametro = diametro; }
}
