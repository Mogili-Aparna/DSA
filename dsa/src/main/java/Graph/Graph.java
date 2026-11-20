package Graph;

import java.util.LinkedList;
import java.util.Stack;
/*
============================================================
TOPIC: Graph Traversal (DFS & BFS)
PATTERN: Graph Traversal
============================================================

------------------------------------------------------------
1. PROBLEM
------------------------------------------------------------

Given a graph, visit all reachable vertices
starting from a source vertex.

Two common traversal techniques:

1. Depth First Search (DFS)
2. Breadth First Search (BFS)

Graphs may be

• Directed
• Undirected
• Connected
• Disconnected
• Cyclic
• Acyclic

------------------------------------------------------------
2. OBSERVATION
------------------------------------------------------------

Unlike Trees,

Graphs can have

• Cycles
• Multiple paths to same node

Therefore,

Visited array is mandatory.

Without visited array,

Traversal may become infinite.

------------------------------------------------------------
3. GRAPH REPRESENTATION
------------------------------------------------------------

1. Adjacency Matrix

Space:

O(V²)

Advantages

• O(1) edge lookup

Disadvantages

• Wastes memory for sparse graphs.

------------------------------------------------------------

2. Adjacency List (Preferred)

0 -> 1,2
1 -> 2,3
2 -> 3
3 ->

Space

O(V+E)

Advantages

• Memory efficient
• Most interview problems use it.

------------------------------------------------------------
4. GRAPH IMPLEMENTATION
------------------------------------------------------------

public class Graph {

    private int vertices;

    private List<List<Integer>> adjacencyList;

    public Graph(int vertices){

        this.vertices = vertices;

        adjacencyList = new ArrayList<>();

        for(int i=0;i<vertices;i++){

            adjacencyList.add(new ArrayList<>());

        }
    }

    public void addEdge(int source,
                        int destination,
                        boolean directed){

        adjacencyList
                .get(source)
                .add(destination);

        if(!directed){

            adjacencyList
                    .get(destination)
                    .add(source);
        }
    }
}

------------------------------------------------------------
5. DEPTH FIRST SEARCH (ITERATIVE)
------------------------------------------------------------

Idea

Use Stack.

Visit node.

Push neighbours.

Continue until stack becomes empty.

------------------------------------------------------------
6. IMPLEMENTATION (ITERATIVE DFS)
------------------------------------------------------------

public void DFS(int source){

    boolean[] visited =
            new boolean[vertices];

    Stack<Integer> stack =
            new Stack<>();

    visited[source]=true;

    stack.push(source);

    while(!stack.isEmpty()){

        int vertex = stack.pop();

        System.out.print(vertex+" ");

        List<Integer> neighbours =
                adjacencyList.get(vertex);

        // Reverse order so traversal
        // matches recursive DFS.
        for(int i=neighbours.size()-1;
                i>=0;
                i--){

            int neighbour =
                    neighbours.get(i);

            if(!visited[neighbour]){

                visited[neighbour]=true;

                stack.push(neighbour);
            }
        }
    }
}

------------------------------------------------------------
7. IMPLEMENTATION (RECURSIVE DFS)
------------------------------------------------------------

public void DFSRecursive(int source){

    boolean[] visited =
            new boolean[vertices];

    dfs(source,visited);
}

private void dfs(int vertex,
                 boolean[] visited){

    visited[vertex]=true;

    System.out.print(vertex+" ");

    for(int neighbour :
            adjacencyList.get(vertex)){

        if(!visited[neighbour]){

            dfs(neighbour,visited);
        }
    }
}

------------------------------------------------------------
8. IMPLEMENTATION (BFS)
------------------------------------------------------------

public void BFS(int source){

    boolean[] visited =
            new boolean[vertices];

    Queue<Integer> queue =
            new LinkedList<>();

    visited[source]=true;

    queue.offer(source);

    while(!queue.isEmpty()){

        int vertex = queue.poll();

        System.out.print(vertex+" ");

        for(int neighbour :
                adjacencyList.get(vertex)){

            if(!visited[neighbour]){

                visited[neighbour]=true;

                queue.offer(neighbour);
            }
        }
    }
}

------------------------------------------------------------
9. VISUALIZATION
------------------------------------------------------------

Graph

        0
      /   \
     1     2
    /       \
   3         4

Adjacency List

0 -> [1,2]
1 -> [3]
2 -> [4]
3 -> []
4 -> []

------------------------------------------------------------
10. DRY RUN
------------------------------------------------------------

Recursive DFS

dfs(0)

↓

dfs(1)

↓

dfs(3)

↓

return

↓

dfs(2)

↓

dfs(4)

Traversal

0 1 3 2 4

------------------------------------------------------------

Iterative DFS

Stack

Push

1

Push

2

Top

2

↓

Traversal

0 2 4 1 3

------------------------------------------------------------

If neighbours are pushed in reverse

Push

2

Push

1

Stack Top

1

Traversal

0 1 3 2 4

------------------------------------------------------------
11. WHY DO ITERATIVE AND RECURSIVE DFS
    GIVE DIFFERENT OUTPUTS?
------------------------------------------------------------

Recursive DFS processes neighbours
in the order stored in the adjacency list.

Example

Adjacency

0 -> [1,2]

Recursive

Visit

1

then

2

------------------------------------------------------------

Iterative DFS uses Stack.

If we push

1

then

2

Stack becomes

Top

2

1

LIFO

Therefore

2

is visited first.

------------------------------------------------------------

To make iterative DFS match recursive DFS,

push neighbours in reverse order.

Example

Adjacency

[1,2]

Push

2

then

1

Stack Top

1

Traversal now matches recursion.

------------------------------------------------------------

IMPORTANT

Recursive DFS does NOT always visit
1 before 2.

It simply follows the adjacency list order.

If adjacency list is

[2,1]

Recursive also visits

2 before 1.

General Rule

Whatever order recursive uses,

Iterative should push neighbours
in reverse order.

------------------------------------------------------------
12. BFS vs DFS
------------------------------------------------------------

DFS

Data Structure

Stack

(or recursion)

Explores one branch completely.

Applications

• Cycle Detection
• Topological Sort
• Backtracking
• Connected Components

------------------------------------------------------------

BFS

Data Structure

Queue

Visits level by level.

Applications

• Shortest Path (Unweighted)
• Level Order Traversal
• Minimum Steps problems

------------------------------------------------------------
13. TIME COMPLEXITY ANALYSIS
------------------------------------------------------------

Adjacency List

Space

O(V+E)

Reason

Store every vertex once
and every edge once.

------------------------------------------------------------

DFS

Time

O(V+E)

Reason

Every vertex is visited once.

Every edge is explored once.

------------------------------------------------------------

Recursive DFS

Time

O(V+E)

Reason

Same as iterative DFS.

------------------------------------------------------------

BFS

Time

O(V+E)

Reason

Every vertex enters queue once.

Every edge is processed once.

------------------------------------------------------------
14. SPACE COMPLEXITY ANALYSIS
------------------------------------------------------------

Visited Array

O(V)

------------------------------------------------------------

DFS Stack

Worst Case

O(V)

------------------------------------------------------------

Recursive Call Stack

Worst Case

O(V)

------------------------------------------------------------

BFS Queue

Worst Case

O(V)

------------------------------------------------------------

Overall

O(V)

Extra Space

------------------------------------------------------------
15. IMPORTANT LEARNINGS
------------------------------------------------------------

✓ Graphs require a visited array.

✓ DFS uses Stack.

✓ BFS uses Queue.

✓ Recursive and Iterative DFS
may produce different traversals.

✓ Traversal order depends on
adjacency list order.

✓ Reverse neighbour pushing
makes iterative DFS mimic recursion.

------------------------------------------------------------
16. COMMON MISTAKES
------------------------------------------------------------

❌ Forgetting visited array.

❌ Marking visited after popping
causes duplicate insertions.

Better

Mark visited before
pushing/enqueuing.

------------------------------------------------------------

❌ Assuming DFS traversal is unique.

Multiple valid DFS traversals exist.

------------------------------------------------------------

❌ Forgetting disconnected graphs.

Need

for(int i=0;i<V;i++){

    if(!visited[i])

        DFS(i);

}

------------------------------------------------------------
17. PATTERN RECOGNITION
------------------------------------------------------------

Need

Explore deeply

↓

DFS

------------------------------------------------------------

Need

Minimum edges

↓

BFS

------------------------------------------------------------

Need

Reachability

↓

DFS / BFS

------------------------------------------------------------

Need

Connected Components

↓

Outer loop +
DFS/BFS

------------------------------------------------------------
18. INTERVIEW QUESTIONS
------------------------------------------------------------

Q1

Why do graphs require
a visited array?

------------------------------------------------------------

Q2

Why can recursive and iterative
DFS produce different orders?

------------------------------------------------------------

Q3

How do you make iterative DFS
produce the same traversal
as recursive DFS?

------------------------------------------------------------

Q4

When should BFS be preferred?

------------------------------------------------------------

Q5

Why is BFS shortest path
only for unweighted graphs?

------------------------------------------------------------
19. RELATED PROBLEMS
------------------------------------------------------------

✓ Number of Islands

✓ Clone Graph

✓ Course Schedule

✓ Graph Valid Tree

✓ Connected Components

✓ Rotten Oranges

✓ Word Ladder

✓ Flood Fill

------------------------------------------------------------
20. RECOGNITION CHEAT SHEET
------------------------------------------------------------

Need

Explore one path completely

↓

DFS

-----------------------------

Need

Visit level by level

↓

BFS

-----------------------------

Need

Minimum number of edges

↓

BFS

-----------------------------

Need

Cycle Detection

↓

DFS

-----------------------------

Need

Connected Components

↓

Outer loop + DFS/BFS

------------------------------------------------------------
21. BIG IDEA
------------------------------------------------------------

Trees are a special case of graphs.

Graphs may contain

• Cycles
• Multiple paths
• Disconnected components

DFS and BFS are NOT just traversal
algorithms.

They are the foundation for almost
every graph problem.

Most advanced graph algorithms
(Dijkstra, Prim's, Kruskal,
Topological Sort, SCC, etc.)

are built on top of these two
fundamental traversals.

============================================================
*/
public class Graph {
    private int vertices; // Number of vertices
    private LinkedList<LinkedList<Integer>> adjacencyList; // Adjacency list

