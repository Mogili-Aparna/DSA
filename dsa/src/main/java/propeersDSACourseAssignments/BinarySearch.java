package propeersDSACourseAssignments;

import java.util.Scanner;

public class BinarySearch {
    /*can be used only when array is sorted */
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("please enter size of the array : ");
        int n = sc.nextInt();
        System.out.println("please enter array values : ");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("please enter the number to find : ");
        int k = sc.nextInt();
        sc.close();
        System.out.println("the number requested is present at index : "+binarySearch(arr,k));
        System.out.println("the number requested is present at index : "+binarySearchRecursive(arr,k,0,arr.length-1));
    }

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
