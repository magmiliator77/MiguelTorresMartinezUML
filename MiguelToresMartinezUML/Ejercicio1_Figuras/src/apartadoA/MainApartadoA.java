package apartadoA;

public class MainApartadoA {
    public static void main(String[] args) {
        Circulo c = new Circulo("negro", 5.0);
        Rectangulo r = new Rectangulo("naranja", 8.0, 4.0);
        Cuadrado cu = new Cuadrado("azul", 6.0);
        Elipse e = new Elipse("amarillo", 10.0, 5.0);

        System.out.println("Circulo  -> color: " + c.getColor() + ", diametro: " + c.getDiametro());
        System.out.println("Rectangulo -> color: " + r.getColor() + ", base: " + r.getBase() + ", altura: " + r.getAltura());
        System.out.println("Cuadrado   -> color: " + cu.getColor() + ", lado: " + cu.getLado());
        System.out.println("Elipse     -> color: " + e.getColor() + ", ejes: " + e.getEjeMayor() + " x " + e.getEjeMenor());
    }
}
