
/**
 * @author Max
 * @version 2014.04.18
 */
public class LinearSearch {
    /**
     * returns a string describing the number of steps taken to complete the search
     */
    public static String arraySearch(int[] array, int searchItem, String arrayType) {
        int steps = 0;
        for (int i = 0; i < array.length; i++) {
            steps++;
            if (array[i] == searchItem) {
                return "Linear search on "+ arrayType +" array took "+ steps +" steps. Item found.";
            } 
        }
        return "Linear search on "+ arrayType +" array took "+ steps +" steps. Item not found.";
    }
}
