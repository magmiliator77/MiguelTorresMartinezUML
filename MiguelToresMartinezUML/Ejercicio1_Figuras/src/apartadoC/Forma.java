package apartadoC;

public abstract class Forma {
    protected String color;

    public Forma(String color) {
        this.color = color;
    }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
}
