
public class Main {
    public static void main(String[] args) {
        final int size = 100000;

        // BubbleSort
        int[] unsortedArrayForBubbleSort = ArrayGenerator.getUnsortedArray(size);
        System.out.println(BubbleSort.arraySort(unsortedArrayForBubbleSort));

        // QuickSort
        int[] unsortedArrayForQuickSort = ArrayGenerator.getUnsortedArray(size);
        int steps = QuickSort.arraySort(unsortedArrayForQuickSort, 0, unsortedArrayForQuickSort.length - 1);
        System.out.println("Quicksort on an unsorted array took " + steps + " steps.");

        // LinearSearch
        int[] unsortedArrayForLinearSearch = ArrayGenerator.getUnsortedArray(size);
        int[] sortedArrayForLinearSearch = ArrayGenerator.getSortedArray(size);
        int randomSearchValue = ArrayGenerator.getSearchValue(size);
        System.out.println(LinearSearch.arraySearch(unsortedArrayForLinearSearch, randomSearchValue, "an unsorted"));
        System.out.println(LinearSearch.arraySearch(sortedArrayForLinearSearch, randomSearchValue, "a sorted"));

        // BinaryChopSearch
        int[] sortedArrayForBinarySearch = ArrayGenerator.getSortedArray(size);
        int randomSearchValueForBinarySearch = ArrayGenerator.getSearchValue(size);
        System.out.println(BinaryChopSearch.arraySearch(sortedArrayForBinarySearch, randomSearchValueForBinarySearch));
        System.out.println(BinaryChopSearch.arraySearch(sortedArrayForBinarySearch, -500));
    }
}
