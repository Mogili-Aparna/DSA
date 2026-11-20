package Graph;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/*
============================================================
PROBLEM: Minimum Number of Vertices to Reach All Nodes
(LeetCode 1557)
PATTERN: Graph Property (Indegree)
Difficulty: Medium
============================================================

------------------------------------------------------------
1. PROBLEM
------------------------------------------------------------

Given a Directed Acyclic Graph (DAG),

Find the smallest set of starting vertices
from which every node in the graph
can be reached.

Return the answer in any order.

------------------------------------------------------------
2. OBSERVATION
------------------------------------------------------------

The question is NOT asking

• Can we reach a node?

• Traverse the graph.

• Find shortest path.

Instead it asks

"What nodes MUST be chosen initially?"

------------------------------------------------------------
3. INTUITION
------------------------------------------------------------

Suppose

4 → 3 → 2 → 1 → 0

Can node 0 be reached?

YES

Can node 1 be reached?

YES

Can node 2 be reached?

YES

Can node 3 be reached?

YES

Can node 4 be reached?

NO

Nobody points to node 4.

Therefore,

Node 4 MUST be selected.

------------------------------------------------------------
4. KEY OBSERVATION
------------------------------------------------------------

A node having

Indegree = 0

cannot be reached from
any other node.

Therefore,

it must be included
in the answer.

------------------------------------------------------------

A node having

Indegree > 0

can already be reached
from another node.

No need to start there.

------------------------------------------------------------
5. ALGORITHM
------------------------------------------------------------

Step 1

Create a HashSet.

------------------------------------------------------------

Step 2

Traverse every edge.

Store every destination
vertex in the HashSet.

These are nodes having
incoming edges.

------------------------------------------------------------

Step 3

Loop from

0

to

n-1

------------------------------------------------------------

Step 4

If a node is NOT present
in the HashSet,

add it to the answer.

------------------------------------------------------------
6. IMPLEMENTATION
------------------------------------------------------------
*/
public class MinimumNumberOfVertices {
    public List<Integer> findSmallestSetOfVertices(
            int n,
            List<List<Integer>> edges) {

        List<Integer> result =
                new ArrayList<>();

        Set<Integer> incoming =
                new HashSet<>();

        for (List<Integer> edge : edges) {

            incoming.add(edge.get(1));
        }

        for (int node = 0; node < n; node++) {

            if (!incoming.contains(node)) {

                result.add(node);
            }
        }

        return result;
    }
}
/*
------------------------------------------------------------
7. VISUALIZATION
------------------------------------------------------------

Example

0 → 1

↓

2 → 5

3 → 4

↓

2

Incoming Nodes

1

2

4

5

Missing

0

3

Answer

[0,3]

------------------------------------------------------------
8. DRY RUN
------------------------------------------------------------

Edges

0 → 1

0 → 2

2 → 5

3 → 4

4 → 2

----------------------------------

Incoming Set

{1,2,4,5}

----------------------------------

Loop

0

Not Present

↓

Answer

[0]

----------------------------------

1

Present

Skip

----------------------------------

2

Present

Skip

----------------------------------

3

Not Present

↓

Answer

[0,3]

----------------------------------

4

Present

Skip

----------------------------------

5

Present

Skip

------------------------------------------------------------
9. WHY DFS FAILS
------------------------------------------------------------

Consider

4 → 3 → 2 → 1 → 0

If we simply perform

Outer Loop

+

DFS

We start from

0

because it is unvisited.

DFS only visits

0

Then

1

Then

2

Then

3

Then

4

Each appears unvisited
when encountered in the outer loop.

Answer becomes

[0,1,2,3,4]

Incorrect.

Reason

"Unvisited"

does NOT mean

"Cannot be reached."

------------------------------------------------------------
10. WHY INDEGREE WORKS
------------------------------------------------------------

Suppose

A → B

If we start from A,

we automatically visit B.

Therefore,

B never needs to be
an initial node.

------------------------------------------------------------

Suppose

Nobody points to C.

There is no incoming edge.

No other node can reach C.

Therefore,

C MUST be selected.

------------------------------------------------------------
11. PROOF OF CORRECTNESS
------------------------------------------------------------

Every node with

Indegree = 0

must be selected,

because no other node
can reach it.

------------------------------------------------------------

Every node with

Indegree > 0

already has at least one
incoming edge,

so there exists another node
that can reach it.

------------------------------------------------------------

Therefore,

Selecting exactly all
Indegree-0 nodes

gives the smallest possible answer.

------------------------------------------------------------
12. TIME COMPLEXITY ANALYSIS
------------------------------------------------------------

Let

V = Number of Vertices

E = Number of Edges

Traverse all edges

O(E)

Traverse all vertices

O(V)

Overall

O(V + E)

------------------------------------------------------------
13. SPACE COMPLEXITY ANALYSIS
------------------------------------------------------------

HashSet

Stores at most

V

vertices.

Overall

O(V)

------------------------------------------------------------
14. IMPORTANT LEARNINGS
------------------------------------------------------------

✓ Not every graph problem
requires DFS/BFS.

✓ Sometimes the answer comes
from a graph property.

✓ Indegree = Number of
incoming edges.

✓ Nodes with Indegree 0
must be starting nodes.

✓ "Unvisited" is NOT the same
as "Unreachable."

------------------------------------------------------------
15. COMMON MISTAKES
------------------------------------------------------------

❌ Running DFS from every
unvisited node.

Works for Connected Components,
but not here.

------------------------------------------------------------

❌ Confusing

Unvisited

with

Cannot be reached.

------------------------------------------------------------

❌ Building an adjacency list.

It is unnecessary.

Only incoming edges matter.

------------------------------------------------------------
16. PATTERN RECOGNITION
------------------------------------------------------------

Question asks

Minimum Starting Vertices

↓

Think

Indegree

----------------------------

Question asks

Who cannot be reached?

↓

Indegree = 0

----------------------------

Question asks

Reachability

↓

DFS/BFS

------------------------------------------------------------
17. INTERVIEW QUESTIONS
------------------------------------------------------------

Q1

Why is DFS unnecessary?

------------------------------------------------------------

Q2

Why are only Indegree-0
nodes required?

------------------------------------------------------------

Q3

Can there ever be an answer
without an Indegree-0 node
in a DAG?

(Hint: Think about DAG properties.)

------------------------------------------------------------

Q4

Would this solution work
if cycles were allowed?

Why or why not?

------------------------------------------------------------
18. RELATED PROBLEMS
------------------------------------------------------------

✓ Course Schedule

✓ Topological Sort

✓ Alien Dictionary

✓ Minimum Number of Vertices
to Reach All Nodes

✓ Parallel Courses

------------------------------------------------------------
19. RECOGNITION CHEAT SHEET
------------------------------------------------------------

Need

Minimum starting nodes

↓

Indegree

----------------------------

Need

Nodes unreachable from others

↓

Indegree = 0

----------------------------

Need

Graph traversal

↓

DFS / BFS

------------------------------------------------------------
20. BIG IDEA
------------------------------------------------------------

The hardest part of this problem
is recognizing that it is NOT a
traversal problem.

Instead of asking

"How do I visit every node?"

ask

"Which nodes cannot possibly
be visited from anywhere else?"

Those nodes are exactly the
vertices with Indegree = 0.

Recognizing the underlying graph
property often leads to a much
simpler solution than immediately
reaching for DFS or BFS.

============================================================
*/
