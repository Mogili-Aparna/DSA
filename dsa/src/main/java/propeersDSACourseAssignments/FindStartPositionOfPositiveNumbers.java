package propeersDSACourseAssignments;

import java.util.Scanner;

public class FindStartPositionOfPositiveNumbers {
    /*
    * problem 2 -> sorted array -> negative and positive numbers find starting point of positive number.
    * */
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
        System.out.println("start position of +ve numbers is : "+findStartPositionOfPositiveNumbers(arr));
    }
    /*
        assuming :i/p is always sorted array.
        returning -1 if the array has all negative integers
        if arr has all positive integers first index i.e, zero will be returned ,
        no need of any logic change
        how to treat zero? positive or negative? ignored in my code neither _ve or -ve
     */
    private static int findStartPositionOfPositiveNumbers(int[] arr) {
        int start = 0;
        int end = arr.length-1;
        while (start <= end) {
            int mid = start + (end-start)/2;
            if(arr[mid]>0){
                end = mid-1;
            }
            else {
                start = mid+1;
            }
        }
        return start > arr.length-1?-1:start ;
    }
}
