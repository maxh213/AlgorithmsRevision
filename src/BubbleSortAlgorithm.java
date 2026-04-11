public class BubbleSortAlgorithm extends SortingAlgorithm {

    @Override
    protected void sort(int[] array) {
        for (int last = array.length - 1; last > 0; last--) {
            boolean swapped = false;
            for (int i = 0; i < last; i++) {
                if (compare(array, i, i + 1) > 0) {
                    swap(array, i, i + 1);
                    swapped = true;
                }
            }
            markSorted(last);
            if (!swapped) break;
        }
    }

    @Override public String getName() { return "Bubble Sort"; }
    @Override public String getBestTime() { return "O(n)"; }
    @Override public String getAverageTime() { return "O(n\u00B2)"; }
    @Override public String getWorstTime() { return "O(n\u00B2)"; }
    @Override public String getSpaceComplexity() { return "O(1)"; }
    @Override public boolean isStable() { return true; }
    @Override public String getDescription() {
        return "Repeatedly steps through the list, compares adjacent elements, and swaps them if they are in the wrong order. The largest unsorted element 'bubbles' to its correct position each pass.";
    }
}
