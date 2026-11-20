package Graph;
/*
BFS is level-order traversal.
We move to the next level only after processing all nodes in the current level.
Therefore, the first time we reach the target, we've reached it using the minimum number of moves.
This guarantee holds only when every edge has the same cost (an unweighted graph or a graph where every edge has equal weight)

Need to know if a path exists
        ↓
      DFS / BFS

----------------------------

Need the shortest path
in an unweighted graph
(or every edge has equal cost)
        ↓
        BFS

----------------------------

Need the shortest path
in a weighted graph
        ↓
     Dijkstra

----------------------------

Need the shortest path
with negative edge weights
        ↓
    Bellman-Ford
*/
/*
Step 1

What are my graph nodes?

↓

Bus Routes

--------------------------------

Step 2

What are my graph edges?

↓

Two buses sharing a stop

--------------------------------

Step 3

How do I quickly find neighbouring buses?

↓

Map

Stop -> List<Bus>

--------------------------------

Step 4

Starting BFS nodes?

↓

Every bus containing source

--------------------------------

Step 5

When do I stop?

↓

Current bus contains target stop

--------------------------------

Step 6

What am I minimizing?

↓

Number of buses boarded

↓

BFS

--------------------------------

Step 7

What work repeats?

↓

Boarding same bus

↓

visitedBus

--------------------------------

Expanding same stop

↓

visitedStop
 */
/*
============================================================
PROBLEM: Bus Routes (LeetCode 815)
PATTERN: Graph + BFS (Shortest Path in an Unweighted Graph)
============================================================

------------------------------------------------------------
1. PROBLEM
------------------------------------------------------------

Given multiple bus routes,

Find the minimum number of buses
required to travel from

Source

to

Target.

A passenger may change buses only
at common bus stops.

------------------------------------------------------------
2. FIRST OBSERVATION
------------------------------------------------------------

We are NOT minimizing

Number of Stops.

We are minimizing

Number of Buses Boarded.

This completely changes
the graph model.

------------------------------------------------------------
3. GRAPH MODELLING
------------------------------------------------------------

Question

What are the graph nodes?

Answer

Bus Routes

NOT

Bus Stops.

------------------------------------------------------------

Question

When are two bus routes connected?

Answer

If they share at least one bus stop.

Example

Bus0

[2,3,4]

Bus2

[4,5,9]

Both contain

4

Therefore

Bus0 ------ Bus2

------------------------------------------------------------
4. PREPROCESSING
------------------------------------------------------------

Instead of building

Bus

↓

Connected Buses

directly,

build

Bus Stop

↓

Buses passing through
that stop.

Example

Routes

Bus0 : [2,3,4]

Bus1 : [5,6,7]

Bus2 : [4,5,9]

Build

2 -> [Bus0]

3 -> [Bus0]

4 -> [Bus0, Bus2]

5 -> [Bus1, Bus2]

6 -> [Bus1]

7 -> [Bus1]

9 -> [Bus2]

This allows us to quickly answer

"I'm standing at Stop X.

Which buses can I board?"

------------------------------------------------------------
5. WHY BFS?
------------------------------------------------------------

We are looking for

Minimum Number of Buses.

Every bus boarded

costs exactly

1.

Therefore,

every edge has equal cost.

This is an

Unweighted Graph.

For shortest path in an
unweighted graph,

Use

BFS.

------------------------------------------------------------
6. WHY NOT DFS?
------------------------------------------------------------

DFS explores one path completely
before trying another.

Example

Bus0

↓

Bus1

↓

Bus5

↓

Target

= 4 buses

Another path

Bus0

↓

Bus2

↓

Target

= 2 buses

DFS may explore

Bus1

first,

and incorrectly return

4.

DFS does NOT guarantee
the shortest path.

------------------------------------------------------------
7. WHY BFS RETURNS THE MINIMUM
------------------------------------------------------------

BFS explores

Level by Level.

Each BFS Level represents

One More Bus Boarded.

Level 1

↓

All buses that can be boarded
directly from Source.

--------------------------------

Level 2

↓

All buses reachable
after changing

1 bus.

--------------------------------

Level 3

↓

All buses reachable
after changing

2 buses.

--------------------------------

Since BFS completely explores

Level 1

before

Level 2,

and

Level 2

before

Level 3,

the first time a bus containing
Target is found,

it is guaranteed to use

the minimum number of buses.

------------------------------------------------------------
8. BFS DRY RUN
------------------------------------------------------------

Routes

Bus0 : [2,3,4]

Bus1 : [5,6,7,8]

Bus2 : [4,5,9,10]

Bus3 : [10,12]

Source = 3

Target = 12

------------------------------------------------------------

Initial Queue

Bus0

Meaning

1 bus boarded.

------------------------------------------------------------

LEVEL 1

Process

Bus0

Reach Stop

4

Switch to

Bus2

Queue

Bus2

Finish Level

Increase

Bus Count

1 → 2

------------------------------------------------------------

LEVEL 2

Process

Bus2

Reach Stop

10

Switch to

Bus3

Queue

Bus1

Bus3

Finish Level

Increase

Bus Count

2 → 3

------------------------------------------------------------

LEVEL 3

Process

Bus1

No Target.

Process

Bus3

Contains

12

Return

3

------------------------------------------------------------
9. BFS LEVELS
------------------------------------------------------------

Never think

Queue stores buses.

Instead think

Queue stores

All buses that can be reached
using the same number
of buses boarded.

One BFS Level

=

One Bus Boarded.

------------------------------------------------------------
10. WHY count++ IS OUTSIDE
THE INNER LOOP
------------------------------------------------------------

Wrong

Poll Bus

↓

count++

Each poll does NOT mean

one more bus.

------------------------------------------------------------

Correct

Process entire BFS Level

↓

count++

Because

every bus in the same level

requires the same number
of buses boarded.

------------------------------------------------------------
11. VISITED STRUCTURES
------------------------------------------------------------

visitedBus

Purpose

Do not board the same
bus twice.

------------------------------------------------------------

visitedStop

Purpose

Do not repeatedly expand
the same bus stop.

Example

Stop 4

↓

Bus0

Bus2

Bus5

Once we process Stop 4,

we never need to iterate over

Bus0

Bus2

Bus5

again.

------------------------------------------------------------
12. WHEN TO MARK
A BUS AS VISITED?
------------------------------------------------------------

NOT

when it is removed
from the queue.

Instead,

the moment it is added
to the queue.

Reason

Once a bus enters the queue,

it has already been reached
using the minimum number
of buses.

Any later discovery
cannot be better.

------------------------------------------------------------
13. ALGORITHM
------------------------------------------------------------

Step 1

Build

Stop

↓

Buses map.

--------------------------------

Step 2

Add every bus containing
Source

to the queue.

Mark them visited.

--------------------------------

Step 3

Perform BFS.

--------------------------------

Step 4

For every bus,

visit every stop.

--------------------------------

Step 5

If Target exists
in the current bus,

return current bus count.

--------------------------------

Step 6

For every stop,

find all buses passing
through that stop.

Enqueue only
unvisited buses.

--------------------------------

Step 7

After processing
one BFS level,

increase

Bus Count.

------------------------------------------------------------
14. IMPLEMENTATION
------------------------------------------------------------
*/
import java.util.*;

