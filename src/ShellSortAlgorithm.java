public class ShellSortAlgorithm extends SortingAlgorithm {

    @Override
    protected void sort(int[] array) {
        int n = array.length;

        // Knuth's gap sequence: 1, 4, 13, 40, 121, 364, ...
        int gap = 1;
        while (gap < n / 3) {
            gap = gap * 3 + 1;
        }

        while (gap >= 1) {
            for (int i = gap; i < n; i++) {
                int j = i;
                while (j >= gap && compare(array, j - gap, j) > 0) {
                    swap(array, j - gap, j);
                    j -= gap;
                }
            }
            gap /= 3;
        }
    }

    @Override public String getName() { return "Shell Sort"; }
    @Override public String getBestTime() { return "O(n log n)"; }
    @Override public String getAverageTime() { return "O(n^(4/3))"; }
    @Override public String getWorstTime() { return "O(n^(3/2))"; }
    @Override public String getSpaceComplexity() { return "O(1)"; }
    @Override public boolean isStable() { return false; }
    @Override public String getDescription() {
        return "A generalisation of insertion sort that compares elements separated by a gap which shrinks over time (using Knuth's sequence). Bridges the gap between simple O(n\u00B2) sorts and efficient O(n log n) sorts.";
    }
}
