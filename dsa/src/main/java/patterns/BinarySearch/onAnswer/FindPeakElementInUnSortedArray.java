package patterns.BinarySearch.onAnswer;

import java.util.Scanner;

public class FindPeakElementInUnSortedArray {
 public int findPeakElement(int[] nums) {
     if(nums.length == 1)
         return 0;
     int low = 0;
     int high = nums.length - 1;
     int mid, next, prev;
     while (low <= high) {
         mid = low + (high - low) / 2;
         next = mid + 1;
         prev = mid - 1;
         //first and second are compared
         if (mid == 0 && next < nums.length && nums[mid] > nums[next]) {
             return mid;
         }
         //last and last but one are compared.
         if (mid == nums.length - 1 && prev >= 0 && nums[mid] > nums[prev]) {
             return mid;
         }
         if (next < nums.length && prev >= 0 && nums[mid] > nums[next] && nums[mid] > nums[prev]) {
             return mid;
         }
         if (next < nums.length && nums[mid] < nums[next]) {
             low = mid + 1;
         } else {
             high = mid - 1;
         }
     }
     return -1;
 }

    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("please enter size of the array : ");
        int n = sc.nextInt();
        System.out.println("please enter array values: ");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        sc.close();
        FindPeakElementInUnSortedArray findPeakElementInUnSortedArray =new FindPeakElementInUnSortedArray();
        System.out.println("peak element is : "+findPeakElementInUnSortedArray.findPeakElement(arr));
        System.out.println("peak element is : "+findPeakElementInUnSortedArray.findPeakElementOptimized(arr));
    }
    /*
    * mid + 1 is always valid because low < high.
    * We never need to access mid - 1.
    * If the peak is at index 0, the search can converge to 0.
    * If the peak is at the last index, the search can converge to n-1.
    * If there's only one element, low == high == 0 immediately.
    * */
    public int findPeakElementOptimized(int[] nums) {

        int low = 0;
        int high = nums.length - 1;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (nums[mid] < nums[mid + 1]) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }

}
//validated test cases :
// i/p : 1,2,1,3,5,6,4 o/p : 5
//i/p : 1,2,3,1 o/p :2
// i/p : 9,2,3,1 o/p : there are two 9 and 2 the program will return 2 , anyone of the peak is fine right
//i/p :[9,2] o/p :0
//i/p :[9] o/p :0
//i/p :[1,2,3] o/p :2
//leetcode has no duplicates constraint so didn't test that and it also mentioned atleast one element will be present so i didn't test that also

/*
    * Similar problem:

    * find max element in bitonic array.
    * firstly, what is bitonic array? it's something which first increases monotonically and then monotonically decreases
    * ex 1 4 6 8 12 5 3 0
    *    /\
    *   /  \
    *  /    \
    * /      \
    * so from definition and diagram above there is only one max element and that is the peak element
    * so, the answer for this question is also finding peak element of an array.
 */

