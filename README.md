# MySoulMate

MySoulMate es una aplicación Java simple que permite crear un perfil de usuario por consola y guardar ese perfil en una base de datos Neo4j.

## Características

- Lee datos del usuario por consola:
  - nombre
  - edad
  - ciudad
  - personalidad
  - intereses
  - cualidades
- Muestra el perfil creado en pantalla.
- Guarda el usuario en Neo4j con relaciones a intereses y cualidades.

## Requisitos

- Java JDK instalado
- Neo4j funcionando en `bolt://localhost:7687`
- Usuario de Neo4j: `neo4j`
- Contraseña de Neo4j: `12345678`

> Si cambias las credenciales o el host, actualiza `src/main/java/Neo4jConnection.java`.

## Cómo ejecutar

Desde la raíz del proyecto:

### En Windows CMD o PowerShell

```bat
cd C:\Users\raulg\Downloads\MySoulMate
gradlew.bat clean run --no-daemon
