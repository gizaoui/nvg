import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Decalage {

    /**
     * Déplace un bloc de {@code nombre} éléments consécutifs commençant à l'indice {@code debut}
     * de sorte qu'il vienne toucher l'indice {@code cible} :
     * <ul>
     *   <li>vers la droite (cible > debut) : le dernier élément du bloc arrive à l'indice cible ;</li>
     *   <li>vers la gauche (cible < debut) : le premier élément du bloc arrive à l'indice cible.</li>
     * </ul>
     * Les éléments situés entre le bloc et la cible glissent pour combler la place libérée.
     */
    static <T> void decaler(List<T> tab, int debut, int nombre, int cible) {
        int fin = debut + nombre - 1; // dernier indice du bloc

        if (nombre <= 0 || debut < 0 || fin >= tab.size() || cible < 0 || cible >= tab.size()) {
            throw new IllegalArgumentException(
                "Paramètres invalides : debut=" + debut + ", nombre=" + nombre + ", cible=" + cible);
        }

        if (cible > fin) {
            // Vers la droite : rotation à gauche de [debut .. cible]
            Collections.rotate(tab.subList(debut, cible + 1), -nombre);
        } else if (cible < debut) {
            // Vers la gauche : rotation à droite de [cible .. fin]
            Collections.rotate(tab.subList(cible, fin + 1), nombre);
        }
        // Cible à l'intérieur du bloc : rien à faire
    }

    /** Version tableau : délègue à la version List via Arrays.asList (vue sur le tableau). */
    static <T> void decaler(T[] tab, int debut, int nombre, int cible) {
        decaler(Arrays.asList(tab), debut, nombre, cible);
    }

    private static List<String> listeInitiale() {
        return new ArrayList<>(List.of("A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K"));
    }

    private static void verifier(String libelle, List<String> obtenu, List<String> attendu) {
        String statut = obtenu.equals(attendu) ? "OK" : "ÉCHEC (attendu " + attendu + ")";
        System.out.println(libelle + " -> " + obtenu + "  " + statut);
    }

    public static void main(String[] args) {
        // Version List
        List<String> l1 = listeInitiale();
        decaler(l1, 1, 3, 10);
        verifier("List  decaler(1, 3, 10)", l1,
                 List.of("A", "E", "F", "G", "H", "I", "J", "K", "B", "C", "D"));

        List<String> l2 = listeInitiale();
        decaler(l2, 7, 3, 1);
        verifier("List  decaler(7, 3, 1) ", l2,
                 List.of("A", "H", "I", "J", "B", "C", "D", "E", "F", "G", "K"));

        // Version tableau
        String[] t1 = listeInitiale().toArray(new String[0]);
        decaler(t1, 1, 3, 10);
        verifier("Array decaler(1, 3, 10)", Arrays.asList(t1),
                 List.of("A", "E", "F", "G", "H", "I", "J", "K", "B", "C", "D"));

        String[] t2 = listeInitiale().toArray(new String[0]);
        decaler(t2, 7, 3, 1);
        verifier("Array decaler(7, 3, 1) ", Arrays.asList(t2),
                 List.of("A", "H", "I", "J", "B", "C", "D", "E", "F", "G", "K"));
    }
}
