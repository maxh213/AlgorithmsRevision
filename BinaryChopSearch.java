
/**
 * @author Max
 * @version 2014.04.18
 */
public class BinaryChopSearch {
    /**
     * returns a string describing the number of steps taken to complete the search
     */
    public static String arraySearch(int[] array, int searchItem) {
        int lowIndex = 0, highIndex = array.length - 1, steps = 0;
        while (lowIndex <= highIndex) {
            steps++;
            int index = lowIndex + (highIndex - lowIndex) / 2;
            if (array[index] == searchItem) {
                return "Binary Chop search on a sorted array took " + steps + " steps. Item found.";
            }
            if (array[index] < searchItem) {
                lowIndex = index + 1;
            } else {
                highIndex = index - 1;
            }
        }
        return "Binary Chop search on a sorted array took " + steps + " steps. Item not found.";
    }
}
