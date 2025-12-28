import java.util.Random;

/**
 * @author Max
 * @version 2015.04.18
 */
public class ArrayGenerator {

    private static final Random random = new Random();

    public static int[] getSortedArray(int size) {
        int[] sortedArray = new int[size];
        for (int i = 0; i < size; i++) {
            sortedArray[i] = i;
        }
        return sortedArray;
    }

    public static int[] getUnsortedArray(int size) {
        int[] unsortedArray = new int[size];
        for (int i = 0; i < size; i++) {
            unsortedArray[i] = random.nextInt(size) + 1;
        }
        return unsortedArray;
    }

    public static int getSearchValue(int size) {
        return random.nextInt(size - (size / 2)) + (size / 2);
    }
}
