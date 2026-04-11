public class HeapSortAlgorithm extends SortingAlgorithm {

    @Override
    protected void sort(int[] array) {
        int n = array.length;

        // Build max heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(array, n, i);
        }

        // Extract elements from heap one by one
        for (int i = n - 1; i > 0; i--) {
            swap(array, 0, i);
            markSorted(i);
            heapify(array, i, 0);
        }
        markSorted(0);
    }

    private void heapify(int[] array, int heapSize, int root) {
        checkState();
        int largest = root;
        int left = 2 * root + 1;
        int right = 2 * root + 2;

        if (left < heapSize && compare(array, left, largest) > 0) {
            largest = left;
        }
        if (right < heapSize && compare(array, right, largest) > 0) {
            largest = right;
        }

        if (largest != root) {
            swap(array, root, largest);
            heapify(array, heapSize, largest);
        }
    }

    @Override public String getName() { return "Heap Sort"; }
    @Override public String getBestTime() { return "O(n log n)"; }
    @Override public String getAverageTime() { return "O(n log n)"; }
    @Override public String getWorstTime() { return "O(n log n)"; }
    @Override public String getSpaceComplexity() { return "O(1)"; }
    @Override public boolean isStable() { return false; }
    @Override public String getDescription() {
        return "Builds a max-heap from the array, then repeatedly extracts the maximum element and places it at the end. Provides guaranteed O(n log n) in-place sorting with no extra memory.";
    }
}
