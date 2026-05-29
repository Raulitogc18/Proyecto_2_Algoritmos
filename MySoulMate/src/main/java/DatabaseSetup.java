import org.neo4j.driver.Driver;
import org.neo4j.driver.Session;

public class DatabaseSetup {

    public static void guardarUsuarioEnBD(Usuario usuario) {

        Driver driver = Neo4jConnection.getDriver();

        try (Session session = driver.session()) {

            // Crear nodo del usuario
            session.run("""
                CREATE (u:Usuario {
                    id: $id,
                    nombre: $nombre,
                    edad: $edad,
                    ciudad: $ciudad,
                    personalidad: $personalidad
                })
                """,
                org.neo4j.driver.Values.parameters(
                    "id", usuario.getId(),
                    "nombre", usuario.getNombre(),
                    "edad", usuario.getEdad(),
                    "ciudad", usuario.getCiudad(),
                    "personalidad", usuario.getPersonalidad()
                )
            );

            // Crear nodos de intereses y relaciones
            for (String interes : usuario.getIntereses()) {
                session.run("""
                    MERGE (i:Interes {nombre: $nombre})
                    WITH i
                    MATCH (u:Usuario {id: $usuarioId})
                    CREATE (u)-[:TIENE_INTERES]->(i)
                    """,
                    org.neo4j.driver.Values.parameters(
                        "nombre", interes,
                        "usuarioId", usuario.getId()
                    )
                );
            }

            // Crear nodos de cualidades y relaciones
            for (String cualidad : usuario.getCualidades()) {
                session.run("""
                    MERGE (c:Cualidad {nombre: $nombre})
                    WITH c
                    MATCH (u:Usuario {id: $usuarioId})
                    CREATE (u)-[:TIENE_CUALIDAD]->(c)
                    """,
                    org.neo4j.driver.Values.parameters(
                        "nombre", cualidad,
                        "usuarioId", usuario.getId()
                    )
                );
            }

            System.out.println("\n✓ Usuario guardado correctamente en la base de datos.");
        }
    }
}