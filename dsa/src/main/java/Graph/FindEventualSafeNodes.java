package Graph;

/*
============================================================
PROBLEM: Find Eventual Safe States (LeetCode 802)
PATTERN: Graph DFS + State Machine + Memoization
============================================================

------------------------------------------------------------
1. PROBLEM
------------------------------------------------------------

Given a directed graph,

Return all nodes that are SAFE.

A node is SAFE if EVERY possible path
starting from that node eventually
ends at a terminal node.

Terminal Node

A node having no outgoing edges.

------------------------------------------------------------
2. OBSERVATION
------------------------------------------------------------

This is NOT asking

"Can I reach a terminal node?"

It asks

"Do ALL possible paths reach
a terminal node?"

Even one path entering a cycle

↓

Node becomes UNSAFE.

------------------------------------------------------------
3. INTUITION
------------------------------------------------------------

We perform DFS from every node.

During DFS,

each node can be in one of four states.

UNVISITED

↓

VISITING

↓

SAFE

or

UNSAFE

Instead of maintaining

visited[]

+

currentPath[]

+

memoization[]

we combine everything into one
State array.

------------------------------------------------------------
4. WHY FOUR STATES?
------------------------------------------------------------

UNVISITED

Node has never been explored.

------------------------------------------------------------

VISITING

Node is currently on the recursion stack.

If we encounter another VISITING node,

Cycle Found.

------------------------------------------------------------

SAFE

Already proved that every path
starting from this node reaches
a terminal node.

Future DFS immediately returns true.

------------------------------------------------------------

UNSAFE

Already proved that some path
starting from this node enters
a cycle.

Future DFS immediately returns false.

------------------------------------------------------------
5. STATE TRANSITIONS
------------------------------------------------------------

          DFS Starts

UNVISITED
     |
     V
VISITING
   /    \
  /      \
SAFE   UNSAFE

------------------------------------------------------------

Once a node becomes SAFE or UNSAFE,

it is never explored again.

------------------------------------------------------------
6. ALGORITHM
------------------------------------------------------------

For every node

↓

If UNVISITED

↓

Run DFS

↓

Mark node VISITING

↓

Explore every neighbour

↓

If any neighbour is UNSAFE

OR

Cycle is detected

↓

Current node becomes UNSAFE

↓

Otherwise

↓

Current node becomes SAFE

------------------------------------------------------------
7. IMPLEMENTATION
------------------------------------------------------------
*/

import java.util.ArrayList;
import java.util.List;

enum State{

    UNVISITED,

    VISITING,

    SAFE,

