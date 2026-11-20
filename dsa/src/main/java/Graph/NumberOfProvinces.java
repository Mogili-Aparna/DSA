package Graph;

import java.util.Stack;

/*
============================================================
Problem: Number of Provinces
Pattern: Graph Traversal | Connected Components
Difficulty: Medium
============================================================

------------------------------------------------------------
1. PROBLEM
------------------------------------------------------------

There are n cities.

Some cities are directly connected.

If

A -> B

and

B -> C

then

A and C belong to the same province.

Given an adjacency matrix

isConnected[][]

Return the total number of provinces.

------------------------------------------------------------
2. OBSERVATION
------------------------------------------------------------

This is NOT a shortest path problem.

We only need to count how many
independent groups (connected components)
exist in the graph.

There is NO fixed source node.

Therefore,

we must start a traversal from every
unvisited city.

------------------------------------------------------------
3. INTUITION
------------------------------------------------------------

Imagine each province as an island.

Whenever we discover an unvisited city,

we have found a NEW province.

Perform DFS/BFS to visit every city
belonging to that province.

When DFS finishes,

all cities in that province are visited.

Continue searching for another
unvisited city.

------------------------------------------------------------
4. APPROACHES
------------------------------------------------------------

Approach 1 (Optimal)

DFS

Start DFS from every unvisited vertex.

Every DFS explores exactly one province.

------------------------------------------------------------

Approach 2

BFS

Same idea using Queue.

------------------------------------------------------------

Approach 3

Union Find (Disjoint Set Union)

Union every connected pair.

Finally count unique parents.

The boilerplate parent[] array was
provided because this problem can
also be solved using Union-Find.

------------------------------------------------------------
5. ALGORITHM
------------------------------------------------------------

Step 1

Create visited[].

------------------------------------------------------------

Step 2

Loop through every city.

------------------------------------------------------------

Step 3

If city is unvisited

Increment province count.

------------------------------------------------------------

Step 4

Perform DFS/BFS.

Visit every city reachable from it.

------------------------------------------------------------

Step 5

Continue outer loop until all cities
are visited.

------------------------------------------------------------
6. VISUALIZATION
------------------------------------------------------------

Input Matrix

1 1 0
1 1 0
0 0 1

Graph

0 ----- 1

2

Province 1

0 1

Province 2

2

Answer

2

------------------------------------------------------------
7. DRY RUN
------------------------------------------------------------

visited

F F F

count = 0

------------------------------------

i = 0

Not visited

count = 1

DFS

Visit

0

↓

1

visited

T T F

------------------------------------

i = 1

Already visited

Skip

------------------------------------

i = 2

Not visited

count = 2

DFS

Visit

2

visited

T T T

------------------------------------

Traversal Finished

Answer = 2

------------------------------------------------------------
8. IMPLEMENTATION
------------------------------------------------------------
*/
public class NumberOfProvinces {

    public int findProvinces(int[][] isConnected) {

        int n = isConnected.length;

        boolean[] visited = new boolean[n];

        int provinces = 0;

        Stack<Integer> stack = new Stack<>();

        for(int city=0; city<n; city++){

            if(visited[city]){

                continue;
            }

            provinces++;

            visited[city] = true;

            stack.push(city);

            while(!stack.isEmpty()){

                int vertex = stack.pop();

                for(int neighbour=0;
                    neighbour<n;
                    neighbour++){

                    if(isConnected[vertex][neighbour]==1
                            && !visited[neighbour]){

                        visited[neighbour]=true;

                        stack.push(neighbour);
                    }
                }
            }
        }

        return provinces;
    }
}
/*
------------------------------------------------------------
9. CODE EXPLANATION
------------------------------------------------------------

visited[]

Prevents revisiting cities.

------------------------------------------------------------

Outer Loop

Starts DFS for every
unvisited city.

Each DFS represents exactly
one province.

------------------------------------------------------------

Stack

Performs iterative DFS.

------------------------------------------------------------

Adjacency Matrix

Each row represents
all neighbours of one city.

If

isConnected[u][v] == 1

then

u and v are directly connected.

------------------------------------------------------------
10. TIME COMPLEXITY ANALYSIS
------------------------------------------------------------

Let

V = Number of Cities

Outer Loop

Runs

V

times.

------------------------------------------------------------

DFS

Every city is visited only once.

However,

for every visited city,

we scan its entire row in the
adjacency matrix.

Each row contains

V

columns.

Therefore,

V cities

×

V columns

=

O(V²)

------------------------------------------------------------

Overall Time

O(V²)

------------------------------------------------------------
11. SPACE COMPLEXITY ANALYSIS
------------------------------------------------------------

Visited Array

O(V)

------------------------------------------------------------

Stack

Worst Case

O(V)

------------------------------------------------------------

Overall

O(V)

------------------------------------------------------------
12. IMPORTANT LEARNINGS
------------------------------------------------------------

✓ Number of Provinces is simply
finding Connected Components.

✓ No source node is given.

✓ Start DFS/BFS from every
unvisited vertex.

✓ Each DFS discovers exactly
one province.

✓ Adjacency Matrix changes the
time complexity to O(V²).

✓ Union-Find is another common
solution for this problem.

------------------------------------------------------------
13. COMMON MISTAKES
------------------------------------------------------------

❌ Looking for shortest path.

Not required.

------------------------------------------------------------

❌ Forgetting the outer loop.

Without it,

disconnected provinces are never visited.

------------------------------------------------------------

❌ Incrementing province count
inside DFS.

Wrong.

Increment only when starting a
new DFS.

------------------------------------------------------------

❌ Forgetting visited[].

Causes repeated traversal.

------------------------------------------------------------

❌ Assuming adjacency matrix gives
O(V+E).

Incorrect.

Every row must be scanned completely.

Time becomes

O(V²).

------------------------------------------------------------
14. PATTERN RECOGNITION
------------------------------------------------------------

Question contains

Number of Groups

↓

Connected Components

↓

Outer Loop

+

DFS/BFS

+

Count++

------------------------------------------------------------

Examples

✓ Number of Provinces

✓ Number of Islands

✓ Connected Components

✓ Friend Circles

------------------------------------------------------------
15. INTERVIEW QUESTIONS
------------------------------------------------------------

Q1

Why do we need the outer loop?

------------------------------------------------------------

Q2

Why is this different from
the Valid Path problem?

------------------------------------------------------------

Q3

Why is the complexity O(V²)
instead of O(V+E)?

------------------------------------------------------------

Q4

Can BFS solve this problem?

------------------------------------------------------------

Q5

How would you solve it using
Union-Find?

------------------------------------------------------------
16. RELATED PROBLEMS
------------------------------------------------------------

✓ Number of Islands

✓ Connected Components in Graph

✓ Graph Valid Tree

✓ Redundant Connection

✓ Accounts Merge

✓ Number of Islands II

------------------------------------------------------------
17. RECOGNITION CHEAT SHEET
------------------------------------------------------------

Keywords

Province

Groups

Clusters

Friend Circles

Connected Components

↓

Think

Outer Loop

+

DFS/BFS

+

Count++

------------------------------------------------------------
18. BIG IDEA
------------------------------------------------------------

Whenever the question asks

"How many independent groups exist?"

Think of the graph as being divided
into connected components.

Start a traversal from every
unvisited vertex.

Each traversal discovers exactly
one connected component.

Therefore,

Number of DFS/BFS traversals

=

Number of Provinces.

============================================================
*/

