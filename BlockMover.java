import java.util.Arrays;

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
    public static <T> void decaler(T[] tab, int debut, int nombre, int cible) {
        int fin = debut + nombre - 1; // dernier indice du bloc

        if (nombre <= 0 || debut < 0 || fin >= tab.length || cible < 0 || cible >= tab.length) {
            throw new IllegalArgumentException(
                "Paramètres invalides : debut=" + debut + ", nombre=" + nombre + ", cible=" + cible);
        }

        // Cible à l'intérieur du bloc : rien à déplacer
        if (cible >= debut && cible <= fin) {
            return;
        }

        // Sauvegarde du bloc à déplacer
        T[] bloc = Arrays.copyOfRange(tab, debut, fin + 1);

        if (cible > fin) {
            // Décalage vers la droite : les éléments [fin+1 .. cible] reculent de 'nombre' cases
            System.arraycopy(tab, fin + 1, tab, debut, cible - fin);
            // Le bloc se termine à l'indice cible
            System.arraycopy(bloc, 0, tab, cible - nombre + 1, nombre);
        } else {
            // Décalage vers la gauche : les éléments [cible .. debut-1] avancent de 'nombre' cases
            System.arraycopy(tab, cible, tab, cible + nombre, debut - cible);
            // Le bloc commence à l'indice cible
            System.arraycopy(bloc, 0, tab, cible, nombre);
        }
    }

    private static String[] tableauInitial() {
        return new String[] {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K"};
    }

    public static void main(String[] args) {
        String[] t1 = tableauInitial();
        decaler(t1, 1, 3, 10);
        System.out.println("decaler(1, 3, 10) -> " + Arrays.toString(t1));
        // Attendu : [A, E, F, G, H, I, J, K, B, C, D]

        String[] t2 = tableauInitial();
        decaler(t2, 7, 3, 1);
        System.out.println("decaler(7, 3, 1)  -> " + Arrays.toString(t2));
        // Attendu : [A, H, I, J, B, C, D, E, F, G, K]
    }
}
