public class Main {

    public static void main(String[] args) {

        // Crear usuario desde entrada del usuario
        Usuario usuario = UserInput.crearUsuarioDesdeInput(1);
        
        // Mostrar el perfil creado
        UserInput.mostrarPerfilUsuario(usuario);
        
        // Guardar en la base de datos
        DatabaseSetup.guardarUsuarioEnBD(usuario);

        Neo4jConnection.close();
        UserInput.cerrarScanner();

        System.out.println("\nPrograma finalizado.");
    }
}