    // Constructor
    public Graph(int vertices) {
        this.vertices = vertices;
        adjacencyList = new LinkedList<>();
        for (int i = 0; i < vertices; i++) {
            adjacencyList.add(new LinkedList<>());
        }
    }

    // Method to add an edge to the graph
    public void addEdge(int source, int destination , boolean directed) {
        adjacencyList.get(source).add(destination);
        if(!directed){
            adjacencyList.get(destination).add(source); // For an undirected graph
        }
    }
    public void DFS(int source){
        boolean[] visited = new boolean[vertices];
        Stack<Integer> stack = new Stack<>();
        visited[source] = true;
        stack.push(source);
        while(!stack.isEmpty()){
            int vertex = stack.pop();
            System.out.print(vertex + " ");
            LinkedList<Integer> neighbours = this.adjacencyList.get(vertex);
            for(Integer neighbour : neighbours){
                if(!visited[neighbour]){
                    visited[neighbour] = true;
                    stack.push(neighbour);
                }
            }
        }
    }
    public void DFSRecursive(int source){
        boolean[] visited = new boolean[vertices];
        dfsHelper(source,visited);
    }

    private void dfsHelper(int source, boolean[] visited) {
        if(visited[source])return;
        visited[source] = true;
        System.out.print(source+" ");
        LinkedList<Integer> neighbours = this.adjacencyList.get(source);
        for(Integer neighbour : neighbours){
            if(!visited[neighbour]){
                dfsHelper(neighbour,visited);
            }
        }
    }

