package trees.heap;

import java.util.Arrays;

class HeapPractice {

    /*
     * Builds a Min Heap from an unsorted array using bottom-up construction.
     * The last non-leaf node is at index (n / 2) - 1.
     */
    static void buildMinHeap(int[] arr) {
        if (arr == null || arr.length == 0) return;
        heapifyDownMin(arr, (arr.length / 2) - 1);
    }

    /*
     * Outer traversal: process non-leaf nodes from the last one back to root.
     * The inner method repairs the subtree rooted at the current index.
     */
    private static void heapifyDownMin(int[] arr, int nonLeafIndex) {
        if (nonLeafIndex < 0 || nonLeafIndex >= arr.length) return;

        placeValueInCorrectPositionMin(arr, nonLeafIndex);
        heapifyDownMin(arr, nonLeafIndex - 1);
    }

    /*
     * Inner heapify-down: restore the Min Heap property in this subtree.
     * Continue from the child's index if the current value is swapped down.
     */
    private static void placeValueInCorrectPositionMin(int[] arr, int nonLeafIndex) {
        if (nonLeafIndex < 0 || nonLeafIndex >= arr.length) return;

        int leftIndex = nonLeafIndex * 2 + 1;
        int rightIndex = nonLeafIndex * 2 + 2;
        int minIndex = nonLeafIndex;

        // Consider each child only if that child exists.
        if (leftIndex < arr.length && arr[leftIndex] < arr[minIndex]) {
            minIndex = leftIndex;
        }
        if (rightIndex < arr.length && arr[rightIndex] < arr[minIndex]) {
            minIndex = rightIndex;
        }

        // The current node is already <= both existing children.
        if (minIndex == nonLeafIndex) return;

        // Move the smaller child up and the current value down.
        swap(arr, nonLeafIndex, minIndex);

        // The displaced value may still violate the heap property below.
        placeValueInCorrectPositionMin(arr, minIndex);
    }

    /* Builds a Max Heap from an unsorted array using bottom-up construction. */
    static void buildMaxHeap(int[] arr) {
        if (arr == null || arr.length == 0) return;
        heapifyDownMax(arr, (arr.length / 2) - 1);
    }

    /* Outer traversal: process non-leaf nodes from the last one back to root. */
    private static void heapifyDownMax(int[] arr, int nonLeafIndex) {
        if (nonLeafIndex < 0 || nonLeafIndex >= arr.length) return;

        placeValueInCorrectPositionMax(arr, nonLeafIndex);
        heapifyDownMax(arr, nonLeafIndex - 1);
    }

    /* Inner heapify-down: restore the Max Heap property in this subtree. */
    private static void placeValueInCorrectPositionMax(int[] arr, int nonLeafIndex) {
        if (nonLeafIndex < 0 || nonLeafIndex >= arr.length) return;

        int leftIndex = nonLeafIndex * 2 + 1;
        int rightIndex = nonLeafIndex * 2 + 2;
        int maxIndex = nonLeafIndex;

        // Consider each child only if that child exists.
        if (leftIndex < arr.length && arr[leftIndex] > arr[maxIndex]) {
            maxIndex = leftIndex;
        }
        if (rightIndex < arr.length && arr[rightIndex] > arr[maxIndex]) {
            maxIndex = rightIndex;
        }

        // The current node is already >= both existing children.
        if (maxIndex == nonLeafIndex) return;

        // Move the larger child up and the current value down.
        swap(arr, nonLeafIndex, maxIndex);

        // The displaced value may still violate the heap property below.
        placeValueInCorrectPositionMax(arr, maxIndex);
    }

    // Swaps the values at two array indexes.
    private static void swap(int[] arr, int index1, int index2) {
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }

    static void main() {
        int[] oddSized = {40, 10, 30, 50, 20, 60, 15, 1, 2, 3, 4, 5, 6, 7, 8};
        System.out.println("Odd sized Array: " + Arrays.toString(oddSized));

        int[] minHeap = oddSized.clone();
        buildMinHeap(minHeap);
        System.out.println("Min Heap: " + Arrays.toString(minHeap));
        System.out.println("Min Element: " + minHeap[0]);

        int[] maxHeap = oddSized.clone();
        buildMaxHeap(maxHeap);
        System.out.println("Max Heap: " + Arrays.toString(maxHeap));
        System.out.println("Max Element: " + maxHeap[0]);

        int[] evenSized = {40, 10, 30, 50, 20, 60, 15, 1, 2, 3, 4, 5, 6, 7};
        System.out.println("Even sized Array: " + Arrays.toString(evenSized));

        minHeap = evenSized.clone();
        buildMinHeap(minHeap);
        System.out.println("Min Heap: " + Arrays.toString(minHeap));
        System.out.println("Min Element: " + minHeap[0]);

        maxHeap = evenSized.clone();
        buildMaxHeap(maxHeap);
        System.out.println("Max Heap: " + Arrays.toString(maxHeap));
        System.out.println("Max Element: " + maxHeap[0]);

        System.out.println("Single Element:");
        int[] singleEle = {40};

        minHeap = singleEle.clone();
        buildMinHeap(minHeap);
        System.out.println("Min Heap: " + Arrays.toString(minHeap));
        System.out.println("Min Element: " + minHeap[0]);

        maxHeap = singleEle.clone();
        buildMaxHeap(maxHeap);
        System.out.println("Max Heap: " + Arrays.toString(maxHeap));
        System.out.println("Max Element: " + maxHeap[0]);

        System.out.println("Empty Array:");
        minHeap = new int[]{};
        buildMinHeap(minHeap);
        System.out.println("Min Heap: " + Arrays.toString(minHeap));

        maxHeap = new int[]{};
        buildMaxHeap(maxHeap);
        System.out.println("Max Heap: " + Arrays.toString(maxHeap));
        /*
        console o/p:
            Odd sized Array: [40, 10, 30, 50, 20, 60, 15, 1, 2, 3, 4, 5, 6, 7, 8]
            Min Heap: [1, 2, 5, 10, 3, 6, 7, 50, 40, 20, 4, 60, 30, 15, 8]
            Min Element: 1
            Max Heap: [60, 50, 40, 10, 20, 30, 15, 1, 2, 3, 4, 5, 6, 7, 8]
            Max Element: 60
            Even sized Array: [40, 10, 30, 50, 20, 60, 15, 1, 2, 3, 4, 5, 6, 7]
            Min Heap: [1, 2, 5, 10, 3, 6, 7, 50, 40, 20, 4, 60, 30, 15]
            Min Element: 1
            Max Heap: [60, 50, 40, 10, 20, 30, 15, 1, 2, 3, 4, 5, 6, 7]
            Max Element: 60
            Single Element:
            Min Heap: [40]
            Min Element: 40
            Max Heap: [40]
            Max Element: 40
            Empty Array:
            Min Heap: []
            Max Heap: []
        */
    }
}

/*
 * Complexity:
 *   Build Heap time: O(n).
 *   Outer recursive traversal: O(n) worst-case call-stack depth.
 *   Inner heapify-down recursion: O(log n) call-stack depth.
 *   The array is modified in place; no additional heap array is allocated.
 *
 * Heap properties:
 *   Min Heap: every parent is <= its existing children.
 *   Max Heap: every parent is >= its existing children.
 */
