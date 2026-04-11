public class MergeSortAlgorithm extends SortingAlgorithm {

    @Override
    protected void sort(int[] array) {
        mergeSort(array, 0, array.length - 1);
    }

    private void mergeSort(int[] array, int left, int right) {
        if (left >= right) return;
        checkState();
        int mid = left + (right - left) / 2;
        mergeSort(array, left, mid);
        mergeSort(array, mid + 1, right);
        merge(array, left, mid, right);
    }

    private void merge(int[] array, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];
        int i = left, j = mid + 1, k = 0;

        while (i <= mid && j <= right) {
            // Compare elements from left and right halves
            checkState();
            comparisons++;
            callback.onCompare(i, j);
            callback.updateStats(comparisons, swaps);
            pause(callback.getDelay());

            if (array[i] <= array[j]) {
                temp[k++] = array[i++];
            } else {
                temp[k++] = array[j++];
            }
        }

        while (i <= mid) temp[k++] = array[i++];
        while (j <= right) temp[k++] = array[j++];

        // Write merged elements back
        for (int x = 0; x < temp.length; x++) {
            set(array, left + x, temp[x]);
        }
    }

    @Override public String getName() { return "Merge Sort"; }
    @Override public String getBestTime() { return "O(n log n)"; }
    @Override public String getAverageTime() { return "O(n log n)"; }
    @Override public String getWorstTime() { return "O(n log n)"; }
    @Override public String getSpaceComplexity() { return "O(n)"; }
    @Override public boolean isStable() { return true; }
    @Override public String getDescription() {
        return "Divides the array in half, recursively sorts each half, then merges the sorted halves together. Guarantees O(n log n) performance but requires O(n) extra space for the merge step.";
    }
}
