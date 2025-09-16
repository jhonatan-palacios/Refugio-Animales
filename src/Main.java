import java.util.Scanner;
import java.util.Iterator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println(" Menu de Perros ");
            System.out.println("1 Agregar perro");
            System.out.println("2 Buscar perro por ID");
            System.out.println("3 Registrar adopción");
            System.out.println("4 Vacunar perro");
            System.out.println("5 Esterilizar perro");
            System.out.println("6 Listar perros disponibles");
            System.out.println("7 Eliminar perro por ID");
            System.out.println("8 Listar todos los perros");
            System.out.println("0 Salir");
            System.out.print("Elige una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    agregarPerro(scanner);
                    break;
                case 2:
                    buscarPerroPorId(scanner);
                    break;
                case 3:
                    registrarAdopcion(scanner);
                    break;
                case 4:
                    vacunarPerro(scanner);
                    break;
                case 5:
                    esterilizarPerro(scanner);
                    break;
                case 6:
                    listarPerrosDisponibles();
                    break;
                case 7:
                    eliminarPerroPorId(scanner);
                    break;
                case 8:
                    listarTodosLosPerros();
                    break;
                case 0:
                    System.out.println("Saliendo del programa");
                    break;
                default:
                    System.out.println("Opción no válida intente de nuevo.");
            }
        } while (opcion != 0);

        scanner.close();
    }

    private static Perro buscarPerro(int id) {
        for (Perro p : Perro.getListaPerros()) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private static void agregarPerro(Scanner scanner) {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Raza: ");
        String raza = scanner.nextLine();
        System.out.print("Edad en meses: ");
        int edadMeses = scanner.nextInt();
        scanner.nextLine(); // Consumir
        System.out.print("Tamaño (PEQUENO, MEDIANO, GRANDE): ");
        String tamañoStr = scanner.nextLine().toUpperCase();
        Perro.Tamaño tamaño = Perro.Tamaño.valueOf(tamañoStr);
        System.out.print("¿Está vacunado? (true/false): ");
        boolean vacunado = scanner.nextBoolean();
        System.out.print("¿Está esterilizado? (true/false): ");
        boolean esterilizado = scanner.nextBoolean();
        new Perro(nombre, raza, edadMeses, tamaño, vacunado, esterilizado);
        System.out.println("Perro agregado con éxito.");
    }

    private static void buscarPerroPorId(Scanner scanner) {
        System.out.print("ID del perro a buscar: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        Perro perro = buscarPerro(id);
        if (perro != null) {
            System.out.println(perro);
        } else {
            System.out.println("Perro con ID " + id + " no encontrado.");
        }
    }

    private static void registrarAdopcion(Scanner scanner) {
        System.out.print("ID del perro a adoptar: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        Perro perro = buscarPerro(id);
        if (perro != null) {
            if (!perro.isAdoptado()) {
                System.out.print("Nombre del adoptante: ");
                String adoptante = scanner.nextLine();
                perro.marcarAdoptado(adoptante);
                System.out.println("Adopción registrada con éxito.");
            } else {
                System.out.println("El perro ya ha sido adoptado.");
            }
        } else {
            System.out.println("Perro con ID " + id + " no encontrado.");
        }
    }

    private static void vacunarPerro(Scanner scanner) {
        System.out.print("ID del perro que quiere  vacunar: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        Perro perro = buscarPerro(id);
        if (perro != null) {
            perro.vacunar();
            System.out.println("Perro vacunado con éxito.");
        } else {
            System.out.println("Perro con ID " + id + " no encontrado.");
        }
    }

    private static void esterilizarPerro(Scanner scanner) {
        System.out.print("ID del perro a esterilizar: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        Perro perro = buscarPerro(id);
        if (perro != null) {
            perro.esterilizar();
            System.out.println("Perro esterilizado con éxito.");
        } else {
            System.out.println("Perro con ID " + id + " no encontrado.");
        }
    }

    private static void listarPerrosDisponibles() {
        System.out.println("\n--- Perros Disponibles para Adopción ---");
        boolean hayDisponibles = false;
        for (Perro p : Perro.getListaPerros()) {
            if (!p.isAdoptado()) {
                System.out.println(p);
                hayDisponibles = true;
            }
        }
        if (!hayDisponibles) {
            System.out.println("No hay perros disponiblesen este momento.");
        }
    }

    private static void eliminarPerroPorId(Scanner scanner) {
        System.out.print("ID del perro a eliminar: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        Iterator<Perro> iterator = Perro.getListaPerros().iterator();
        boolean eliminado = false;
        while (iterator.hasNext()) {
            Perro perro = iterator.next();
            if (perro.getId() == id) {
                iterator.remove();
                eliminado = true;
                System.out.println("Perro con ID " + id + " eliminado con éxito.");
                break;
            }
        }
        if (!eliminado) {
            System.out.println("Perro con ID " + id + " no encontrado.");
        }
    }

    private static void listarTodosLosPerros() {
        System.out.println("\n--- Todos los Perros Registrados ---");
        if (Perro.getListaPerros().isEmpty()) {
            System.out.println("No hay perros registrados en la base de datos.");
        } else {
            for (Perro p : Perro.getListaPerros()) {
                System.out.println(p);
            }
        }
    }
}