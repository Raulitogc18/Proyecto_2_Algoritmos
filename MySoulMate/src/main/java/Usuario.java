import java.util.ArrayList;

public class Usuario {

    private int id;
    private String nombre;
    private int edad;
    private String ciudad;
    private String personalidad;

    private ArrayList<String> intereses;
    private ArrayList<String> cualidades;

    public Usuario(int id, String nombre, int edad,
                    String ciudad, String personalidad) {

        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.ciudad = ciudad;
        this.personalidad = personalidad;

        intereses = new ArrayList<>();
        cualidades = new ArrayList<>();
    }

    public void agregarInteres(String interes) {
        intereses.add(interes);
    }

    public void agregarCualidad(String cualidad) {
        cualidades.add(cualidad);
    }

    public String getNombre() {
        return nombre;
    }

    public int getId() {
        return id;
    }

    public int getEdad() {
        return edad;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getPersonalidad() {
        return personalidad;
    }

    public ArrayList<String> getIntereses() {
        return intereses;
    }

    public ArrayList<String> getCualidades() {
        return cualidades;
    }
}