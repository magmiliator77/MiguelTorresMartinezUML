package apartadoC;

public class MainApartadoC {
    public static void main(String[] args) {
        // Crear un Circulo y comprobar que hereda los atributos de Forma y Conica
        Circulo c = new Circulo("rojo", 7.0);

        System.out.println("Circulo creado:");
        System.out.println("  color (heredado de Forma): " + c.getColor());
        System.out.println("  diametro (propio): " + c.getDiametro());

        // Crear una Elipse
        Elipse e = new Elipse("amarillo", 10.0, 5.0);
        System.out.println("\nElipse creada:");
        System.out.println("  color (heredado): " + e.getColor());
        System.out.println("  ejes: " + e.getEjeMayor() + " x " + e.getEjeMenor());

        // Crear un Rectangulo
        Rectangulo r = new Rectangulo("naranja", 8.0, 8.0, 4.0);
        System.out.println("\nRectangulo creado:");
        System.out.println("  color: " + r.getColor());
        System.out.println("  longitud (heredado de Cuadrilatero): " + r.getLongitud());
        System.out.println("  base x altura: " + r.getBase() + " x " + r.getAltura());
    }
}
