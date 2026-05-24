
/**
 * @author Max
 * @version 2026.05.24
 */
public class SelectionSort {
    private int[] unsortedArray;
    public SelectionSort() {
        ArrayGenerator arrayGenerator = new ArrayGenerator();
        unsortedArray = arrayGenerator.getUnsortedArray();
        System.out.println(arraySort(unsortedArray));
    }

    /**
     * returns the time taken to complete the sort
     */
    public String arraySort(int[] array) {
        long steps = 0;
        for (int i = 0; i < array.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < array.length; j++) {
                steps++;
                if (array[j] < array[minIndex]) minIndex = j;
            }
            if (minIndex != i) {
                int holder = array[i];
                array[i] = array[minIndex];
                array[minIndex] = holder;
            }
        }
        return "Selection sort on an unsorted array took " + steps + " steps.";
    }
}