    UNSAFE
}
public class FindEventualSafeNodes {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        List<Integer> result = new ArrayList<>();
        int n = graph.length;
        List<State> nodeStatus = new ArrayList<>();
        for(int i=0;i<n;i++){
            nodeStatus.add(State.UNVISITED);
        }
        for(int i =0;i<n;i++){
            if(nodeStatus.get(i)==State.UNVISITED){
                exploreAllPathOfNode(i,graph,nodeStatus);
            }
        }
        for(int i=0;i<n;i++){
            if(nodeStatus.get(i) == State.SAFE)
                result.add(i);
        }
        return result;
    }
    public boolean exploreAllPathOfNode(int node,
                       int[][] graph,
                       List<State> state) {

        if (state.get(node) == State.VISITING) {

            state.set(node, State.UNSAFE);

            return false;
        }

        if (state.get(node) == State.SAFE
                || state.get(node) == State.UNSAFE) {

            return state.get(node) == State.SAFE;
        }

        state.set(node, State.VISITING);

        for (int neighbour : graph[node]) {

            if (!exploreAllPathOfNode(neighbour, graph, state)) {

                state.set(node, State.UNSAFE);

                return false;
            }
        }

        state.set(node, State.SAFE);

        return true;
    }
}
/*
------------------------------------------------------------
8. VISUALIZATION
------------------------------------------------------------

Example 1

0 → 1 → 2

2 is terminal.

DFS

0

↓

1

↓

2

States

0 VISITING

↓

1 VISITING

↓

2 VISITING

↓

2 SAFE

↓

1 SAFE

↓

0 SAFE

Answer

[0,1,2]

------------------------------------------------------------

Example 2

0 → 1 → 2
↑       ↓
└───────┘

DFS

0

↓

1

↓

2

↓

0

Node 0 is already VISITING.

Cycle Found.

States

0 UNSAFE

1 UNSAFE

2 UNSAFE

Answer

[]

------------------------------------------------------------

Example 3

        3
      ↗
0 → 1
      ↘
        2 ↔ 4

Path

1 → 3

Safe.

Path

1 → 2 → 4 → 2

Cycle.

Since NOT ALL paths are safe,

Node 1 is UNSAFE.

Therefore

Node 0 is also UNSAFE.

------------------------------------------------------------
9. DRY RUN
------------------------------------------------------------

Graph

0 → 1 → 2

Node Status

0 U

1 U

2 U

------------------------

DFS(0)

0 → VISITING

------------------------

DFS(1)

1 → VISITING

------------------------

DFS(2)

2 → VISITING

No neighbours

↓

2 → SAFE

Return

------------------------

1 → SAFE

Return

------------------------

0 → SAFE

Return

Final

0 SAFE

1 SAFE

2 SAFE

------------------------------------------------------------
10. WHY VISITING DETECTS A CYCLE
------------------------------------------------------------

Current DFS Path

0

↓

1

↓

2

Now

2

tries to visit

0

State of 0

↓

VISITING

Meaning

0 has not finished yet.

We returned to an ancestor
still on the recursion stack.

Therefore,

Cycle Found.

Notice

VISITING

is exactly the same concept as

Current Path.

No HashSet is required.

------------------------------------------------------------
11. WHY SAFE / UNSAFE IS MEMOIZATION
------------------------------------------------------------

Suppose

DFS already proved

Node 5

is SAFE.

Later,

another DFS reaches Node 5.

Instead of exploring again,

simply return

true.

Similarly,

if Node 7 is already UNSAFE,

return

false.

No repeated work.

------------------------------------------------------------
12. TIME COMPLEXITY ANALYSIS
------------------------------------------------------------

Let

V = Number of Vertices

E = Number of Edges

Each node transitions

UNVISITED

↓

VISITING

↓

SAFE / UNSAFE

only once.

Each edge is explored once.

Time Complexity

O(V + E)

------------------------------------------------------------
13. SPACE COMPLEXITY ANALYSIS
------------------------------------------------------------

State Array

O(V)

Recursion Stack

Worst Case

O(V)

Overall

O(V)

------------------------------------------------------------
14. IMPORTANT LEARNINGS
------------------------------------------------------------

✓ Directed graph cycle detection
uses recursion state.

✓ VISITING represents the
current recursion stack.

✓ SAFE and UNSAFE are memoized
results.

✓ Every node is explored only once.

✓ One unsafe neighbour makes the
current node unsafe.

✓ All neighbours must be safe for
the current node to be safe.

------------------------------------------------------------
15. COMMON MISTAKES
------------------------------------------------------------

❌ Using only visited[].

Visited cannot distinguish

"currently exploring"

from

"already processed."

------------------------------------------------------------

❌ Maintaining

visited[]

+

currentPath[]

+

memoization[]

Three different data structures.

Instead,

represent everything using one
State array.

------------------------------------------------------------

❌ Thinking

"If one path reaches terminal,
the node is safe."

Wrong.

EVERY path must eventually
reach a terminal node.

------------------------------------------------------------

❌ Forgetting memoization.

Without SAFE/UNSAFE states,

many DFS traversals repeat work.

------------------------------------------------------------
16. PATTERN RECOGNITION
------------------------------------------------------------

Keywords

Eventually Safe

Cycles

Directed Graph

All Paths

↓

Think

DFS

+

State Machine

+

Memoization

------------------------------------------------------------
17. INTERVIEW QUESTIONS
------------------------------------------------------------

Q1

Why is visited[] alone
not sufficient?

------------------------------------------------------------

Q2

Why does VISITING indicate
a cycle?

------------------------------------------------------------

Q3

Why are SAFE and UNSAFE
memoized states?

------------------------------------------------------------

Q4

Why is this O(V + E)
instead of exponential?

------------------------------------------------------------

Q5

Can this problem be solved
using BFS?

(Hint: Reverse Graph +
Topological Processing)

------------------------------------------------------------
18. RELATED PROBLEMS
------------------------------------------------------------

✓ Course Schedule

✓ Course Schedule II

✓ Detect Cycle in Directed Graph

✓ Topological Sort

✓ Alien Dictionary

✓ Find Eventual Safe States

------------------------------------------------------------
19. RECOGNITION CHEAT SHEET
------------------------------------------------------------

Need

Detect cycle in directed graph

↓

DFS + VISITING state

-----------------------------

Need

Avoid repeated DFS

↓

SAFE / UNSAFE memoization

-----------------------------

Need

Current recursion path

↓

VISITING state

(No separate HashSet needed)

------------------------------------------------------------
20. BIG IDEA
------------------------------------------------------------

The most important realization is that

Current Path

and

Memoization

are simply different STATES
of the same node.

Instead of maintaining multiple
data structures,

model the node as a state machine.

UNVISITED

↓

VISITING

↓

SAFE / UNSAFE

This makes the solution simpler,
cleaner, and naturally avoids
duplicate work.

============================================================
*/

