package propeersDSACourseAssignments;

public class cyclicSort {
    /*
        case 1: no duplicates
        Since values are 0..n-1
        value 0 → index 0
        value 1 → index 1
        value 2 → index 2
        value 3 → index 3

        Time O(n)-
        It looks like we might repeatedly swap at the same index, but every swap puts at least one element into its correct position.
        Space: O(1)
        This pattern is commonly called Cyclic Sort.

        case 2:
        0..n-1 + DUPLICATES
                ↓
        Cannot assume value has one unique destination
                ↓
        frequency count and iterate to insert but space is not O(1)


     */
    private static void sort(int[] arr) {
        int i = 0;

        while (i < arr.length) {

            if (arr[i] != i) {
                swap(arr, i, arr[i]);
            } else {
                i++;
            }
        }
    }
    private static void swap(int[] arr, int num1, int num2) {
        int temp = arr[num2];
        arr[num2] = arr[num1];
        arr[num1] = temp;
    }
    //time - O(n)
    //space -O(n)
    private static void sortWithDuplicates(int[] arr) {

        int n = arr.length;
        int[] count = new int[n];

        // Count frequency of each number
        for (int num : arr) {
            count[num]++;
        }

        // Put the numbers back in sorted order
        int index = 0;

        for (int num = 0; num < n; num++) {

            while (count[num] > 0) {
                arr[index] = num;
                index++;
                count[num]--;
            }
        }
    }
}
/*
    0/1
     ↓
    Two-pointer partition

    0/1/2
     ↓
    Three-way partition / Dutch National Flag

    0..n-1, unique
     ↓
    Cyclic sort

    0..n-1, duplicates
     ↓
    Frequency counting / counting sort
 */