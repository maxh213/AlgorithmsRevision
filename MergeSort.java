
/**
 * @author Max
 * @version 2026.05.24
 */
public class MergeSort {
    private int[] unsortedArray;
    private long steps;
    public MergeSort() {
        ArrayGenerator arrayGenerator = new ArrayGenerator();
        unsortedArray = arrayGenerator.getUnsortedArray();
        steps = 0;
        arraySort(unsortedArray, 0, unsortedArray.length - 1);
        System.out.println("Merge sort on an unsorted array took " + steps + " steps.");
    }

    /**
     * sorts the array in place and accumulates the step count in the steps field
     */
    public void arraySort(int[] array, int left, int right) {
        if (left >= right) return;
        int mid = (left + right) / 2;
        arraySort(array, left, mid);
        arraySort(array, mid + 1, right);
        merge(array, left, mid, right);
    }

    private void merge(int[] array, int left, int mid, int right) {
        int[] aux = new int[right - left + 1];
        int i = left, j = mid + 1, k = 0;
        while (i <= mid && j <= right) {
            steps++;
            if (array[i] <= array[j]) aux[k++] = array[i++];
            else aux[k++] = array[j++];
        }
        while (i <= mid) { steps++; aux[k++] = array[i++]; }
        while (j <= right) { steps++; aux[k++] = array[j++]; }
        for (int x = 0; x < aux.length; x++) array[left + x] = aux[x];
    }
}
