import java.util.*;
/**
 * A class with a method (organizeNums) that sorts a list of 
 * integers and converts them into a LinkedList, and a main 
 * method that captures a list of integers from the user 
 * to test the organizeNums method.
 * @author Mussie Fitsum
 * @version 1.0.0
 * @since Week 4 of CSC6301
 */

public class NumList {
    /**
     * This method sorts an input list of integers and turns it into a LinkedList
     * @param n is the input list that will be sorted and converted to a LinkedList
     * @return the sorted LinkedList
     * @since Week 4 of CSC6301
     */
    public static LinkedList<Integer> organizeNums(List<Integer> n) {
        // Sorts input list of integers and prepares a LinkedList container
        Collections.sort(n);
        LinkedList<Integer> nums = new LinkedList<>();

        // Loops through the sorted list of integers and adds each element to the end of the empty LinkedList
        for (int i = 0; i < n.size(); i++) {
            nums.add(n.get(i));
        }
        return nums;
    }

    /**
     * The main method of the class that captures the user's inputed
     * list of numbers, and converts it into a list of integers that can
     * be used to test the organizeNums method.
     * @param args default parameter for the main method - not used
     * @since Week 4 of CSC6301
     */
    public static void main(String[] args) {
        // Captures the raw user input that represents the list of integers
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a list of comma-separated integers: ");
        String list = sc.nextLine();

        // Converts user input into a list of integers through split by comma, space trimming, and converting to integers
        List<Integer> input = new ArrayList<>(Arrays.stream(list.split(","))
                                    .map(String::trim)
                                    .map(Integer::parseInt)
                                    .toList()
        );
        sc.close();

        // Tests the results of the sorting and conversion to LinkedList method
        System.out.println(organizeNums(input));
    }
}