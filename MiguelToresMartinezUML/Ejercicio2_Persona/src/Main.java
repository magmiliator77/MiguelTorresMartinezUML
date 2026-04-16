import java.util.Date;

public class Main {
    public static void main(String[] args) {
        // Crear persona
        Persona p = new Persona("Miguel", "Garcia", "Lopez",
                                new Date(), 'M', "12345678A");

        // Dos puestos de trabajo
        PuestoTrabajo pt1 = new PuestoTrabajo("Becario",
                                new Date(), new Date(), 800.0);
        PuestoTrabajo pt2 = new PuestoTrabajo("Junior Dev",
                                new Date(), null, 1500.0);

        p.anadirPuesto(pt1);
        p.anadirPuesto(pt2);

        System.out.println("Persona: " + p.getNombre() + " " + p.getApellido1());
        System.out.println("Numero de puestos: " + p.getPuestos().size());
        for (PuestoTrabajo puesto : p.getPuestos()) {
            System.out.println("  - " + puesto.getNombre() + " (" + puesto.getSalario() + " euros)");
        }
    }
}
