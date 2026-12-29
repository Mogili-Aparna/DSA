package trees.heap;

import java.util.Arrays;
//inprogress
class HeapPractice {

    static void buildMinHeap(int[] arr) {
        if(arr==null||arr.length==0)return;
        heapifyDownMin(arr,((arr.length-1)/2)-1);
    }

    private static void heapifyDownMin(int[] arr, int nonLeafIndex) {
        if(nonLeafIndex<0 || nonLeafIndex>=arr.length)return;
        int leftIndex=nonLeafIndex*2+1;
        int rightIndex=nonLeafIndex*2+2;
        int minIndex = nonLeafIndex;
        if(leftIndex<arr.length && arr[leftIndex]<arr[minIndex]){
            minIndex=leftIndex;
        }
        if(rightIndex<arr.length && arr[rightIndex]<arr[minIndex]){
            minIndex=rightIndex;
        }
        swap(arr,nonLeafIndex,minIndex);
        //heapifyDownMin(arr,minIndex);
        heapifyDownMin(arr,nonLeafIndex-1);
    }

    static void buildMaxHeap(int[] arr) {
        if(arr==null||arr.length==0)return;
        heapifyDownMax(arr,arr.length%2==0?(((arr.length)/2)-1):(((arr.length-1)/2)-1));
    }

    private static void heapifyDownMax(int[] arr, int nonLeafIndex) {
        if(nonLeafIndex<0 || nonLeafIndex>=arr.length)return;
        int leftIndex=nonLeafIndex*2+1;
        int rightIndex=nonLeafIndex*2+2;
        int maxIndex = nonLeafIndex;
        if(leftIndex<arr.length && arr[leftIndex]>arr[maxIndex]){
            maxIndex=leftIndex;
        }
        if(rightIndex<arr.length && arr[rightIndex]>arr[maxIndex]){
            maxIndex=rightIndex;
        }
        swap(arr,nonLeafIndex,maxIndex);
        heapifyDownMax(arr,nonLeafIndex-1);
    }

    private static void swap(int[] arr, int index1, int index2) {
        int temp=arr[index1];
        arr[index1]=arr[index2];
        arr[index2]=temp;
    }

    static void main() {

        int[] oddSized = {40, 10, 30, 50, 20, 60, 15,1,2,3,4,5,6,7,8};
        System.out.println("Odd sized Array: "+Arrays.toString(oddSized));
        int[] minHeap = oddSized.clone();
        buildMinHeap(minHeap);
        System.out.println("Min Heap: " + Arrays.toString(minHeap));
        //printHeap(minHeap);//prints in ascending order
        System.out.println("Min Element: "+minHeap[0]);

        int[] maxHeap = oddSized.clone();
        buildMaxHeap(maxHeap);
        System.out.println("Max Heap: " + Arrays.toString(maxHeap));
        //printHeap(maxHeap);//prints in descending order
        System.out.println("Max Element: "+maxHeap[0]);

        int[] evenSized = {40, 10, 30, 50, 20, 60, 15,1,2,3,4,5,6,7};
        System.out.println("Even sized Array: "+Arrays.toString(evenSized));
        minHeap = evenSized.clone();
        buildMinHeap(minHeap);
        System.out.println("Min Heap: " + Arrays.toString(minHeap));
        //printHeap(minHeap);//prints in ascending order
        System.out.println("Min Element: "+minHeap[0]);

        maxHeap = evenSized.clone();
        buildMaxHeap(maxHeap);
        System.out.println("Max Heap: " + Arrays.toString(maxHeap));
        //printHeap(maxHeap);//prints in descending order
        System.out.println("Max Element: "+maxHeap[0]);

        System.out.println("Single Element: ");
        int[] singleEle = {40};
        minHeap = singleEle.clone();
        buildMinHeap(minHeap);
        System.out.println("Min Heap: " + Arrays.toString(minHeap));
        //printHeap(minHeap);//prints in ascending order
        System.out.println("Min Element: "+minHeap[0]);
        maxHeap = singleEle.clone();
        buildMaxHeap(maxHeap);
        System.out.println("Max Heap: " + Arrays.toString(maxHeap));
        //printHeap(maxHeap);//prints in descending order
        System.out.println("Max Element: "+maxHeap[0]);

        System.out.println("Empty Array: ");
        minHeap = new int[]{};
        buildMinHeap(minHeap);
        System.out.println("Min Heap: " + Arrays.toString(minHeap));
        maxHeap = new int[]{};
        buildMaxHeap(maxHeap);
        System.out.println("Max Heap: " + Arrays.toString(maxHeap));

        /*
        console o/p:
            Odd sized Array: [40, 10, 30, 50, 20, 60, 15, 1, 2, 3, 4, 5, 6, 7, 8]
            Min Heap: [1, 40, 5, 10, 3, 30, 7, 50, 2, 20, 4, 60, 6, 15, 8]
            Min Element: 1
            Max Heap: [60, 50, 40, 10, 20, 30, 15, 1, 2, 3, 4, 5, 6, 7, 8]
            Max Element: 60
            Even sized Array: [40, 10, 30, 50, 20, 60, 15, 1, 2, 3, 4, 5, 6, 7]
            Min Heap: [1, 40, 5, 10, 3, 30, 15, 50, 2, 20, 4, 60, 6, 7]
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

    /*private static void printHeap(int[] heap) {
        System.out.println("Heap:");
        while()
    }*/
}
