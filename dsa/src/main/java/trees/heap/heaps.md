Heap:
- tree based ds that satisfies heap invariant.
- heap invariant: (heap property) if A is a parent node of B 
then A is ordered with respect to B for all nodes (A, B ,etc.) in the heap
i.e, value of node is >= child nodes(MAX_Heap) or vice verse(MIN_Heap).

            8  <------root of the tree is max or min---> 0
           / \                                          /  \
          7   6                                        2    3
         / \   \                                      / \  / \
        3   2   5                                    4   5 6  4
         Max Heap                                     Min Heap
- is Valid Heap? 
1. 
       root--->  8
                / \
               7   7
              / \ / \
             3  2 3  2 <--- doesn't satisfy heap invariant (other nodes are 
            / \     / \     satisfying max heap property while this violates it)
           3   2   3   2
          Not A Heap Tree
2. 
            
                    0
                  / | \
                 1  1  1 <--- trees like these r called binominal heaps
                / \  \
                2  2  2
                |
                3
                Its A Min Heap
3. 
        
                 0
                / \
               2   3   6
              /     \ / \
             5       6   \   7
            / \     / \   \ /|\
           6  11   7   6   7 8 9
            It's a Min heap
4.
                8
               / \        this is not even a tree.
              6   6  <--- cycle formation(6-8-6-4-back to 6)
             / \ / \      heaps are basically tree based ds 
            2   4   2     trees doesn't have cycles.all heaps must be trees.
            Not a Heap 
5. 

                7 
            yes, its a heap
6.  
            
            5
            |
            5
            |
            5
            yes, its a heap
7. 
            
            5   <-- its has min heap variant here
            |
            10  <-- while this has max heap variant here
            |
            5
            so, its not a Heap
8. what if we transform above tree to the following.  
                
                10
                / \
               5   5
            It's a Max Heap.

# When and Where PQ is used ?
-   certain implementations of dijkstra's shortest path algorithm
-   anytime we need to dynamically fetch 'next best' or 'next worst' element
-   used in Huffman Coding (which is often used for lossless data compression)
-   BFS algo such as A* use PQs to continuously grab the next promising node.
-   used by Minimum spanning tree(MST) algorithms.
Therefore, PQs are mostly needed in graph theory.(we see them often there)

## Types of heaps
    Heap type	        Structure
    Binary Heap	        Each node has at most 2 children
    Ternary Heap	    Each node has at most 3 children
    d-ary Heap	        Each node has at most d children
    Binomial Heap	    Collection of binomial trees
    Fibonacci Heap	    Collection of heap-ordered trees






                
