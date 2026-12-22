package propeersDSACourseAssignments;

import java.util.Scanner;

public class LinearSearch {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("please enter size of the array : ");
        int n = sc.nextInt();
        System.out.println("please enter array values : ");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("please enter key to find : ");
        int key = sc.nextInt();
        sc.close();
        System.out.println("key found at index: "+linearSearchRecursive(arr,0,key));
        System.out.println("key found at index: "+linearSearchIterative(arr,key));
    }
    /*
         Check current index
              ↓
        key found? ── yes → return index
              │
              no
              ↓
        is this the end? → yes → return -1
              │
              no
              ↓
        search index + 1
    */
    /*
     * Linear Search - Recursive
     *
     * Logic:
     * 1. Start searching from the given index.
     * 2. If index reaches the end of the array, the key doesn't exist.
     *    Return -1.
     * 3. If arr[index] == key, return the current index.
     * 4. Otherwise, recursively search from the next index.
     *
     * Example:
     * arr = [10, 20, 30, 40]
     * key = 30
     *
     * index = 0 → 10 != 30 → search index 1
     * index = 1 → 20 != 30 → search index 2
     * index = 2 → 30 == 30 → return 2
     *
     * Time Complexity:
     * Best Case: O(1)  -> key is at the first index
     * Worst Case: O(n) -> key is at the last index or not present
     * Average Case: O(n)
     *
     * Space Complexity:
     * O(n) -> recursion call stack in the worst case.
     */
    private static int linearSearchRecursive(int[] arr, int index, int key) {
        // Base case: reached the end without finding the key
        if (index >= arr.length) return -1;
        // Key found
        if (key == arr[index]) return index;
        // Search the remaining array
        return linearSearchRecursive(arr, index+1, key);
    }
    /*
     * Linear Search - Iterative
     *
     * Logic:
     * 1. Traverse the array from left to right.
     * 2. Compare every element with the key.
     * 3. Return the index as soon as the key is found.
     * 4. If the loop finishes, the key doesn't exist.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(n)
     * Average Case: O(n)
     *
     * Space Complexity:
     * O(1)
     */
    private static int linearSearchIterative(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (key == arr[i]) return i;
        }
        return -1;
    }

}
/*
Iterative:

i = 0
 ↓
i = 1
 ↓
i = 2
 ↓
i = 3
 ↓
not found → -1

Recursive:

search(0)
   ↓
search(1)
   ↓
search(2)
   ↓
search(3)
   ↓
-1

how the repetition is represented :
The iterative version keeps the state in i inside the loop.
The recursive version keeps the state in the call stack + index parameter.
 */