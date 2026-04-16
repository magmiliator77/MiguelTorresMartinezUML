import java.util.Date;

public class Main {
    public static void main(String[] args) {
        // Crear un proyecto
        Proyecto p = new Proyecto(new Date(), new Date(),
                                  "App gestion de inventario");

        // Dos empleados asignados al proyecto
        Empleado e1 = new Empleado("Ana", "Ruiz", "Frontend");
        Empleado e2 = new Empleado("Luis", "Gil", "Backend");

        // Un empleado que NO esta en ningun proyecto
        Empleado e3 = new Empleado("Eva", "Soto", "QA");

        // Un lugar asignado al proyecto
        Lugar l = new Lugar("A01", "C/ Mayor 1", "Almeria", "Almeria");

        p.anadirEmpleado(e1);
        p.anadirEmpleado(e2);
        p.setLugar(l);

        System.out.println("Proyecto: " + p.getDescripcion());
        System.out.println("Lugar: " + p.getLugar().getDireccion() + ", " +
                           p.getLugar().getLocalidad());
        System.out.println("Empleados asignados: " + p.getEmpleados().size());
        for (Empleado emp : p.getEmpleados()) {
            System.out.println("  - " + emp.getNombre() + " " + emp.getApellidos() +
                               " (" + emp.getRolAsignado() + ")");
        }
        System.out.println("\nEmpleado sin proyecto: " + e3.getNombre() + " " +
                           e3.getApellidos() + " (" + e3.getRolAsignado() + ")");
    }
}
