public class QuickSortAlgorithm extends SortingAlgorithm {

    @Override
    protected void sort(int[] array) {
        quickSort(array, 0, array.length - 1);
    }

    private void quickSort(int[] array, int low, int high) {
        if (low >= high) return;
        checkState();
        int pivotIndex = partition(array, low, high);
        markSorted(pivotIndex);
        quickSort(array, low, pivotIndex - 1);
        quickSort(array, pivotIndex + 1, high);
    }

    private int partition(int[] array, int low, int high) {
        // Lomuto partition with last element as pivot
        int i = low;
        for (int j = low; j < high; j++) {
            if (compare(array, j, high) < 0) {
                swap(array, i, j);
                i++;
            }
        }
        swap(array, i, high);
        return i;
    }

    @Override public String getName() { return "Quick Sort"; }
    @Override public String getBestTime() { return "O(n log n)"; }
    @Override public String getAverageTime() { return "O(n log n)"; }
    @Override public String getWorstTime() { return "O(n\u00B2)"; }
    @Override public String getSpaceComplexity() { return "O(log n)"; }
    @Override public boolean isStable() { return false; }
    @Override public String getDescription() {
        return "Selects a pivot element, partitions the array so smaller elements are on the left and larger on the right, then recursively sorts each partition. Very fast in practice.";
    }
}
