package gr.aueb.dt.ch6;

/**
 * Counts the occurences of a specific valye in an array.
 * For example, given the array {1,2,3,8,8,3,2,5} and the value is 5
 * The count would ve 2 since the 5 appears twice in the array.
 */

public class ArrayCountApp {
    public static void main(String[] args) {

    }


    /**
     * Counts how many times a specific value appears in the given array.
     *
     * @param arr   the array to search
     * @param value the valye to count
     * @return the number of times the value appears in the array
     */

    public static int getCount(int[] arr, int value) {
        int count = 0;

        for (int elem : arr) {
            if (elem == value) count++;
        }
        return count;
    }

}
