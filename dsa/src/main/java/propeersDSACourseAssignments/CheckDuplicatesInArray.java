package propeersDSACourseAssignments;

import java.util.HashSet;
import java.util.Scanner;

public class CheckDuplicatesInArray {
    /*
     * Problem:
     * Check whether an array contains duplicate elements.
     *
     * The problem does not specify whether the array is sorted.
     *
     * Approaches:
     *
     * 1) Brute force
     *    Compare every element with every other element.
     *    Time  : O(n²)
     *    Space : O(1)
     *
     * 2) Sorted array
     *    Compare adjacent elements because any duplicate must appear
     *    next to each other.
     *    Time  : O(n)
     *    Space : O(1)
     *
     * 3) Unsorted array - HashSet
     *    Keep track of elements already seen.
     *
     *    HashSet.add():
     *      true  -> element was not already present
     *      false -> element was already present -> duplicate found
     *
     *    Time  : O(n) average
     *    Space : O(n)
     *
     * 4) Sort + adjacent comparison
     *    Sort the array and then compare adjacent elements.
     *
     *    Sorting  : O(n log n)
     *    Checking : O(n)
     *    Total    : O(n log n)
     *    Space    : depends on sorting algorithm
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
        System.out.println("hasDuplicates?: "+hasDuplicatesBruteForce(arr));
        System.out.println("hasDuplicates?: "+hasDuplicatesInSortedArray(arr));
        System.out.println("hasDuplicates?: "+hasDuplicatesHashSet(arr));
        HashSet<Integer> set = new HashSet<>();
        System.out.println("hasDuplicates?: "+ hasDuplicatesRecursive(arr,0,set));
    }

    private static boolean hasDuplicatesHashSet(int[] arr) {
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < arr.length; i++) {
            if(!set.add(arr[i])) return true;
        }
        return false;
    }
    /*
    * Iterative                  Recursive

        i++                         i + 1
        loop condition              base case
        loop body                   recursive call
        set persists                set passed to next call
    * */
    private static boolean hasDuplicatesRecursive(int[] arr, int i,HashSet<Integer> set) {
        if(i >= arr.length) return false;
        if(!set.add(arr[i])) return true;
        return hasDuplicatesRecursive(arr,i+1,set);
    }
    private static boolean hasDuplicatesBruteForce(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    return true;
                }
            }
        }
        return false;
    }
    private static boolean hasDuplicatesInSortedArray(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] == arr[i + 1]) {
                return true;
            }
        }
        return false;
    }

}
/*
    Unsorted + want O(n)       → HashSet
    Sorted + want O(1) space   → adjacent comparison
    No extra space              → brute force
    Can modify array            → sort + adjacent
    Need recursion              → recursively traverse + preserve state
*/