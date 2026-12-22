package propeersDSACourseAssignments;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class SeparateOsAnd1s {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("please enter size of the array : ");
        int n = sc.nextInt();
        System.out.println("please enter array values : ");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        separateOsAnd1s(arr);
        System.out.println("separated array : ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }
    //time -O(n), space -O(1)
    private static void separateOsAnd1s(int[] arr) {
        int low = 0;
        int high = arr.length - 1;

        while (low < high) {

            while (arr[low] == 0 && low < high) {
                low++;
            }

            while (arr[high] == 1 && low < high) {
                high--;
            }

            if (low < high) {
                swap(arr, low, high);
                low++;
                high--;
            }
        }
    }

    private static void swap(int[] arr, int num1, int num2) {
        int temp = arr[num2];
        arr[num2] = arr[num1];
        arr[num1] = temp;
    }

}
