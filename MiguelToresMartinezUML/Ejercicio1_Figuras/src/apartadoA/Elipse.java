package apartadoA;

public class Elipse {
    private String color;
    private double ejeMayor;
    private double ejeMenor;

    public Elipse(String color, double ejeMayor, double ejeMenor) {
        this.color = color;
        this.ejeMayor = ejeMayor;
        this.ejeMenor = ejeMenor;
    }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public double getEjeMayor() { return ejeMayor; }
    public void setEjeMayor(double ejeMayor) { this.ejeMayor = ejeMayor; }
    public double getEjeMenor() { return ejeMenor; }
    public void setEjeMenor(double ejeMenor) { this.ejeMenor = ejeMenor; }
}
