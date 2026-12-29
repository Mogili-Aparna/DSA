package trees.heap;
/**
 =========================================================
 PROBLEM
 =========================================================

 451. Sort Characters By Frequency

 Given a string s, sort it in decreasing order
 based on the frequency of characters.

 Example:

 Input:
 "tree"

 Output:
 "eert"

 or

 "eetr"

 Both are valid because 'e' appears twice.

 =========================================================
 OBSERVATION
 =========================================================

 We need:

 1. Count frequency of each character.
 2. Repeatedly fetch the character having
 maximum frequency.
 3. Append it frequency number of times.

 Keywords:

 Frequency Counting
 +
 Repeated Maximum

 ↓

 HashMap + Max Heap

 =========================================================
 INTUITION
 =========================================================

 HashMap helps us answer:

 Character → Frequency

 Example:

 "tree"

 t → 1
 r → 1
 e → 2

 Now we need:

 Highest frequency first.

 This suggests:

 MAX HEAP

 =========================================================
 YOUR INITIAL APPROACH
 =========================================================

 Step 1:

 Build frequency map.

 HashMap<Character,Integer>

 ---------------------------------------------------------

 Step 2:

 Store entries in max heap.

 Heap stores:

 (e,2)
 (t,1)
 (r,1)

 Comparator:

 Higher frequency comes first.

 ---------------------------------------------------------

 Step 3:

 Remove entries one by one.

 Append character frequency number of times.

 =========================================================
 MULTIPLE APPROACHES
 =========================================================

 Approach 1:
 Brute Force

 Count frequencies and repeatedly scan
 the map to find maximum.

 Time Complexity:
 O(k² + n)

 Space Complexity:
 O(k)

 ---------------------------------------------------------

 Approach 2:
 HashMap + Max Heap

 Time Complexity:
 O(n + k log k)

 Space Complexity:
 O(n)

 ---------------------------------------------------------

 Approach 3:
 Bucket Sort (Optimal)

 Frequency range:

 1 → n

 Create buckets based on frequency.

 Time Complexity:
 O(n)

 Space Complexity:
 O(n)

 =========================================================
 VISUALIZATION
 =========================================================

 Input:

 "tree"

 ---------------------------------------------------------

 Frequency Map:

 t → 1
 r → 1
 e → 2

 ---------------------------------------------------------

 Heap:

 e(2)
 /    \
 t(1)    r(1)

 ---------------------------------------------------------

 Poll:

 e(2)

 Append:

 "ee"

 ---------------------------------------------------------

 Poll:

 t(1)

 Append:

 "eet"

 ---------------------------------------------------------

 Poll:

 r(1)

 Append:

 "eetr"

 =========================================================
 DRY RUN
 =========================================================

 str = "tree"

 ---------------------------------------------------------

 Frequency Map:

 {
 t=1,
 r=1,
 e=2
 }

 ---------------------------------------------------------

 Heap:

 [(e,2),(t,1),(r,1)]

 ---------------------------------------------------------

 poll()

 (e,2)

 result:

 "ee"

 ---------------------------------------------------------

 poll()

 (t,1)

 result:

 "eet"

 ---------------------------------------------------------

 poll()

 (r,1)

 result:

 "eetr"

 =========================================================
 CODE EXPLANATION
 =========================================================

 Step 1:

 Count frequencies.

 for(char ch : str.toCharArray())
 {
 fc.put(ch,
 fc.getOrDefault(ch,0)+1);
 }

 ---------------------------------------------------------

 Step 2:

 Create Max Heap.

 PriorityQueue<Map.Entry<Character,Integer>>

 Comparator:

 (entry1,entry2)
 ->
 Integer.compare(
 entry2.getValue(),
 entry1.getValue()
 )

 Higher frequency gets higher priority.

 ---------------------------------------------------------

 Step 3:

 Insert all map entries.

 ---------------------------------------------------------

 Step 4:

 Repeatedly remove highest frequency
 character and append it.

 =========================================================
 TIME COMPLEXITY ANALYSIS
 =========================================================

 Let:

 n = length of string
 k = unique characters

 ---------------------------------------------------------

 Frequency Map:

 O(n)

 ---------------------------------------------------------

 Heap Insertions:

 k insertions

 Each insertion:

 O(log k)

 Total:

 O(k log k)

 ---------------------------------------------------------

 Building Result:

 Every character is appended exactly once.

 O(n)

 ---------------------------------------------------------

 Overall:

 O(n + k log k)

 ---------------------------------------------------------

 Worst Case:

 k = n

 Therefore:

 O(n log n)

 =========================================================
 SPACE COMPLEXITY ANALYSIS
 =========================================================

 Frequency Map:

 O(k)

 Heap:

 O(k)

 StringBuilder:

 O(n)

 ---------------------------------------------------------

 Overall:

 O(n)

 =========================================================
 IMPORTANT LEARNINGS
 =========================================================

 1. Heap can store custom objects.

 2. Comparator decides ordering.

 3. HashMap + Heap is a common pattern.

 4. Heap does NOT need complete sorting.

 5. Frequency counting is usually the first
 step for string problems.

 =========================================================
 COMMON MISTAKES
 =========================================================

 1. Using:

 PriorityQueue<Character>

 without comparator.

 This gives:

 Alphabetical order.

 NOT frequency order.

 ---------------------------------------------------------

 2. Raw types:

 for(Map.Entry entry : map.entrySet())

 Use:

 for(Map.Entry<Character,Integer> entry
 : map.entrySet())

 ---------------------------------------------------------

 3. Forgetting to append character
 multiple times.

 ---------------------------------------------------------

 4. Thinking heap automatically updates.

 Java PriorityQueue does NOT reheapify
 when external values change.

 =========================================================
 PATTERN RECOGNITION
 =========================================================

 Keywords:

 Top K Frequent
 Sort By Frequency
 Highest Frequency First
 Repeated Maximum Frequency

 ↓

 HashMap + Heap

 =========================================================
 INTERVIEW QUESTIONS
 =========================================================

 Q1.

 Why use HashMap?

 To store:

 Character → Frequency

 ---------------------------------------------------------

 Q2.

 Why use Heap?

 Need highest frequency repeatedly.

 ---------------------------------------------------------

 Q3.

 Can we use:

 PriorityQueue<Character> ?

 Yes.

 Example:

 PriorityQueue<Character> pq =
 new PriorityQueue<>(
 (a,b)
 ->
 fc.get(b)-fc.get(a)
 );

 ---------------------------------------------------------

 Q4.

 Why store Map.Entry instead?

 Frequency travels together with character.

 Avoids repeated map lookups.

 =========================================================
 RELATED PROBLEMS
 =========================================================

 347. Top K Frequent Elements

 692. Top K Frequent Words

 767. Reorganize String

 358. Rearrange String k Distance Apart

 621. Task Scheduler

 =========================================================
 RECOGNITION CHEAT SHEET
 =========================================================

 Need counts?

 ↓

 HashMap

 ---------------------------------------------------------

 Need highest count repeatedly?

 ↓

 HashMap + Max Heap

 ---------------------------------------------------------

 Frequency range small (1 → n)?

 ↓

 Bucket Sort

 =========================================================
 BIG IDEA
 =========================================================

 This problem combines two powerful patterns:

 1. Frequency Counting
 2. Priority Queue Ordering

 Whenever a problem says:

 "Sort by frequency"

 or

 "Top K frequent"

 your brain should immediately think:

 HashMap
 +
 Heap

 =========================================================
 */

import java.util.*;

public class SortCharacterByFrequency {

    public String frequencySort(String str) {

        StringBuilder result =
                new StringBuilder();

        HashMap<Character,Integer> fc =
                new HashMap<>();

        for(char ch : str.toCharArray())
        {
            fc.put(ch,
                    fc.getOrDefault(ch,0)+1);
        }

        PriorityQueue<Map.Entry<Character,Integer>>
                maxHeap =
                new PriorityQueue<>(
                        (a,b)
                                -> Integer.compare(
                                b.getValue(),
                                a.getValue()
                        )
                );

        for(Map.Entry<Character,Integer> entry
                : fc.entrySet())
        {
            maxHeap.offer(entry);
        }

        while(!maxHeap.isEmpty())
        {
            Map.Entry<Character,Integer> entry =
                    maxHeap.poll();

            int count = entry.getValue();

            while(count-- > 0)
            {
                result.append(
                        entry.getKey()
                );
            }
        }

        return result.toString();
    }
}
