public class SelectionSortAlgorithm extends SortingAlgorithm {

    @Override
    protected void sort(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < array.length; j++) {
                if (compare(array, j, minIndex) < 0) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                swap(array, i, minIndex);
            }
            markSorted(i);
        }
        markSorted(array.length - 1);
    }

    @Override public String getName() { return "Selection Sort"; }
    @Override public String getBestTime() { return "O(n\u00B2)"; }
    @Override public String getAverageTime() { return "O(n\u00B2)"; }
    @Override public String getWorstTime() { return "O(n\u00B2)"; }
    @Override public String getSpaceComplexity() { return "O(1)"; }
    @Override public boolean isStable() { return false; }
    @Override public String getDescription() {
        return "Repeatedly finds the minimum element from the unsorted portion and places it at the beginning. Always performs O(n\u00B2) comparisons regardless of input order.";
    }
}
