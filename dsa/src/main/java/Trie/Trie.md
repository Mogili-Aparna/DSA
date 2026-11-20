# Trie (Prefix Tree)

---

# 1. Why was Trie invented?

```
Why do we need it?
```

Suppose we have a dictionary containing

```
cat
car
care
careful
careless
dog
door
done
```

Now answer

```
Find all words beginning with

car
```

Searching every word one by one is inefficient.

Trie was invented to make

- Prefix Search
- Auto Complete
- Dictionary Search
- Search Suggestions

extremely fast.

---

# 2. What is a Trie?

Trie is a Tree Data Structure.

Also called

```
Prefix Tree
```

Characteristics

- Each node stores one character.
- Every path from root represents a prefix.
- A complete word is identified using
  isWord / isEndOfWord.
- Common prefixes are shared.

Example

Words

```
cat
car
care
```

Trie

```
(root)

   |

   c

   |

   a

  / \

 t*   r*

       |

       e*
```

(* = End of Word)

Notice

```
ca
```

is stored only once.

---

# 3. Why is it called Prefix Tree?

Words

```
car

care

careful

careless
```

share

```
c

↓

a

↓

r

↓

e
```

Instead of storing

```
car

care

careful

careless
```

separately,

Trie stores the common prefix only once.

This reduces duplicate storage.

---

# 4. Why not use an Array/List?

Dictionary

```
cat
car
care
careful
dog
door
done
```

Searching

```
startsWith("car")
```

Need to examine every word.

Time Complexity

```
O(N × L)

N = Number of Words

L = Average Word Length
```

Very slow for millions of words.

---

# 5. Why not use HashMap?

HashMap

```
contains("care")
```

is very fast.

Approximately

```
O(L)
```

(hash computation + lookup)

But

```
startsWith("car")
```

HashMap cannot answer efficiently.

Need to scan every key.

Again

```
O(N × L)
```

HashMap is excellent for

Exact Search.

Trie is excellent for

Prefix Search.

---

# 6. Why Trie is Fast

Searching

```
care
```

Trie simply follows

```
root

↓

c

↓

a

↓

r

↓

e
```

Only

4

characters are visited.

Whether dictionary contains

```
100

or

10 Million
```

words,

Trie still visits only

```
4
```

nodes.

Time

```
O(L)

L = Length of Word
```

NOT

```
Number of Words.
```

---

# 7. Memory Tradeoff

Trie is Faster.

But uses More Memory.

Example

```
cat

dog

sun
```

No shared prefixes.

Trie

```
(root)

 / | \

c d s
```

Each node contains

```
children[26]
```

Most pointers are null.

Trie trades

```
More Memory

↓

Faster Prefix Search
```

---

# 8. Trie Node Structure

```java
class TrieNode{

    TrieNode[] children =
        new TrieNode[26];

    boolean isWord;
}
```

Each node stores

- 26 child references
- End of Word marker

---

# 9. Core Operations

### Insert

Traverse character by character.

Create missing nodes.

Mark

```
isWord = true
```

Time

```
O(L)
```

---

### Search

Traverse character by character.

If any character missing

↓

Word does not exist.

If traversal completes

↓

Check

```
isWord
```

Time

```
O(L)
```

---

### startsWith()

Traverse character by character.

If traversal succeeds

↓

Prefix exists.

No need to check

```
isWord
```

Time

```
O(L)
```

---

### Delete

Delete is recursive.

Three cases.

---

Case 1

Word is a leaf.

```
cat
```

Delete

↓

Remove nodes completely.

---

Case 2

Word is prefix of another.

```
car

care
```

Delete

```
car
```

Cannot delete

```
r
```

Only

```
isWord = false
```

---

Case 3

Delete propagates upward.

Example

```
care
```

Delete

```
care
```

First

Delete

```
e
```

↓

Return to

```
r
```

If

```
r

has no children

AND

isWord == false
```

Delete

```
r
```

↓

Return to

```
a
```

Repeat.

Deletion continues upward

until

A node is still needed.

---

# 10. Rule for Deleting a Node

A node can be deleted only if

```
It is NOT the end
of another word

AND

It has NO children.
```

Both conditions must be true.

---

# 11. Why Delete is Recursive?

The child cannot decide

whether the parent should
be deleted.

Only the parent knows

whether

after deleting its child,

it still has

other children.

Therefore

Delete is naturally implemented

using recursion.

---

# 12. Comparison with Other Data Structures

