/**
 * Entry point that runs each sorting and searching algorithm.
 * Each algorithm class generates its own random data inside its constructor
 * and prints the step count to standard out.
 *
 * @author Max
 * @version 2026.05.24
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Searches ---");
        new LinearSearch();
        new BinaryChopSearch();

        System.out.println("--- Sorts ---");
        // O(n log n) first — these finish near-instantly
        new MergeSort();
        new QuickSort();
        // O(n^2) — each takes ~10–50 seconds at size = 100000
        new InsertionSort();
        new SelectionSort();
        new BubbleSort();
    }
}
