package patterns.TwoPointers;

/*
 * PROBLEM: Sorted Squares
 *
 * Input:
 *      A sorted array that may contain negative numbers.
 *
 * Output:
 *      A new array containing the squares of all elements
 *      in sorted (non-decreasing) order.
 *
 * Example:
 *      Input:  [-2, -1, 0, 1, 2, 3]
 *      Output: [0, 1, 1, 4, 4, 9]
 *
 *
 * ------------------------------------------------------------
 * KEY OBSERVATION
 * ------------------------------------------------------------
 *
 * The input is sorted, but after squaring it may NOT remain sorted.
 *
 * Example:
 *
 *      -3  -2  -1   0   1   2
 *       ↓   ↓   ↓   ↓   ↓   ↓
 *       9   4   1   0   1   4
 *
 * The largest square must come from one of the TWO ENDS.
 *
 * Why?
 *
 * At the left:
 *      negative numbers have large absolute values as we
 *      move further left.
 *
 * At the right:
 *      positive numbers have large values as we move right.
 *
 * Therefore:
 *
 *      max(arr[left]^2, arr[right]^2)
 *
 * gives the largest remaining square.
 *
 *
 * ------------------------------------------------------------
 * TWO POINTER APPROACH
 * ------------------------------------------------------------
 *
 * left  -> beginning of array
 * right -> end of array
 *
 * Fill the OUTPUT array from RIGHT TO LEFT because we are
 * finding the LARGEST square first.
 *
 *
 * Example:
 *
 *      Input:
 *      [-2, -1, 0, 1, 2, 3]
 *
 *       L                 R
 *       ↓                 ↓
 *      -2  -1   0   1   2   3
 *
 *      leftSquare  = 4
 *      rightSquare = 9
 *
 *      9 is larger
 *
 *      squares[5] = 9
 *      right--
 *
 *
 *      [-2, -1, 0, 1, 2, 3]
 *       L             R
 *
 *      leftSquare  = 4
 *      rightSquare = 4
 *
 *      Either one can be inserted.
 *
 *      squares[4] = 4
 *      right--
 *
 *      Continue until left > right.
 *
 *
 * ------------------------------------------------------------
 * CODE
 * ------------------------------------------------------------
 */
