package propeersDSACourseAssignments;

import java.util.Scanner;

public class RotatedSortedArray {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("please enter size of the array : ");
        int n = sc.nextInt();
        System.out.println("please enter array values : ");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("the number of times the array is rotated : "+noOfTimesArrayIsRotated(arr));
        System.out.println("please enter the number to find : ");
        int k = sc.nextInt();
        sc.close();
        System.out.println("the number requested is present at index : "+searchInRotatedArray(arr,k));
    }

    /*
    * no. of times array is rotated = index of min element in the sorted element
    * linear search to find min. of element of the array = O(n)
    * to optimize as its sorted , we use binary search
    * we need two things in binary search
    * condition which says this is the element we are trying to find and which half to discard
    * condition for min. element is the mid is less than both the elements on its left and right
    * condition to discard is: when mid is compared with start and end indexes the min.
    * element is found in the unsorted array
    * first we need next and prev elements of min
    * next = mid + 1 % N (% N - so that it doesn't give array out of bounds and rotates to first index)
    * prev = mid +N -1 % N(%N - same as above)
    * assuming all elements are distinct in array
    *
    * */
    /*
    time -O(logn)
    space -O(1)
     */
    private static int noOfTimesArrayIsRotated(int[] arr) {
        if (arr.length == 0) {
            return -1;
        }
        int low = 0;
        int n= arr.length;
        int high = n-1;
        while (low <= high) {
            int mid = low + (high - low)/2;
            int next = (mid + 1) % n;
            int prev = (mid + n-1) % n;
            if(arr[mid] <= arr[next] && arr[mid] <= arr[prev]) {
                return mid;
            }
            else if(arr[low] <= arr[mid]) {
                    low = mid+1;
            }
            else{
                high = mid-1;
            }
        }
        return -1;
    }
    /*
    * as the array is sorted and rotated at a element
    * the sorted array changes at the min. element
    * elements from start to min - 1 are sorted
    * elements from min to end are sorted
    * so apply binary search twice*/
    /*
    time -O(logn)
    space -O(logn) - since i used recursive bs
     */
    private static int searchInRotatedArray(int[] arr, int k) {
        int minElementIndex= noOfTimesArrayIsRotated(arr);
        int leftBS = binarySearchRecursive(arr,k,0,minElementIndex-1);
        int rightBS = binarySearchRecursive(arr,k,minElementIndex,arr.length-1);
        return leftBS ==-1?rightBS:leftBS;
    }
    /*time -O(logn)
    space -O(1)*/
    private static int binarySearch(int[] arr, int k) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            //int mid = (low + high) / 2;
            int mid =low+(high-low)/2;
            if (arr[mid] == k) {
                return mid;
            }
            else if (arr[mid] < k) {
                low = mid + 1;
            }
            else if (arr[mid] > k) {
                high = mid - 1;
            }
        }
        return -1;
    }
    /*
    time -O(logn)
    space -O(logn)
     */
    private static int binarySearchRecursive(int[] arr, int k,int low,int high) {
        if (low > high) return -1;
        //int mid = (low + high) / 2;
        int mid =low+(high-low)/2;
        if (arr[mid] == k) {
            return mid;
        }
        else if (arr[mid] < k) {
            return binarySearchRecursive(arr, k, mid + 1, high);
        }
        else if (arr[mid] > k) {
            return binarySearchRecursive(arr, k, low ,mid - 1);
        }
        return -1;
    }
}
