public class InsertionSortAlgorithm extends SortingAlgorithm {

    @Override
    protected void sort(int[] array) {
        for (int i = 1; i < array.length; i++) {
            int j = i;
            while (j > 0 && compare(array, j - 1, j) > 0) {
                swap(array, j - 1, j);
                j--;
            }
        }
    }

    @Override public String getName() { return "Insertion Sort"; }
    @Override public String getBestTime() { return "O(n)"; }
    @Override public String getAverageTime() { return "O(n\u00B2)"; }
    @Override public String getWorstTime() { return "O(n\u00B2)"; }
    @Override public String getSpaceComplexity() { return "O(1)"; }
    @Override public boolean isStable() { return true; }
    @Override public String getDescription() {
        return "Builds the sorted array one element at a time by inserting each new element into its correct position within the already-sorted portion. Very efficient for small or nearly sorted datasets.";
    }
}
