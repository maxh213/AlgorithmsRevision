
/**
 * @author Max
 * @version 2014.04.18
 */
public class QuickSort {
    /**
     * returns the number of steps taken to complete the sort
     */
    public static int arraySort(int[] array, int startIndex, int endIndex) {
        int steps = 0;
        int leftIndex = startIndex;
        int rightIndex = endIndex;
        int pivot = array[(leftIndex + rightIndex) / 2];
        while (leftIndex <= rightIndex) {
            steps++;
            //search for an element with a higher value than the pivot, lower than it
            while (array[leftIndex] < pivot) {
                steps++;
                leftIndex++;
            }
            //search for an element with a lower value than the pivot, higher than it
            while (array[rightIndex] > pivot) {
                steps++;
                rightIndex--;
            }
            //check the left index hasn't overtaken the right index
            if (leftIndex <= rightIndex) {
                //swap the elements
                int holder = array[leftIndex];
                array[leftIndex] = array[rightIndex];
                array[rightIndex] = holder;
                leftIndex++;
                rightIndex--;
            }
        }
        if (leftIndex < endIndex) {
            steps += arraySort(array, leftIndex, endIndex);
        }
        if (rightIndex > startIndex) {
            steps += arraySort(array, startIndex, rightIndex);
        }
        return steps;
    }
}
