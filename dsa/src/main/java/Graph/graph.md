==================================================
GRAPH GOLDEN RULE
==================================================

Do NOT start by asking:

    "What should I mark as visited?"

Instead ask:

    "During a dry run,
     what work is being repeated?"

Whatever is being repeated should
usually have a corresponding
visited array, state array,
distance array, or memoization.

Examples

Repeated Work
↓

Visit graph node again

↓

visitedNode[]

----------------------------------

Repeated Work
↓

Recompute safe/unsafe status

↓

State[]

----------------------------------

Repeated Work
↓

Board the same bus again

↓

visitedBus[]

----------------------------------

Repeated Work
↓

Expand buses at the same stop again

↓

visitedStop[]

----------------------------------

Repeated Work
↓

Recompute shortest distance

↓

distance[]

==================================================

| Repeated Work           | Information to Store |
| ----------------------- | -------------------- |
| Visit node again        | `visited[]`          |
| Current recursion path  | `VISITING` state     |
| Shortest distance       | `distance[]`         |
| Cheapest cost           | `cost[]`             |
| Already computed answer | `memo[]`             |
| Bus already boarded     | `visitedBus[]`       |
| Stop already expanded   | `visitedStop[]`      |

Notice that all of these are solving the same underlying problem:
 > Don't repeat expensive work.

# Graph Problem Solving Guide

---

# 1. First Understand the Graph

Before thinking about DFS/BFS, ask:

- What are the **nodes**?
- What are the **edges**?
- Is the graph already given?
- Do I need to build it?

Examples

```
Cities
↓

Nodes = Cities

Edges = Roads
```

```
Courses

↓

Nodes = Courses

Edges = Prerequisites
```

```
Bus Routes

↓

Nodes = Bus Routes

Edges = Two buses share at least one stop
```

Sometimes the graph is not obvious.

Always identify the graph first.

---

# 2. Directed or Undirected?

Ask

```
Can I travel both ways?
```

Yes

↓

Undirected Graph

```
A ----- B
```

No

↓

Directed Graph

```
A -----> B
```

This changes everything.

Cycle detection,
Topological Sort,
Safe Nodes,
etc.

only apply to Directed Graphs.

---

# 3. Weighted or Unweighted?

Ask

```
Does every move cost the same?
```

Example

Roads

```
A --5km--> B
```

Weighted.

Example

Word Ladder

Each transformation costs 1.

Unweighted.

Example

Bus Routes

Every bus boarded counts as 1.

Unweighted.

---

# 4. What is the Question Asking?

Classify the problem first.

---

Can I reach the target?

↓

DFS / BFS

---

Traverse every node?

↓

DFS / BFS

---

Connected Components?

↓

Outer Loop + DFS/BFS

---

Detect Cycle?

↓

DFS (Directed)

DFS/Union Find (Undirected)

---

Shortest Path (Equal Edge Cost)?

↓

BFS

---

Shortest Path (Weighted)?

↓

Dijkstra

---

Negative Edge Weights?

↓

Bellman-Ford

---

Topological Ordering?

↓

Topological Sort

---

Minimum Starting Vertices?

↓

Indegree

(No DFS required)

---

# 5. Build the Graph

Common Representations

Adjacency List

```java
Map<Integer, List<Integer>>
```

or

```java
List<List<Integer>>
```

Example

```
0

↓

1

↓

2

Graph

0 -> [1,2]

1 -> [2]

2 -> []
```

---

Adjacency Matrix

```java
int[][] graph
```

Used when

```
graph[i][j]
```

already represents connectivity.

Example

Province Problem.

---

# 6. Should I Use DFS or BFS?

Ask

```
Am I finding ANY path?

or

MINIMUM path?
```

Any path

↓

DFS or BFS

---

Minimum number of moves

(Equal edge cost)

↓

BFS

---

Why?

BFS explores

```
Level 0

↓

Level 1

↓

Level 2

↓

Level 3
```

The first time we reach the target,
we have used the minimum number of moves.

DFS has no such guarantee.

---

# 7. Why BFS Gives the Minimum

BFS is Level Order Traversal.

It completely processes

```
Distance = 1
```

before

```
Distance = 2
```

before

```
Distance = 3
```

Therefore

The first time the target is reached,

it is guaranteed to be the shortest path.

This only holds when

Every edge has equal cost.

---

# 8. Dry Run Before Coding

Always dry run.

While dry running ask