    public void BFS(int source){
        boolean[] visited = new boolean[vertices];
        LinkedList<Integer> queue = new LinkedList<>();
        visited[source] = true;
        queue.offer(source);
        while(!queue.isEmpty()){
            int vertex = queue.poll();
            System.out.print(vertex + " ");
            LinkedList<Integer> neighbours = this.adjacencyList.get(vertex);
            for(Integer neighbour : neighbours){
                if(!visited[neighbour]){
                    visited[neighbour] = true;
                    queue.offer(neighbour);
                }
            }
        }
    }

    static void main() {
        Graph graph = new Graph(4);
        graph.addEdge(0, 1, true);
        graph.addEdge(0, 2, true);
        graph.addEdge(1, 2, true);
        graph.addEdge(1, 3, true);
        graph.addEdge(2, 3, true);
        System.out.println("DFS");
        graph.DFS(0);
        System.out.println("\nDFS recursive");
        graph.DFSRecursive(0);
        /*
        * No. DFS does not have a unique traversal order.
        * It depends on the order in which neighbours are visited.
        * Recursive and iterative DFS can produce different valid traversals.
        * If we want the iterative version to mimic the recursive version,
        * we usually push neighbours onto the stack in reverse order of the adjacency list.
        * */
        System.out.println("\nBFS");
        graph.BFS(0);
    }
}
