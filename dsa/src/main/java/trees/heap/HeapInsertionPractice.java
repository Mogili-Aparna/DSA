package trees.heap;

import java.util.ArrayList;


/*
Operation	                Complexity
Append to ArrayList	        O(1) amortized
Heapify Up	                O(log n)
Complete insertion	        O(log n)
Recursive auxiliary space	O(log n)
*/
class HeapInsertionPractice {

    static ArrayList<Integer> insertMinHeap(ArrayList<Integer> heap, int value) {
        if(heap ==null ||heap.isEmpty()) {
            return new ArrayList<>(){{add(value);}};
        }
        heap.add(value);
        heapifyUpMin(heap,heap.size() - 1);
        return heap;
    }

    private static void heapifyUpMin(ArrayList<Integer> heap,int index) {
        if(index<=0 || index>heap.size()-1) {
            return;
        }
        int parentIndex = (index-1)/2;
        if(parentIndex < 0) {
            return;
        }
        if(heap.get(parentIndex) > heap.get(index)) {
            swap(heap,parentIndex,index);
            heapifyUpMin(heap,parentIndex);
        }
    }

    private static void swap(ArrayList<Integer> heap, int parentIndex, int index) {
        int temp = heap.get(index);
        heap.set(index,heap.get(parentIndex));
        heap.set(parentIndex,temp);
    }

    static ArrayList<Integer> insertMaxHeap(ArrayList<Integer> heap, int value) {
        if(heap ==null || heap.isEmpty()) {
            return new ArrayList<>(){{add(value);}};
        }
        heap.add( value);
        heapifyUpMax(heap,heap.size() - 1);
        return heap;
    }

    private static void heapifyUpMax(ArrayList<Integer> heap, int index) {
        if(index<=0 || index>heap.size()-1) {
            return;
        }
        int parentIndex = (index-1)/2;
        if(parentIndex < 0) {
            return;
        }
        if(heap.get(parentIndex) < heap.get(index)) {
            swap(heap,parentIndex,index);
            heapifyUpMax(heap,parentIndex);
        }
    }

    static void main() {

        ArrayList<Integer> minHeap = new ArrayList<>(){{add(10);add(20); add(30); add(40);add(50);}};

        insertMinHeap(minHeap, 5);
        System.out.println("Min Heap: " + minHeap);

        insertMinHeap(minHeap, 25);
        System.out.println("Min Heap: " + minHeap);

        ArrayList<Integer> maxHeap = new ArrayList<>(){{add(70);add(50); add(60); add(40);}};

        insertMaxHeap(maxHeap, 90);
        System.out.println("Max Heap: " + maxHeap);

        insertMaxHeap(maxHeap, 75);
        System.out.println("Max Heap: " + maxHeap);

        System.out.println("Initial Empty Heap");
        ArrayList<Integer> emptyMinHeap = insertMinHeap(new ArrayList<>(), 5);
        System.out.println("Min Heap: " + emptyMinHeap);

        ArrayList<Integer>  emptyMaxHeap=insertMaxHeap(new ArrayList<>(), 90);
        System.out.println("Max Heap: " + emptyMaxHeap);

        System.out.println("Single Element Heap");
        ArrayList<Integer>  singleMinHeap =new ArrayList<>(){{add(70);}};
        insertMinHeap(singleMinHeap, 5);
        System.out.println("Min Heap: " + singleMinHeap);

        ArrayList<Integer>  singleMaxHeap = new ArrayList<>(){{add(100);}};

        insertMaxHeap(singleMaxHeap, 110);
        System.out.println("Max Heap: " + singleMaxHeap);
        System.out.println("Duplicate Values ");
        minHeap = new ArrayList<>(){{add(10);add(20);add(30);add(40);add(50);}};

        insertMinHeap(minHeap, 20);
        System.out.println("Min Heap: " + minHeap);

        insertMinHeap(minHeap, 40);
        System.out.println("Min Heap: " + minHeap);

        maxHeap = new ArrayList<>(){{add(70);add(50);add(60);add(20);add(40);}};

        insertMaxHeap(maxHeap, 60);
        System.out.println("Max Heap: " + maxHeap);

        insertMaxHeap(maxHeap, 75);
        System.out.println("Max Heap: " + maxHeap);

        System.out.println("Negative values: ");
        minHeap = new ArrayList<>();

        minHeap=insertMinHeap(minHeap, -60);
        System.out.println("Min Heap: " + minHeap);

        insertMinHeap(minHeap, -70);
        System.out.println("Min Heap: " + minHeap);

        insertMinHeap(minHeap, -1);
        System.out.println("Min Heap: " + minHeap);

        maxHeap = new ArrayList<>();

        maxHeap=insertMaxHeap(maxHeap, -80);
        System.out.println("Max Heap: " + maxHeap);

        insertMaxHeap(maxHeap, -1);
        System.out.println("Max Heap: " + maxHeap);

        insertMaxHeap(maxHeap, -40);
        System.out.println("Max Heap: " + maxHeap);

        /*
          console o/p:
            Min Heap: [5, 20, 10, 40, 50, 30]
            Min Heap: [5, 20, 10, 40, 50, 30, 25]
            Max Heap: [90, 70, 60, 40, 50]
            Max Heap: [90, 70, 75, 40, 50, 60]
            Initial Empty Heap
            Min Heap: [5]
            Max Heap: [90]
            Single Element Heap
            Min Heap: [5, 70]
            Max Heap: [110, 100]
            Duplicate Values
            Min Heap: [10, 20, 20, 40, 50, 30]
            Min Heap: [10, 20, 20, 40, 50, 30, 40]
            Max Heap: [70, 50, 60, 20, 40, 60]
            Max Heap: [75, 50, 70, 20, 40, 60, 60]
            Negative values:
            Min Heap: [-60]
            Min Heap: [-70, -60]
            Min Heap: [-70, -60, -1]
            Max Heap: [-80]
            Max Heap: [-1, -80]
            Max Heap: [-1, -80, -40]
        */

    }
}
