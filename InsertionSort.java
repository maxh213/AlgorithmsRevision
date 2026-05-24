
/**
 * @author Max
 * @version 2026.05.24
 */
public class InsertionSort {
    private int[] unsortedArray;
    public InsertionSort() {
        ArrayGenerator arrayGenerator = new ArrayGenerator();
        unsortedArray = arrayGenerator.getUnsortedArray();
        System.out.println(arraySort(unsortedArray));
    }

    /**
     * returns the time taken to complete the sort
     */
    public String arraySort(int[] array) {
        long steps = 0;
        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            int j = i - 1;
            while (j >= 0) {
                steps++;
                if (array[j] <= key) break;
                array[j+1] = array[j];
                j--;
            }
            array[j+1] = key;
        }
        return "Insertion sort on an unsorted array took " + steps + " steps.";
    }
}
