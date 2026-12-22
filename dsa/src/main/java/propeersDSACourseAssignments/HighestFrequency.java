package propeersDSACourseAssignments;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class HighestFrequency {
    /*
     * Problem:
     * Find the element with the highest frequency in an array.
     *
     * Assumptions:
     * - Array can be unsorted.
     * - If multiple elements have the same maximum frequency,
     *   return any one of them.
     *
     * ------------------------------------------------------------
     * 1) HashMap - Iterative
     *
     * Count the frequency of every element using a HashMap,
     * then traverse the frequency map to find the maximum.
     *
     * Time:
     *   O(n) for frequency counting
     *   O(k) for finding maximum, where k = number of distinct elements
     *   Overall: O(n)
     *
     * Space:
     *   O(k), worst case O(n)
     *
     * ------------------------------------------------------------
     * 2) HashMap - Recursive
     *
     * Replace the array traversal loop with recursion.
     *
     * index  -> current position in the array
     * fc     -> frequency map
     * maxFreq -> maintains current maximum frequency and number
     *
     * At every recursive call:
     *   1. Update frequency of arr[index].
     *   2. Update maximum if necessary.
     *   3. Recurse with index + 1.
     *
     * Base case:
     *   index >= arr.length
     *
     * Time:
     *   O(n) average
     *
     * Space:
     *   O(n) for HashMap
     *   O(n) recursion stack
     *   Overall: O(n)
     *
     * ------------------------------------------------------------
     * 3) Brute Force - No Extra Data Structure
     *
     * For every element, count how many times it occurs
     * by scanning the entire array.
     *
     * Time: O(n²)
     * Space: O(1)
     *
     * ------------------------------------------------------------
     * 4) Sorting
     *
     * Sort the array first and count consecutive equal elements.
     *
     * Time: O(n log n)
     * Space: depends on sorting algorithm
     *
     * ------------------------------------------------------------
     * 5) Frequency Array
     *
     * If the range of possible values is known and small,
     * use an array instead of a HashMap.
     *
     * Example:
     * values are guaranteed to be between 0 and 100
     *
     * Time: O(n + range)
     * Space: O(range)
     */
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
        System.out.println("Number which has occurred max no. of times  ?: " + highestFrequency(arr));
        HashMap<Integer, Integer> fc = new HashMap<>();
        MaxFreq maxFreq = new MaxFreq(Integer.MIN_VALUE,Integer.MIN_VALUE);
        highestFrequencyRecursive(arr,0,fc,maxFreq);
        System.out.println("Number which has occurred max no. of times  ?: " +maxFreq.getMaxNum());
    }
    /*
    * Assumptions:
    * array can be unsorted
    * If multiple numbers have the same maximum frequency, return any one of them.
    * Time : O(n) for frequency count map + O(K) for finding max frequency, where k is distinct numbers and k<=n , total : O(n)
    * Space : O(n) for hashmap
    * */
    private static int highestFrequency(int[] arr) {
        if(arr.length == 0) return 0;
        HashMap<Integer, Integer> fc = new HashMap<>();
        // Count frequencies
        for(int i = 0; i < arr.length; i++){
            fc.put(arr[i], fc.getOrDefault(arr[i], 0) + 1);
        }
        int maxFreq = Integer.MIN_VALUE;
        int maxNum = Integer.MIN_VALUE;
        // Find element Max frequency
        for(Map.Entry<Integer, Integer> entry : fc.entrySet()){
            if(entry.getValue() > maxFreq){
                maxFreq = entry.getValue();
                maxNum = entry.getKey();
            }
        }
        return maxNum;
    }
    /*
    * Assumptions:
    * array can be unsorted
    * max frequency can be same for one or more numbers returning the first occurring number.
    */
    private static int highestFrequency1(int[] arr) {
        if (arr.length == 0) return 0;

        HashMap<Integer, Integer> fc = new HashMap<>();

        // Count frequencies
        for (int i = 0; i < arr.length; i++) {
            fc.put(arr[i], fc.getOrDefault(arr[i], 0) + 1);
        }

        int maxFreq = 0;
        int maxNum = 0;

        // Traverse original array, so ties favor first occurrence
        for (int i = 0; i < arr.length; i++) {
            if (fc.get(arr[i]) > maxFreq) {
                maxFreq = fc.get(arr[i]);
                maxNum = arr[i];
            }
        }

        return maxNum;
    }
    //same algorithm + different traversal mechanism
    /*
        for loop
           ↓
        identify loop state
           ↓
        identify termination condition
           ↓
        pass loop state as parameters
           ↓
        make recursive call with next state
    * */
    /*
        arr[index]
           ↓
        update frequency
           ↓
        if this frequency > current max
               ↓
        update max
           ↓
        recurse(index + 1)
        for [4, 2, 4, 3, 2, 4]
        index 0 → 4 → freq(4)=1 → max = 4:1
        index 1 → 2 → freq(2)=1
        index 2 → 4 → freq(4)=2 → max = 4:2
        index 3 → 3 → freq(3)=1
        index 4 → 2 → freq(2)=2
        index 5 → 4 → freq(4)=3 → max = 4:3
        index 6 → base case
        As we are updating the max during the original array traversal,
        the recursive version naturally gives you the first occurring number in case of a tie.
     */

    private static void highestFrequencyRecursive(
            int[] arr,
            int index,
            HashMap<Integer, Integer> fc,
            MaxFreq maxFreq) {

        if (index >= arr.length) return;
        //frequency count
        int val = fc.getOrDefault(arr[index], 0) + 1;
        fc.put(arr[index], val);
        //find max untill this point - eventually we will get the max a the end
        if (val > maxFreq.getMaxFreq()) {
            maxFreq.setMaxFreq(val);
            maxFreq.setMaxNum(arr[index]);
        }
        highestFrequencyRecursive(arr, index + 1, fc, maxFreq);
    }
static class MaxFreq {
    int maxFreq;
    int maxNum;
    public MaxFreq(int maxFreq, int maxNum) {
        this.maxFreq = maxFreq;
        this.maxNum = maxNum;
    }

    public int getMaxFreq() {
        return maxFreq;
    }

    public void setMaxFreq(int maxFreq) {
        this.maxFreq = maxFreq;
    }

    public int getMaxNum() {
        return maxNum;
    }

    public void setMaxNum(int maxNum) {
        this.maxNum = maxNum;
    }
}
}

/*
* if HashMap isn't allowed.
- brute-force counting → O(n²), O(1)
- sorting → O(n log n), then count consecutive values
- if the value range is constrained, perhaps an array/frequency table
*
* */