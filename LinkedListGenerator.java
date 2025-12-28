import java.util.LinkedList;
import java.util.Random;

/**
 * @author Max
 * @version 2015.04.18
 */
public class LinkedListGenerator {
    private static final Random random = new Random();

    public static LinkedList<Integer> getUnsortedList(int size) {
        LinkedList<Integer> unsortedList = new LinkedList<Integer>();
        for (int i = 0; i < size; i++) {
            unsortedList.add(random.nextInt(size) + 1);
        }
        return unsortedList;
    }
}
