-one type of BBSTs

AVL Tree Invariant :

The property which keeps AVL tree Balanced is called `Balanced factor(BF)`

> BF(node) = Height(Right SubTree)-Height(Left SubTree)
> where Height is calculated as the number of edges between node and the furthest leaf.

The `invariant` that forces `AVL tree` to remain balanced is the requirement that 
`The balance factor is always either -1 ,0 or +1`

>BF(node) ∈ {-1,0,+1}

AVL Tree Node: 
```java
class Node{
    int data;
    int bf;
    int height;
    Node left;
    Node right;
}
```

if `BF ∉ {-1,0,+1}` then the invariant is not satisfied , so we should use tree rotations 
to transform in such a way that it satisfies the invariant.

AVL Rotations:

>Left-Left Case(BF1 = -2 ,BF2 = -1) : Right Rotation

    Left Left Case:                                        Balanced :
    (BF :-2) 5                                            (BF: 0(+1)4
            / \                                                 / \
        (-1)4   D  ------Right Rotation------->                3   5
          / \                                                 / \ / \
         3   C                                               A  B C  D
        / \
       A   B

>Left-Right Case(BF1=-2 ,BF2 =+1) : left Rotation + Right Rotation 

    Left Right Case:                       Left Left Case:                     Balanced :
    (BF :-2) 5                             (BF :-2) 5                            (BF: 0)4
            / \                                    / \                                 / \  
        (+1)3   D  ---Left Rotation--->       (-1)4   D  ---Right Rotation--->        3   5         
           / \                                   / \                                 / \ / \              
          A   4                                 3   C                               A  B C  D                 
             / \                               / \
            B   C                             A   B

>Right-Right Case(BF1 = +2,BF2=+1) : Left Rotation

        Right Right Case:                                        Balanced :
             3(BF :+2)                                           4(BF: 0(-1))
            / \                                                 / \
            A  4(+1)     ------Left Rotation------->           3   5
              / \                                             / \ / \
              B  5                                           A  B C  D
                / \
               C   D

>Right-Left Case(BF1 = +2,BF2=-1):Right Rotation + Left Rotation

    Right Right Case:                       Right Right Case:                            Balanced :          
     3(BF :+2)                              3(BF :+2)                                  4(BF: 0(-1))           
    / \                                     / \                                        / \           
    A   5(-1)  ---Right Rotation--->        A  4(+1)     ---Left Rotation--->          3   5
      / \                                     / \                                     / \ / \                     
     4   D                                    B  5                                   A  B C  D                     
    / \                                         / \ 
    B   C                                       C  D  

AVL insert :


