package propeersDSACourseAssignments;

import java.util.Scanner;

public class CheckIfArrayIsSorted {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("please enter size of the array : ");
        int n = sc.nextInt();
        System.out.println("please enter array values : ");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        sc.close();
        System.out.println("isSorted?: "+isSortedIterative(arr));
        System.out.println("isSorted?: "+isSortedRecursive(arr,0));
        System.out.println("isSorted?: "+ isSortedRecursiveWithDirectionState(arr,0,0));
    }
    /*
     * Approach 1: Iterative
     *
     * Logic:
     * 1. Start from the beginning of the array.
     * 2. Skip equal adjacent elements until we find the first unequal pair.
     * 3. This first unequal pair determines the direction:
     *      arr[i] < arr[i + 1] -> ascending
     *      arr[i] > arr[i + 1] -> descending
     * 4. Check the remaining elements according to that direction.
     *
     * Example:
     * [1, 1, 2, 3, 3]
     *      ^
     * First unequal pair is 1 < 2 -> ascending.
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    private static boolean isSortedIterative(int[] arr) {
        if(arr.length == 0) return true;
        int i = 0;
        // Skip equal elements until direction can be determined
        while(i+1 < arr.length){
            if(arr[i] == arr[i+1])  i++;
            else break;
        }
        // All elements are equal
        if(i == arr.length-1){
            return true;
        }
        // First unequal pair determines the direction
        if(arr[i] < arr[i+1]) {
            return checkSorted(arr,"asc",i+1);
        }
        else if(arr[i] > arr[i+1]) {
            return checkSorted(arr,"desc",i+1);
        }
        return false;
    }
    /*
     * Helper method for the iterative approach.
     *
     * Logic:
     * For ascending order:
     *      arr[i] should never be greater than arr[i + 1].
     *
     * For descending order:
     *      arr[i] should never be smaller than arr[i + 1].
     *
     * We return false immediately when the ordering is violated.
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    static boolean checkSorted(int[] arr, String order, int i){
        switch (order) {
            case "asc":
                for (; i <= arr.length - 2; i++) {
                    if (arr[i] > arr[i + 1]) {
                        return false;
                    }
                }
                break;
            case "desc":
                for (; i <= arr.length - 2; i++) {
                    if (arr[i] < arr[i + 1]) {
                        return false;
                    }
                }
        }
        return true;
    }
    /*
     * Approach 2: Recursive
     *
     * Logic:
     * 1. Compare the current element with the next element.
     * 2. Skip equal elements.
     * 3. The first unequal pair determines whether the array is
     *    ascending or descending.
     * 4. Once direction is determined, recursively check the
     *    remaining pairs.
     *
     * Base Case:
     *      If i reaches the last element, there is no next element
     *      left to compare, so the array is sorted.
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     *      O(n) recursion call stack in the worst case.
     */
    private static boolean isSortedRecursive(int[] arr,int i) {
        // No pair left to compare
        if(i >= arr.length-1) return true;
        if(arr[i] == arr[i+1]) return isSortedRecursive(arr,++i);
        // Equal elements do not determine direction
        if(i == arr.length-1){
            return true;
        }
        // First unequal pair determines direction
        if(arr[i] < arr[i+1]) {
            return checkSortedRecursive(arr,"asc",i+1);
        }
        else if(arr[i] > arr[i+1]) {
            return checkSortedRecursive(arr,"desc",i+1);
        }
        return false;
    }
    /*
     * Helper method for recursive approach.
     *
     * Logic:
     * Continue comparing adjacent elements recursively.
     *
     * For ascending:
     *      arr[i] <= arr[i + 1]
     *
     * For descending:
     *      arr[i] >= arr[i + 1]
     *
     * If any pair violates the expected order, return false.
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     *      Due to recursive calls.
     */
    static boolean checkSortedRecursive(int[] arr, String order, int i){
        // No pair left to compare
        if(i >= arr.length-1) return true;
        // Equal values are valid for both ascending and descending
        if(arr[i] == arr[i+1]) return checkSortedRecursive(arr,order,++i);
        switch (order) {
            case "asc":
                if (arr[i] > arr[i + 1])  {
                    return false;
                }
                break;
            case "desc":
                if (arr[i] < arr[i + 1]) {
                        return false;
                    }
                break;
        }
        return checkSortedRecursive(arr,order,i+1);
    }
    /*
     * Approach 3: Recursive with direction state
     *
     * direction values:
     *      0  -> direction not determined
     *      1  -> ascending
     *     -1  -> descending
     *
     * Logic:
     * 1. Compare adjacent elements.
     * 2. Ignore equal elements because they don't tell us the direction.
     * 3. When the first unequal pair is found, determine the direction.
     * 4. For every following pair, verify that it follows the same direction.
     *
     * Example:
     * [1, 1, 2, 3, 3]
     *
     * Initially:
     *      direction = 0
     *
     * 1 == 1 -> direction still 0
     *
     * 1 < 2 -> direction = 1 (ascending)
     *
     * 2 < 3 -> valid
     * 3 == 3 -> valid
     *
     * Result -> true
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     *      Due to recursive call stack.
     */
    static boolean isSortedRecursiveWithDirectionState(int[] arr, int i, int direction){
        // No pair left to compare
        if(i>=arr.length-1) return true;
        // Equal elements don't determine direction
        if(arr[i] == arr[i+1]) return isSortedRecursiveWithDirectionState(arr,++i,direction);
        // Determine direction using the first unequal pair
        if(direction == 0) {
            direction = arr[i] > arr[i+1] ? -1 : 1;
        }
        // Direction is descending but current pair is ascending
        else if(direction == -1 && arr[i] < arr[i+1] ) return false;
        // Direction is ascending but current pair is descending
        else if(direction == 1 && arr[i] > arr[i+1] ) return false;
        // Check the next pair
        return isSortedRecursiveWithDirectionState(arr,++i,direction);
    }
}
/*

We compare arr[i] with arr[i + 1].

Therefore:
    i + 1 must be a valid index.

Last valid index = arr.length - 1

When:
    i >= arr.length - 1

there is no next element to compare.

Therefore:
    return true;

*/