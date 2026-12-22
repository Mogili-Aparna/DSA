package trees.BinaryTrees;
/*
Preorder = Root → Left → Right
Postorder = Left → Right → Root

for one child , we don't know if its left or right of root
so we can't construct

Consider these two different trees:
Tree A
    1
   /
  2



Tree B
    1
     \
      2


Both produce exactly the same traversals:
- Preorder: [1, 2]
- Postorder: [2, 1]
Therefore, we cannot uniquely reconstruct an arbitrary binary tree from only Preorder and Postorder.

Important exception: If the tree is guaranteed to be a full binary tree (every node has either zero or two children), reconstruction is possible when values are unique.

*/
public class BuildTreePreOrderPostOrder {
}
