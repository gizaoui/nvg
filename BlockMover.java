import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class BlockShift {

    /**
     * Moves a block of {@code count} consecutive elements starting at index {@code start}
     * so that it reaches index {@code target}:
     * <ul>
     *   <li>to the right (target > start): the last element of the block lands at index target;</li>
     *   <li>to the left (target < start): the first element of the block lands at index target.</li>
     * </ul>
     * The elements between the block and the target slide over to fill the freed space.
     */
    static <T> void shift(List<T> list, int start, int count, int target) {
        int end = start + count - 1; // last index of the block

        if (count <= 0 || start < 0 || end >= list.size() || target < 0 || target >= list.size()) {
            throw new IllegalArgumentException(
                "Invalid arguments: start=" + start + ", count=" + count + ", target=" + target);
        }

        if (target > end) {
            // Moving right: rotate [start .. target] to the left
            Collections.rotate(list.subList(start, target + 1), -count);
        } else if (target < start) {
            // Moving left: rotate [target .. end] to the right
            Collections.rotate(list.subList(target, end + 1), count);
        }
        // Target inside the block: nothing to do
    }

    /** Array version: delegates to the List version via Arrays.asList (a view backed by the array). */
    static <T> void shift(T[] array, int start, int count, int target) {
        shift(Arrays.asList(array), start, count, target);
    }

    private static List<String> initialList() {
        return new ArrayList<>(List.of("A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K"));
    }

    private static void check(String label, List<String> actual, List<String> expected) {
        String status = actual.equals(expected) ? "OK" : "FAILED (expected " + expected + ")";
        System.out.println(label + " -> " + actual + "  " + status);
    }

    public static void main(String[] args) {
        // List version
        List<String> l1 = initialList();
        shift(l1, 1, 3, 10);
        check("List  shift(1, 3, 10)", l1,
              List.of("A", "E", "F", "G", "H", "I", "J", "K", "B", "C", "D"));

        List<String> l2 = initialList();
        shift(l2, 7, 3, 1);
        check("List  shift(7, 3, 1) ", l2,
              List.of("A", "H", "I", "J", "B", "C", "D", "E", "F", "G", "K"));

        // Array version
        String[] a1 = initialList().toArray(new String[0]);
        shift(a1, 1, 3, 10);
        check("Array shift(1, 3, 10)", Arrays.asList(a1),
              List.of("A", "E", "F", "G", "H", "I", "J", "K", "B", "C", "D"));

        String[] a2 = initialList().toArray(new String[0]);
        shift(a2, 7, 3, 1);
        check("Array shift(7, 3, 1) ", Arrays.asList(a2),
              List.of("A", "H", "I", "J", "B", "C", "D", "E", "F", "G", "K"));
    }
}
