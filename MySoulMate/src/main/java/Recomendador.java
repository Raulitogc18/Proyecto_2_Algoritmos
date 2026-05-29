import java.util.ArrayList;

public class Recomendador {

    public static int calcularCompatibilidad(Usuario u1, Usuario u2) {

        int score = 0;

        // intereses en común
        for (String interes : u1.getIntereses()) {

            if (u2.getIntereses().contains(interes)) {
                score += 10;
            }
        }

        // personalidad similar
        if (u1.getPersonalidad().equalsIgnoreCase(u2.getPersonalidad())) {
            score += 20;
        }

        // misma ciudad
        if (u1.getCiudad().equalsIgnoreCase(u2.getCiudad())) {
            score += 15;
        }

        return score;
    }

    public static ArrayList<Usuario> recomendar(
            Usuario actual,
            ArrayList<Usuario> usuarios) {

        ArrayList<Usuario> recomendaciones = new ArrayList<>();

        for (Usuario u : usuarios) {

            if (u != actual) {

                int compatibilidad =
                        calcularCompatibilidad(actual, u);

                if (compatibilidad >= 20) {
                    recomendaciones.add(u);
                }
            }
        }

        return recomendaciones;
    }
}