```
What work is repeating?
```

NOT

```
What should I mark visited?
```

This question is much more important.

---

# 9. Choosing Visited Arrays

Don't think

```
visited[]
```

Think

```
What work should not repeat?
```

Examples

Visit graph node again

↓

visitedNode[]

---

Board same bus again

↓

visitedBus[]

---

Expand same bus stop again

↓

visitedStop[]

---

Recompute Safe/Unsafe

↓

State[]

---

Shortest Distance

↓

distance[]

---

Already solved subproblem

↓

memo[]

---

Golden Rule

The repeated work determines
the visited structure.

---

# 10. Can One Visited Array Solve Everything?

No.

Sometimes multiple things repeat.

Example

Bus Routes

Repeated Work 1

```
Boarding same bus
```

↓

visitedBus[]

Repeated Work 2

```
Expanding same stop
```

↓

visitedStop[]

Each prevents different duplicate work.

---

# 11. State vs Visited

Sometimes

visited[]

is not enough.

Example

Detect Cycle in Directed Graph

Need to know

```
Currently Exploring
```

and

```
Already Finished
```

Use

```java
enum State{
    UNVISITED,
    VISITING,
    SAFE,
    UNSAFE
}
```

instead of

```
visited[]
```

---

# 12. Memoization in Graphs

If the answer for a node
never changes,

store it.

Examples

Safe Nodes

↓

SAFE / UNSAFE

---

Shortest Distance

↓

distance[]

---

Dynamic Programming on Graphs

↓

memo[]

Avoid recomputing.

---

# 13. Think About the Cost

What does one edge represent?

Examples

Tree

↓

One Edge

=

One Level

---

Bus Routes

↓

One Edge

=

One Bus Change

---

Word Ladder

↓

One Edge

=

One Word Transformation

---

Network Delay

↓

One Edge

=

Travel Time

Knowing the edge cost usually tells
which algorithm to use.

---

# 14. Graph Modelling

Sometimes the graph is hidden.

Don't immediately code.

Ask

```
What should be the nodes?
```

Example

Bus Routes

Wrong

Nodes = Bus Stops

Better

Nodes = Bus Routes

because we are minimizing

Number of buses boarded.

---

# 15. Build the Right Graph

Sometimes

Changing the graph

makes the solution easy.

Examples

Minimum Starting Vertices

↓

No graph traversal.

Only indegree.

---

Bus Routes

↓

Stop

↓

Buses passing through stop

instead of

Bus

↓

Connected Bus

The right representation often
reduces complexity.

---

# 16. Time Complexity

Adjacency List

```
O(V + E)
```

Adjacency Matrix

```
O(V²)
```

Know when each is appropriate.

---

# 17. Common Graph Patterns

Reachability

↓

DFS / BFS

---

Connected Components

↓

Outer Loop + DFS

---

Cycle Detection

↓

DFS + State

---

Shortest Path

↓

BFS

---

Weighted Shortest Path

↓

Dijkstra

---

Topological Ordering

↓

Kahn / DFS

---

Minimum Starting Nodes

↓

Indegree

---

Disjoint Components

↓

Union Find

---

# 18. Graph Interview Checklist

Before writing code ask:

✅ What are the nodes?

✅ What are the edges?

✅ Directed or Undirected?

✅ Weighted or Unweighted?

✅ What does one edge represent?

✅ Do I need to build the graph?

✅ DFS or BFS?

✅ What work repeats?

✅ What should be memoized?

✅ Do I need visited, state, distance or memo?

✅ Can the graph representation be simplified?

---

# 19. Graph Golden Rules

1. Never choose DFS/BFS before identifying the graph.

2. The graph model is often harder than the algorithm.

3. Dry run before coding.

4. Ask what is recurring, not what is visited.

5. State arrays are more powerful than visited arrays.

6. BFS guarantees the shortest path only when every edge has equal cost.

7. Build the simplest graph possible.

8. If the solution feels overly complicated, question the graph model first.

9. A graph property (like indegree) may solve the problem without traversal.

10. Think first, code second.

---

# 20. Personal Reminder 🌱

While solving every graph problem, ask yourself:

```
1. What is the graph?

2. What does one edge represent?

3. What exactly am I minimizing?

4. Is every edge equally expensive?

5. What work will repeat?

6. What information should I remember
   to avoid repeating that work?
```

If you answer these six questions before coding,
most graph problems become much easier to classify.
