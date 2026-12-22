package patterns.BinarySearch;

import java.util.Scanner;
/*
                    Binary Search
                         |
        ┌────────────────┼────────────────┐
        ↓                ↓                ↓
   Ascending         Descending      Order Agnostic
        |
        ↓
  ┌─────┴──────────┐
  ↓                ↓
First             Last
Occurrence       Occurrence
  └─────┬──────────┘
        ↓
      Count

 Binary search = repeatedly eliminate half of the search space.
 The variations mostly change what you do when arr[mid] == k or which direction you move based on ordering.
 */
public class BinarySearch {
    /*can be used only when array is sorted */
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ascending Order -BS:");
        System.out.println("please enter size of the array : ");
        int n = sc.nextInt();
        System.out.println("please enter array values in ascending order : ");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("please enter the number to find : ");
        int k = sc.nextInt();
        System.out.println("the number requested is present at index : "+binarySearchASC(arr,k));
        System.out.println("the number requested is present at index : "+binarySearchRecursive(arr,k,0,arr.length-1));
        System.out.println("Descending Order -BS:");
        System.out.println("please enter size of the array : ");
        n = sc.nextInt();
        arr = new int[n];
        System.out.println("please enter array values in descending order : ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("please enter the number to find : ");
         k = sc.nextInt();
        System.out.println("the number requested is present at index : "+binarySearchDESC(arr,k));
        System.out.println("Order Agnostic Binary Search :");
        System.out.println("please enter size of the array : ");
        n = sc.nextInt();
        arr = new int[n];
        System.out.println("please enter array values : ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("please enter the number to find : ");
        k = sc.nextInt();
        System.out.println("the number requested is present at index : "+binarySearch(arr,k));
        System.out.println("First , last and Count of an element in sorted array :");
        System.out.println("please enter size of the array : ");
        n = sc.nextInt();
        arr = new int[n];
        System.out.println("please enter array values in ascending order: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("please enter the number to find : ");
        k = sc.nextInt();
        System.out.println("the number requested is present at index (first): "+binarySearchFirstOccurrence(arr,k));
        System.out.println("the number requested is present at index (last): "+binarySearchLastOccurrence(arr,k));
        System.out.println("No. of times the element is repeated in the array :"+binarySearchCount(arr,k));
        sc.close();
    }

    private static int binarySearchASC(int[] arr, int k) {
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
    private static int binarySearchDESC(int[] arr, int k) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid =low+(high-low)/2;
            if (arr[mid] == k) {
                return mid;
            }
            else if (arr[mid] < k) {
                high = mid - 1;
            }
            else if (arr[mid] > k) {
                low = mid + 1;
            }
        }
        return -1;
    }
    private static int binarySearch(int[] arr, int k) {
        if (arr.length == 0) return -1;

        if (arr[0] < arr[arr.length - 1]) {
            return binarySearchASC(arr, k);
        }
        else if (arr[0] > arr[arr.length - 1]) {
            return binarySearchDESC(arr, k);
        }
        else {
            return arr[0] == k ? 0 : -1;
        }
    }
    //writing for Asc order.
    private static int binarySearchFirstOccurrence(int[] arr, int k) {
        int low = 0;
        int high = arr.length - 1;
        int result = -1;
        while (low <= high) {
            int mid = low+(high-low)/2;
            if (arr[mid] == k) {
                result = mid;
                high = mid - 1;//continue search in left side as we need first occurrence of the element.
            }
            else if (arr[mid] < k) {
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return result;
    }
    //writing for Asc order.
    private static int binarySearchLastOccurrence(int[] arr, int k) {
        int low = 0;
        int high = arr.length - 1;
        int result = -1;
        while (low <= high) {
            int mid = low+(high-low)/2;
            if (arr[mid] == k) {
                result = mid;
                low = mid + 1;//continue search in right side as we need last occurrence of the element.
            }
            else if (arr[mid] < k) {
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return result;
    }
    /*
     count of element in ASC sorted array.
     count = last occurrence-first occurrence +1
    */
    private static int binarySearchCount(int[] arr, int k) {
        int first = binarySearchFirstOccurrence(arr,k);
        int last = binarySearchLastOccurrence(arr,k);
        return first == -1 || last ==-1? -1 :last - first + 1;
    }
}