public class MakeSquares {
    public static int[] makeSquares(int[] arr) {

        int n = arr.length;
        int[] squares = new int[n];

        int left = 0;
        int right = n - 1;

        // Start filling from the last position because
        // we are finding the largest square first.
        int i = n - 1;

        while (left <= right) {

            int leftSquare = arr[left] * arr[left];
            int rightSquare = arr[right] * arr[right];

            if (leftSquare > rightSquare) {

                squares[i--] = leftSquare;
                left++;

            } else {

                // Also handles equality.
                squares[i--] = rightSquare;
                right--;
            }
        }

        return squares;
    }

}
/*
 * ------------------------------------------------------------
 * WHY DO WE FILL FROM THE END?
 * ------------------------------------------------------------
 *
 * Suppose:
 *
 *      [-2, -1, 0, 1, 2, 3]
 *
 * Squares:
 *
 *      4, 1, 0, 1, 4, 9
 *
 * The largest remaining square is always available at
 * either left or right.
 *
 * So we naturally discover:
 *
 *      9 → largest
 *      4 → next largest
 *      4 → next
 *      1 → next
 *      1 → next
 *      0 → smallest
 *
 * Therefore:
 *
 *      squares[n-1] = largest
 *      squares[n-2] = next largest
 *      ...
 *      squares[0]   = smallest
 *
 *
 * ------------------------------------------------------------
 * WHY NOT FILL FROM THE BEGINNING?
 * ------------------------------------------------------------
 *
 * If we start from the beginning:
 *
 *      -2, -1, 0, 1, 2, 3
 *
 * We don't know where the smallest square belongs.
 *
 * For example:
 *
 *      (-2)^2 = 4
 *      (-1)^2 = 1
 *
 * We would want:
 *
 *      1, 4
 *
 * But later we discover:
 *
 *      0^2 = 0
 *
 * Now 0 needs to be inserted before 1.
 *
 * That would require shifting/inserting elements.
 *
 * Instead, find the largest values first and put them
 * directly into their final positions.
 *
 *
 * ------------------------------------------------------------
 * IMPORTANT EQUALITY CASE
 * ------------------------------------------------------------
 *
 * If:
 *
 *      leftSquare == rightSquare
 *
 * We only need to insert ONE of them.
 *
 * Example:
 *
 *      [-2, -1, 0, 1, 2]
 *
 *      leftSquare  = 4
 *      rightSquare = 4
 *
 * Put one 4 into the output and move ONE pointer.
 *
 * The remaining equal value will be processed later.
 *
 * Therefore:
 *
 *      if (leftSquare > rightSquare)
 *          use left
 *      else
 *          use right
 *
 * is enough.
 *
 *
 * ------------------------------------------------------------
 * WHY while(left <= right)?
 * ------------------------------------------------------------
 *
 * We don't need a separate check for the middle element.
 *
 * Example:
 *
 *      [-2, -1, 0, 1, 2]
 *
 * Eventually:
 *
 *      left = 2
 *      right = 2
 *
 * There is one element remaining.
 *
 * The condition:
 *
 *      left <= right
 *
 * allows us to process it.
 *
 * After processing:
 *
 *      left = 2
 *      right = 1
 *
 * Loop terminates.
 *
 * So NO extra:
 *
 *      if (left == right)
 *
 * is required.
 *
 *
 * ------------------------------------------------------------
 * TIME COMPLEXITY
 * ------------------------------------------------------------
 *
 * O(n)
 *
 * Why?
 *
 * Every iteration moves at least one pointer:
 *
 *      left++
 *
 * or
 *
 *      right--
 *
 * Each pointer can move across the array only once.
 *
 * Therefore there are at most n iterations.
 *
 * Even in this case:
 *
 *      [1, 2, 3, 4, 5]
 *
 * the value 1 may be compared repeatedly:
 *
 *      1² vs 5²
 *      1² vs 4²
 *      1² vs 3²
 *      1² vs 2²
 *      1² vs 1²
 *
 * But this is STILL only n comparisons.
 *
 * We are NOT doing:
 *
 *      for every element
 *          scan all other elements
 *
 * which would be O(n²).
 *
 * Instead, each iteration moves a pointer inward.
 *
 *
 * ------------------------------------------------------------
 * SPACE COMPLEXITY
 * ------------------------------------------------------------
 *
 * Output array:
 *
 *      int[] squares = new int[n]
 *
 * Therefore:
 *
 *      O(n) output space
 *
 * Auxiliary space:
 *
 *      O(1)
 *
 * because we only use a few variables:
 *
 *      left
 *      right
 *      i
 *      leftSquare
 *      rightSquare
 *
 *
 * ------------------------------------------------------------
 * INTERVIEW EXPLANATION
 * ------------------------------------------------------------
 *
 * "Since the input array is sorted, after squaring it the
 * largest square must come from either the leftmost or
 * rightmost element, because the left side contains the
 * largest absolute negative values and the right side
 * contains the largest positive values.
 *
 * I use two pointers, one at each end, compare their
 * squares, and place the larger square at the end of the
 * result array. Then I move the corresponding pointer
 * inward.
 *
 * Since each pointer moves at most n positions, the time
 * complexity is O(n), with O(n) space for the output array."
 *
 *
 * ------------------------------------------------------------
 * PATTERN TO REMEMBER
 * ------------------------------------------------------------
 *
 * SORTED ARRAY
 *      ↓
 * Need squares in sorted order
 *      ↓
 * Squaring can destroy the original order
 *      ↓
 * Largest square must be at one of the TWO ENDS
 *      ↓
 * TWO POINTERS
 *      ↓
 * Compare both ends
 *      ↓
 * Put LARGER value at the END of output
 *      ↓
 * Move corresponding pointer
 *      ↓
 * O(n)
 */