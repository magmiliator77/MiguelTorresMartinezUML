package apartadoC;

public class Elipse extends Conica {
    private double ejeMayor;
    private double ejeMenor;

    public Elipse(String color, double ejeMayor, double ejeMenor) {
        super(color);
        this.ejeMayor = ejeMayor;
        this.ejeMenor = ejeMenor;
    }

    public double getEjeMayor() { return ejeMayor; }
    public void setEjeMayor(double ejeMayor) { this.ejeMayor = ejeMayor; }
    public double getEjeMenor() { return ejeMenor; }
    public void setEjeMenor(double ejeMenor) { this.ejeMenor = ejeMenor; }
}