public class BusRoutes {
    // Method to find the minimum number of buses required to travel from source to target
    public int numBusesToDestination(int[][] routes, int source, int target) {
        // ToDo: Write Your Code Here.
        Queue<Integer> queue = new LinkedList<Integer>();
        Map<Integer,List<Integer>> stopToBuses = new HashMap<>();
        Set<Integer> vistedStops = new HashSet<>();
        Set<Integer> vistedBuses = new HashSet<>();
        int count =1;
        for(int i=0;i<routes.length;i++){
            int[] route = routes[i];
            for(int busStop : route){
                if(busStop == source)
                {
                    queue.add(i);//add bus to queue for bfs
                    vistedBuses.add(i);
                }
                List<Integer> bussesPassingThrough = stopToBuses.getOrDefault(busStop,new ArrayList<Integer>());
                bussesPassingThrough.add(i);
                stopToBuses.put(busStop,bussesPassingThrough);
            }
        }
        //System.out.println(stopToBuses);
        //System.out.println(queue);
        while(!queue.isEmpty()){
            int size = queue.size();
            for(int i=0;i<size;i++){
                int bus = queue.poll();
                //System.out.println(queue);
                int[] route = routes[bus];
                //check if target is in current bus route
                //System.out.print("route :");

                //System.out.println();
                //else explore connected busRoutes
                for(int busStop : route){
                    if(busStop == target) return count;
                    if(!vistedStops.add((Integer)busStop)) continue;
                    //add all busses passing through this stop to queue if the bus is not boarded already
                    //System.out.println("stopToBuses :"+stopToBuses.getOrDefault(busStop, new ArrayList<>()));
                    //System.out.println("vistedBuses :"+vistedBuses);
                    for(Integer busRoute : stopToBuses.getOrDefault(busStop, new ArrayList<>())){
                        if(vistedBuses.add(busRoute)){
                            queue.add(busRoute);
                        }
                    }
                    //System.out.println("queue : "+queue);
                }
            }
            count++;
        }
        return -1; // If target is not reachable, return -1
    }
}

/*
------------------------------------------------------------
15. TIME COMPLEXITY
------------------------------------------------------------

Let

N = Number of Routes

M = Total Bus Stops
across all routes.

Building Map

O(M)

--------------------------------

Each Bus

processed once.

--------------------------------

Each Stop

expanded once.

Overall

O(M)

------------------------------------------------------------
16. SPACE COMPLEXITY
------------------------------------------------------------

Stop -> Buses Map

O(M)

Queue

O(N)

Visited Sets

O(N + M)

------------------------------------------------------------
17. PATTERN RECOGNITION
------------------------------------------------------------

Question

Minimum Number
of Bus Changes

↓

Think

Shortest Path

↓

Equal Cost

↓

BFS

------------------------------------------------------------

Question

Hidden Graph

↓

Model the graph first.

------------------------------------------------------------

Question

Repeated Work

↓

visitedBus

+

visitedStop

------------------------------------------------------------
18. COMMON MISTAKES
------------------------------------------------------------

❌ Thinking graph nodes
are bus stops.

Correct

Graph nodes

=

Bus Routes.

--------------------------------

❌ Using DFS.

Need minimum.

Use BFS.

--------------------------------

❌ count++

after every poll.

Wrong.

Increment only after
processing one BFS Level.

--------------------------------

❌ Marking visited
after polling.

Wrong.

Mark visited when
adding to queue.

--------------------------------

❌ Forgetting visitedStop.

Correct answer,

but unnecessary repeated work.

------------------------------------------------------------
19. BIG IDEA
------------------------------------------------------------

The hardest part of this problem
is NOT BFS.

It is correctly modelling
the graph.

Once we realize

Nodes

=

Bus Routes

Edges

=

Common Bus Stops

Every Edge Cost

=

1 Bus Boarded

the problem becomes a standard

Shortest Path in an
Unweighted Graph,

which is solved naturally
using BFS.

============================================================
*/
