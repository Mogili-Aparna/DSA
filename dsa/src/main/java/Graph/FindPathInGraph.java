package Graph;
/*
============================================================
Problem: Find if Path Exists in Graph
Pattern: Graph Traversal (DFS/BFS)
Difficulty: Easy
============================================================

------------------------------------------------------------
1. PROBLEM
------------------------------------------------------------

Given

n vertices numbered from 0 to n-1

edges[][]

start vertex

destination vertex

Return true if there exists a path
from start to destination.

Graph is Undirected.

------------------------------------------------------------
2. OBSERVATION
------------------------------------------------------------

Need to determine only whether
a path exists.

Need NOT find

• Shortest Path
• All Paths

Simply explore reachable vertices.

Graph may contain cycles.

Visited array is mandatory.

------------------------------------------------------------
3. INTUITION
------------------------------------------------------------

Imagine exploring a maze.

Start from source.

Keep visiting neighbours.

If destination is reached

Return true immediately.

If every reachable vertex is visited
without finding destination

Return false.

------------------------------------------------------------
4. APPROACHES
------------------------------------------------------------

Approach 1

DFS

Explore one branch completely.

Uses

Stack

or

Recursion.

------------------------------------------------------------

Approach 2

BFS

Explore level by level.

Uses Queue.

Both work equally well because
the problem only asks whether
a path exists.

------------------------------------------------------------
5. ALGORITHM
------------------------------------------------------------

Step 1

Build Adjacency List.

------------------------------------------------------------

Step 2

Create visited[].

------------------------------------------------------------

Step 3

Push source into Stack.

Mark source visited.

------------------------------------------------------------

Step 4

While stack is not empty

Pop vertex.

If vertex == destination

Return true.

Visit all unvisited neighbours.

Mark neighbour visited.

Push neighbour.

------------------------------------------------------------

Step 5

Traversal completed.

Destination never found.

Return false.

------------------------------------------------------------
6. IMPLEMENTATION
------------------------------------------------------------

public boolean validPath(int n,
                         int[][] edges,
                         int source,
                         int destination) {

    List<List<Integer>> graph =
            new ArrayList<>();

    for(int i=0;i<n;i++){

        graph.add(new ArrayList<>());
    }

    // Build Undirected Graph
    for(int[] edge : edges){

        graph.get(edge[0]).add(edge[1]);

        graph.get(edge[1]).add(edge[0]);
    }

    boolean[] visited =
            new boolean[n];

    Stack<Integer> stack =
            new Stack<>();

    visited[source]=true;

    stack.push(source);

    while(!stack.isEmpty()){

        int vertex = stack.pop();

        if(vertex==destination){

            return true;
        }

        for(int neighbour :
                graph.get(vertex)){

            if(!visited[neighbour]){

                visited[neighbour]=true;

                stack.push(neighbour);
            }
        }
    }

    return false;
}

------------------------------------------------------------
7. VISUALIZATION
------------------------------------------------------------

Edges

0 - 1

|   |

2 - 3

Adjacency List

0 -> [1,2]

1 -> [0,3]

2 -> [0,3]

3 -> [1,2]

------------------------------------------------------------
8. DRY RUN
------------------------------------------------------------

Start

0

Destination

3

Stack

0

Visited

0

--------------------------

Pop

0

Push

1

2

Visited

0 1 2

--------------------------

Pop

2

Push

3

Visited

0 1 2 3

--------------------------

Pop

3

Destination Found

Return true

------------------------------------------------------------
9. TIME COMPLEXITY ANALYSIS
------------------------------------------------------------

Building Graph

O(V + E)

Reason

Create adjacency list for every
vertex and insert every edge.

------------------------------------------------------------

DFS

O(V + E)

Reason

Every vertex is visited once.

Every edge is explored once.

------------------------------------------------------------

Overall

O(V + E)

------------------------------------------------------------
10. SPACE COMPLEXITY ANALYSIS
------------------------------------------------------------

Adjacency List

O(V + E)

Visited Array

O(V)

Stack

O(V)

Overall

O(V + E)

------------------------------------------------------------
11. IMPORTANT LEARNINGS
------------------------------------------------------------

✓ Convert edge list into adjacency list.

✓ Mark visited BEFORE pushing into stack.

✓ Early return when destination is found.

✓ No need to traverse remaining graph
once destination is reached.

✓ DFS and BFS are both valid solutions.

------------------------------------------------------------
12. COMMON MISTAKES
------------------------------------------------------------

❌ Forgetting visited array.

Causes infinite traversal in cyclic graphs.

------------------------------------------------------------

❌ Marking visited after popping.

Same vertex may be pushed
multiple times.

Better

visited[neighbour]=true;

stack.push(neighbour);

------------------------------------------------------------

❌ Forgetting reverse edge in
Undirected Graph.

Correct

graph.get(u).add(v);

graph.get(v).add(u);

------------------------------------------------------------

❌ Traversing disconnected components.

Not required.

Question asks

"Is destination reachable from source?"

Only vertices reachable from
source need to be explored.

------------------------------------------------------------
13. DIRECTED vs UNDIRECTED GRAPH
------------------------------------------------------------

Undirected

0 ---- 1

Both vertices can reach each other.

Implementation

graph.get(u).add(v);

graph.get(v).add(u);

------------------------------------------------------------

Directed

0 ---> 1

Only

0

can reach

1

Implementation

graph.get(u).add(v);

DO NOT add

graph.get(v).add(u);

Otherwise,

the graph incorrectly becomes
Undirected.

------------------------------------------------------------
14. PATTERN RECOGNITION
------------------------------------------------------------

Question asks

Can A reach B?

↓

DFS / BFS

------------------------------------------------------------

Need

Shortest Path
(Unweighted)

↓

BFS

------------------------------------------------------------

Need

Explore every possible path

↓

DFS

------------------------------------------------------------
15. INTERVIEW QUESTIONS
------------------------------------------------------------

Q1

Why is visited array necessary?

------------------------------------------------------------

Q2

Can BFS also solve this problem?

------------------------------------------------------------

Q3

Why mark visited before pushing?

------------------------------------------------------------

Q4

Why don't we loop over every vertex?

------------------------------------------------------------

Q5

What changes if the graph is directed?

------------------------------------------------------------
16. RELATED PROBLEMS
------------------------------------------------------------

✓ Number of Provinces

✓ Number of Islands

✓ Clone Graph

✓ Course Schedule

✓ Graph Valid Tree

✓ Connected Components

------------------------------------------------------------
17. RECOGNITION CHEAT SHEET
------------------------------------------------------------

Keywords

Path Exists

Reachability

Can Reach

Connected

↓

Think

DFS

or

BFS

------------------------------------------------------------
18. BIG IDEA
------------------------------------------------------------

A graph traversal starting from the
source naturally explores every
vertex that is reachable.

If the destination is encountered,

Return true immediately.

Otherwise,

after traversal completes,

no path exists.

============================================================
*/
import java.util.*;

public class FindPathInGraph {
    private boolean[] visited; // To keep track of visited nodes

    public boolean validPath(int n, int[][] edges, int start, int end) {
        // ToDo: Write Your Code Here.
        if(edges == null) return false;
        System.out.println(n);
        List<List<Integer>> graph = new ArrayList<>();
        for(int i =0 ;i<n;i++){
            graph.add(new ArrayList<Integer>());
        }
        for(int[] edge:edges ){
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }
        return DFS(n,start,graph,end);//if disconnected graph as we are not looping it will always return false
    }
    public boolean DFS(int n, int source,List<List<Integer>> graph ,int end){
        visited = new boolean[n];
        Stack<Integer> stack = new Stack<>();
        visited[source] = true;
        stack.push(source);
        while(!stack.isEmpty()){
            int vertex = stack.pop();
            System.out.println(vertex);
            if(vertex == end) return true;
            List<Integer> neighbours = graph.get(vertex);
            for(int neighbour:neighbours){
                if(!visited[neighbour]){
                    System.out.println(neighbour);
                    if(neighbour == end) return true;
                    visited[neighbour]=true;
                    stack.push(neighbour);
                }
            }
        }
        return false;
    }

}
