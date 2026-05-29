import java.util.Scanner;

public class UserInput {

    private static Scanner scanner = new Scanner(System.in);

    public static Usuario crearUsuarioDesdeInput(int id) {
        System.out.println("\n========== CREAR NUEVO USUARIO ==========");
        
        System.out.print("Ingresa tu nombre: ");
        String nombre = scanner.nextLine().trim();

        System.out.print("Ingresa tu edad: ");
        int edad = obtenerEntero();

        System.out.print("Ingresa tu ciudad: ");
        String ciudad = scanner.nextLine().trim();

        System.out.print("Ingresa tu personalidad (ej: Extrovertido, Introvertido, Aventurero): ");
        String personalidad = scanner.nextLine().trim();

        Usuario usuario = new Usuario(id, nombre, edad, ciudad, personalidad);

        // Agregar intereses
        System.out.println("\n--- AGREGAR INTERESES ---");
        System.out.println("Ingresa tus intereses (escribe 'listo' cuando termines):");
        while (true) {
            System.out.print("Interés: ");
            String interes = scanner.nextLine().trim();
            if (interes.equalsIgnoreCase("listo")) {
                break;
            }
            if (!interes.isEmpty()) {
                usuario.agregarInteres(interes);
            }
        }

        // Agregar cualidades
        System.out.println("\n--- AGREGAR CUALIDADES ---");
        System.out.println("Ingresa tus cualidades (escribe 'listo' cuando termines):");
        while (true) {
            System.out.print("Cualidad: ");
            String cualidad = scanner.nextLine().trim();
            if (cualidad.equalsIgnoreCase("listo")) {
                break;
            }
            if (!cualidad.isEmpty()) {
                usuario.agregarCualidad(cualidad);
            }
        }

        return usuario;
    }

    public static String ingresarColorFavorito() {
        System.out.print("\nIngresa tu color favorito: ");
        return scanner.nextLine().trim();
    }

    private static int obtenerEntero() {
        try {
            int valor = Integer.parseInt(scanner.nextLine().trim());
            return valor;
        } catch (NumberFormatException e) {
            System.out.print("Por favor ingresa un número válido: ");
            return obtenerEntero();
        }
    }

    public static void mostrarPerfilUsuario(Usuario usuario) {
        System.out.println("\n========== PERFIL DEL USUARIO ==========");
        System.out.println("Nombre: " + usuario.getNombre());
        System.out.println("Ciudad: " + usuario.getCiudad());
        System.out.println("Personalidad: " + usuario.getPersonalidad());
        System.out.println("Intereses: " + usuario.getIntereses());
        System.out.println("Cualidades: " + usuario.getCualidades());
    }

    public static void cerrarScanner() {
        scanner.close();
    }
}
