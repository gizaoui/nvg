import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BlockMover {

    public record MyObj(int index, String str) {}

    /**
     * Moves a block of 'length' consecutive elements starting at 'start'
     * so that its first element ends up at index 'destination'.
     */
    public static <T> void moveBlock(List<T> list, int start, int length, int destination) {
        int n = list.size();
        if (start < 0 || length < 0 || start + length > n
                || destination < 0 || destination + length > n) {
            throw new IllegalArgumentException("Parameters out of bounds");
        }
        if (destination == start || length == 0) return;

        if (destination > start) {
            // block moves right: rotate the affected range to the left
            Collections.rotate(list.subList(start, destination + length), -length);
        } else {
            // block moves left: rotate the affected range to the right
            Collections.rotate(list.subList(destination, start + length), length);
        }
    }

    /** Re-indexes the whole list: index = position in the list. */
    public static void reindex(List<MyObj> list) {
        reindex(list, 0, list.size());
    }

    /** Re-indexes only the range [from, to). */
    public static void reindex(List<MyObj> list, int from, int to) {
        for (int i = from; i < to; i++) {
            MyObj o = list.get(i);
            if (o.index() != i) {
                list.set(i, new MyObj(i, o.str()));
            }
        }
    }

    /** Moves the block, then re-indexes only the affected range. */
    public static void moveAndReindex(List<MyObj> list, int start, int length, int destination) {
        moveBlock(list, start, length, destination);
        int from = Math.min(start, destination);
        int to = Math.max(start, destination) + length;
        reindex(list, from, to);
    }

    public static void main(String[] args) {
        String letters = "ABCDEFGHIJK";
        List<MyObj> list = new ArrayList<>();
        for (int i = 0; i < letters.length(); i++) {
            list.add(new MyObj(i, String.valueOf(letters.charAt(i))));
        }

        moveAndReindex(list, 2, 3, 6);

        list.forEach(System.out::println);
    }
}
