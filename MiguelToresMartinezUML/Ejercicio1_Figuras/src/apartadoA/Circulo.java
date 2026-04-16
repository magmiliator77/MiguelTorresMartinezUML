package apartadoA;

public class Circulo {
    private String color;
    private double diametro;

    public Circulo(String color, double diametro) {
        this.color = color;
        this.diametro = diametro;
    }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public double getDiametro() { return diametro; }
    public void setDiametro(double diametro) { this.diametro = diametro; }
}
