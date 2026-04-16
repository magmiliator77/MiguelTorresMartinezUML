package apartadoA;

public class Cuadrado {
    private String color;
    private double lado;

    public Cuadrado(String color, double lado) {
        this.color = color;
        this.lado = lado;
    }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public double getLado() { return lado; }
    public void setLado(double lado) { this.lado = lado; }
}
