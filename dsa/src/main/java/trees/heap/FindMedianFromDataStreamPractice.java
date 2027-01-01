package trees.heap;
import java.util.*;

/*
Operation	    Time
addNum	        O(log N)
findMedian	    O(1)
Space	        O(N)
*/
public class FindMedianFromDataStreamPractice {
    PriorityQueue<Integer> maxHeap;
    PriorityQueue<Integer> minHeap;

    public FindMedianFromDataStreamPractice() {
        maxHeap = new PriorityQueue<>((a,b)->Integer.compare(b,a));
        minHeap = new PriorityQueue<>();
    }

    public void addNum(int num) {
        if (maxHeap.isEmpty() || num <= maxHeap.peek()) {
            maxHeap.offer(num);
        } else {
            minHeap.offer(num);
        }
        if (maxHeap.size() > minHeap.size() + 1) {
            minHeap.offer(maxHeap.poll());
        }
        else if (minHeap.size() > maxHeap.size() + 1) {
            maxHeap.offer(minHeap.poll());
        }
    }

    public double findMedian() {
        if(maxHeap.isEmpty() && minHeap.isEmpty()){
            throw new IllegalArgumentException("Heap is empty");
        }
        /*//covered in last return
        if(!maxHeap.isEmpty() && minHeap.isEmpty()){
            return maxHeap.peek();
        }
        else if(!minHeap.isEmpty() && maxHeap.isEmpty()){
            return minHeap.peek();
        }*/
        // Even number of elements.
        if (maxHeap.size() == minHeap.size()) {
            return ((double)maxHeap.peek() + minHeap.peek()) / 2.0;
        }

        // Odd number of elements.
        return (maxHeap.size() > minHeap.size())
                ? maxHeap.peek()
                : minHeap.peek();
    }

    public static void main(String[] args) {
        FindMedianFromDataStreamPractice median = new FindMedianFromDataStreamPractice();

        // Test 1: Odd number of elements
        median.addNum(5);
        assert median.findMedian() == 5.0;

        // Test 2: Even number of elements
        median.addNum(10);
        assert median.findMedian() == 7.5;

        // Test 3: Odd number of elements
        median.addNum(3);
        assert median.findMedian() == 5.0;

        // Test 4: Even number of elements
        median.addNum(8);
        assert median.findMedian() == 6.5;

        // Test 5: Duplicate values
        FindMedianFromDataStreamPractice duplicates = new FindMedianFromDataStreamPractice();
        duplicates.addNum(2);
        duplicates.addNum(2);
        duplicates.addNum(2);
        assert duplicates.findMedian() == 2.0;

        // Test 6: Negative numbers
        FindMedianFromDataStreamPractice negatives = new FindMedianFromDataStreamPractice();
        negatives.addNum(-5);
        negatives.addNum(-1);
        assert negatives.findMedian() == -3.0;

        // Test 7: Mixed positive and negative
        FindMedianFromDataStreamPractice mixed = new FindMedianFromDataStreamPractice();
        mixed.addNum(-10);
        mixed.addNum(10);
        assert mixed.findMedian() == 0.0;

        // Test 8: Integer boundaries
        FindMedianFromDataStreamPractice boundaries = new FindMedianFromDataStreamPractice();
        boundaries.addNum(Integer.MAX_VALUE);
        boundaries.addNum(Integer.MAX_VALUE);
        assert boundaries.findMedian() == (double) Integer.MAX_VALUE;

        FindMedianFromDataStreamPractice descending =
                new FindMedianFromDataStreamPractice();

        descending.addNum(30);
        descending.addNum(20);
        descending.addNum(10);

        assert descending.findMedian() == 20.0;

        System.out.println("All tests passed!");
    }
}
