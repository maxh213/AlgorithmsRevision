
/**
 * @author Max
 * @version 2014.04.18
 */
public class BinaryChopSearch {
    private int[] sortedArray;
    public BinaryChopSearch() {
       ArrayGenerator arrayGenerator = new ArrayGenerator();
       sortedArray = arrayGenerator.getSortedArray();
       int randomSearchValue = arrayGenerator.getSearchValue();
       System.out.println(arraySearch(sortedArray, randomSearchValue));
       System.out.println(arraySearch(sortedArray, -500));
    }
    
    /**
     * returns the time taken to complete the search
     */
    public String arraySearch(int[] array, int searchItem) {
        int lowIndex = 0, highIndex = array.length - 1, steps = 0;
        while (lowIndex <= highIndex) {
            steps++;
            int index = (lowIndex + highIndex) / 2;
            if (array[index] == searchItem) {
                return "Binary Chop search on a sorted array took " + steps + " steps. Item found.";
            } else if (array[index] < searchItem) {
                lowIndex = index + 1;
            } else {
                highIndex = index - 1;
            }
        }
        return "Binary Chop search on a sorted array took " + steps + " steps. Item not found.";
    }
}