| Data Structure | Exact Search | Prefix Search | Ordered | Memory |
|---------------|-------------|--------------|---------|--------|
| Array/List | O(N) | O(N) | Yes | Low |
| Sorted Array | O(log N) | Difficult | Yes | Low |
| HashMap | O(L) | O(N × L) | No | Medium |
| BST / TreeMap | O(log N) | Possible | Yes | Medium |
| Trie | O(L) | O(L) | Lexicographical | High |

---

# 13. When to Use Trie?

Use Trie when problems mention

### Prefix Search

```
car...
```

---

### Auto Complete

Google

```
jav
```

↓

```
java

javascript

java stream
```

---

### Contacts

```
An
```

↓

```
Anitha

Anirudh

Ananya
```

---

### Dictionary

```
search()

startsWith()
```

---

### Search Suggestions

Amazon

Flipkart

Netflix

YouTube

---

### Spell Checker

```
receive
```

instead of

```
recieve
```

---

### Longest Prefix Matching

Networking

IP Routing

---

### Large Collection of Strings

Millions of Words

Frequent Prefix Queries

---

# 14. When NOT to Use Trie?

Only Exact Search?

↓

Use

```
HashSet

HashMap
```

Much simpler.

---

Memory Limited?

↓

Trie is expensive.

---

Not Strings?

↓

Trie usually isn't suitable.

---

# 15. Time Complexity

| Operation | Complexity |
|-----------|------------|
| Insert | O(L) |
| Search | O(L) |
| StartsWith | O(L) |
| Delete | O(L) |

where

```
L

=

Length of Word
```

---

# 16. Space Complexity

Worst Case

```
O(Number of Characters)
```

Every character becomes

a new TrieNode.

Shared prefixes reduce

actual memory usage.

---

# 17. Recognition Pattern

Problem mentions

```
Dictionary
```

↓

Trie

-----------------------

Problem mentions

```
Prefix
```

↓

Trie

-----------------------

Problem mentions

```
Autocomplete
```

↓

Trie

-----------------------

Problem mentions

```
Search Suggestions
```

↓

Trie

-----------------------

Problem mentions

```
Contacts Search
```

↓

Trie

-----------------------

Need only Exact Search

↓

HashSet / HashMap

---

# 18. Common Mistakes

❌ Forgetting

```
isWord
```

Every prefix is NOT a word.

---

❌ Thinking Trie is only faster.

Trie is faster

because it uses

more memory.

---

❌ Comparing Trie only with HashMap.

Trie solves

a different problem.

HashMap solves

Exact Lookup.

Trie solves

Prefix Operations.

---

❌ Deleting nodes immediately.

Only delete a node if

```
No Children

AND

Not End of Another Word.
```

---

# 19. Interview Questions

Q1

Why isn't HashMap enough?

---

Q2

Why is Trie called a Prefix Tree?

---

Q3

Why is Trie Search

O(L)

instead of

O(N)?

---

Q4

Why is Delete recursive?

---

Q5

When would you choose HashMap over Trie?

---

Q6

What is the biggest disadvantage of Trie?

---

# 20. Mental Model

Think of Trie as a

Shared Folder Structure.

Example

```
Documents/

    Java/

        Trie.md

        Heap.md

    Graph/

        DFS.md

        BFS.md
```

Folders

```
Documents/

Java/
```

are stored once.

Every file shares the same path.

Trie works exactly the same way.

Words

```
care

careful

careless
```

share

```
c

↓

a

↓

r

↓

e
```

Only the unique suffixes are stored separately.

---

# 21. Recognition Cheat Sheet

Need

Prefix Search

↓

Trie

-----------------------

Need

Autocomplete

↓

Trie

-----------------------

Need

Search Suggestions

↓

Trie

-----------------------

Need

Dictionary Search

↓

Trie

-----------------------

Need

Exact Lookup Only

↓

HashSet / HashMap

-----------------------

Need

Sorted Traversal

↓

BST / TreeMap

---

# 22. Big Idea

Trie was NOT invented to make
exact search faster.

HashMap already does that very well.

Trie was invented to efficiently
store and search large collections
of strings that share common prefixes.

Its biggest strength is answering
prefix-based queries in time
proportional only to the length
of the query string, independent of
the number of stored words.

Whenever you hear

"Prefix"

"Autocomplete"

"Search Suggestions"

"Dictionary"

"Contacts Search"

your first thought should be

```
Trie
```