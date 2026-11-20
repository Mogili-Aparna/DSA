package Trie;
/*
============================================================
PROBLEM: Index Pairs of a String (LeetCode 1065)
PATTERN: Trie + String Traversal
============================================================

------------------------------------------------------------
1. PROBLEM
------------------------------------------------------------

Given

text

and

a dictionary of words,

return every

[start, end]

such that

text[start...end]

exists in the dictionary.

Overlapping matches are allowed.

------------------------------------------------------------
2. FIRST OBSERVATION
------------------------------------------------------------

We have

One Large String

+

Many Dictionary Words.

Question

Which collection should become
the Trie?

Answer

The Dictionary.

Because

we repeatedly search
dictionary words inside the text.

------------------------------------------------------------
3. WHY NOT BUILD TRIE ON TEXT?
------------------------------------------------------------

Example

text

Programming

Searching

gram

Trie stores prefixes.

Programming

starts only from

P

It cannot naturally answer

gram

unless we insert

every suffix.

Programming

rogramming

ogramming

gramming

...

This becomes a

Suffix Trie

which is expensive.

Instead,

build Trie using

Dictionary Words.

------------------------------------------------------------
4. BUILD THE TRIE
------------------------------------------------------------

Words

story

fleet

leetcode

Trie

                (root)

             /     |      \

            s      f       l

            |      |       |

            t      l       e

            |      |       |

            o      e       e

            |      |       |

            r      e       t

            |      |       |

            y*     t*      c

                           |

                           o

                           |

                           d

                           |

                           e*

(* = End Of Word)

------------------------------------------------------------
5. MAIN IDEA
------------------------------------------------------------

For EVERY position in the text,

ask

"Can any dictionary word
start here?"

Each starting position is an
independent search.

------------------------------------------------------------
6. DRY RUN
------------------------------------------------------------

text

thestoryofleetcodeandme

--------------------------------

Start = 0

t...

Start from

Trie Root

No child

't'

Stop.

--------------------------------

Start = 1

h...

Trie Root

No child

'h'

Stop.

--------------------------------

Start = 2

e...

No child

Stop.

--------------------------------

Start = 3

story...

Trie Root

↓

s

↓

t

↓

o

↓

r

↓

y

Reached

isWord

Record

[3,7]

Continue

Next character

'o'

No child

Stop.

--------------------------------

Start = 4

Again

Start from

Trie Root

NOT

the previous Trie node.

Every starting index gets

its own Trie traversal.

------------------------------------------------------------
7. IMPORTANT OBSERVATION
------------------------------------------------------------

Do NOT continue

where the previous search ended.

Wrong

Index 3

↓

Continue from

Index 8

Correct

Every index gets a fresh search.

Pseudo

for(start = 0...)

{

    node = root

    end = start

    ...

}

------------------------------------------------------------
8. WHY NO VISITED ARRAY?
------------------------------------------------------------

Example

text

story......story

words

story

Expected

[0,4]

[10,14]

Both occurrences are valid.

If we mark

story

visited,

we miss the second occurrence.

Each starting position

asks a different question.

Therefore

No visited array.

------------------------------------------------------------
9. TWO POINTERS
------------------------------------------------------------

Use

start

and

end

NOT

just one index.

--------------------------------

start

Current starting position.

Never changes during
one Trie traversal.

--------------------------------

end

Moves forward while
matching characters
inside the Trie.

------------------------------------------------------------
10. ALGORITHM
------------------------------------------------------------

Step 1

Build Trie from
dictionary words.

--------------------------------

Step 2

For every

start

in text

--------------------------------

node = root

end = start

--------------------------------

While

end < text.length()

--------------------------------

Current Character

↓

Move inside Trie

--------------------------------

If child missing

↓

Break.

--------------------------------

If

isWord == true

↓

Record

[start,end]

--------------------------------

Move

end++

--------------------------------

Repeat for next

start

------------------------------------------------------------
11. RESULT SIZE
------------------------------------------------------------

We do NOT know
how many matches exist.

Example

text

aaaa

words

a

aa

aaa

Matches

[0,0]

[0,1]

[0,2]

[1,1]

[1,2]

[1,3]

[2,2]

[2,3]

[3,3]

9 matches

Only

3 words.

Therefore

Cannot use

int[][] result =
new int[words.length][2];

Instead

Use

List<List<Integer>>

or

List<int[]>

------------------------------------------------------------
12. WHY TRIE?
------------------------------------------------------------

Without Trie

For every word

↓

Search entire text.

Repeated work.

--------------------------------

Trie

Build once.

Reuse for every
starting position.

------------------------------------------------------------
13. TIME COMPLEXITY
------------------------------------------------------------

Let

N = Length of Text

L = Longest Word Length

--------------------------------

Build Trie

O(total characters
in dictionary)

--------------------------------

Search

For every

start

walk at most

L

characters.

Overall

O(N × L)

NOT

O(N²)

because traversal
stops immediately
when Trie path ends.

------------------------------------------------------------
14. SPACE COMPLEXITY
------------------------------------------------------------

Trie

O(total characters
in dictionary)

--------------------------------

Result

O(number of matches)

------------------------------------------------------------
15. IMPLEMENTATION
------------------------------------------------------------

Build Trie

↓

Outer Loop

start = 0 → text.length()-1

↓

node = root

↓

Inner Loop

end = start

↓

Move inside Trie

↓

If

isWord

↓

Record

[start,end]

↓

If child missing

↓

Break

↓

Repeat.

------------------------------------------------------------
16. COMMON MISTAKES
------------------------------------------------------------

❌ Building Trie
using Text.

Correct

Build Trie
using Dictionary.

--------------------------------

❌ Continuing Trie traversal
from previous start index.

Correct

Restart from

Trie Root

for every start.

--------------------------------

❌ Using only one pointer.

Need

start

and

end.

--------------------------------

❌ Using visited array.

Each starting position
is independent.

No visited required.

--------------------------------

❌ Fixed-size result array.

Number of matches
is unknown.

Use List.

------------------------------------------------------------
17. PATTERN RECOGNITION
------------------------------------------------------------

Problem says

One Large Text

+

Many Dictionary Words

↓

Trie

--------------------------------

Need

All occurrences

↓

Start search
from every index.

--------------------------------

Need

Prefix Matching

↓

Trie

------------------------------------------------------------
18. BIG IDEA
------------------------------------------------------------

The Trie is NOT used
to scan the text once.

Instead,

the Trie acts as a
Dictionary Checker.

For every starting index,

we walk forward through
the text while simultaneously
walking through the Trie.

The traversal stops as soon as

the current character
does not exist in the Trie.

Every time

isWord == true,

we have found
a complete dictionary word
starting at

start

and ending at

end.

============================================================
*/
//============================================================
// IMPLEMENTATION
//============================================================

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {

    public List<List<Integer>> indexPairs(String text, List<String> words) {

        List<List<Integer>> result = new ArrayList<>();

        //----------------------------------------------------
        // Build Trie
        //----------------------------------------------------

        TrieNode root = new TrieNode();

        for (String word : words) {

            TrieNode node = root;

            for (char ch : word.toCharArray()) {

                int index = ch - 'a';

                if (node.children[index] == null) {
                    node.children[index] = new TrieNode();
                }

                node = node.children[index];
            }

            node.isWord = true;
        }

        //----------------------------------------------------
        // Search every starting position in text
        //----------------------------------------------------

        for (int start = 0; start < text.length(); start++) {

            TrieNode node = root;

            for (int end = start; end < text.length(); end++) {

                int index = text.charAt(end) - 'a';

                if (node.children[index] == null) {
                    break;
                }

                node = node.children[index];

                if (node.isWord) {
                    result.add(Arrays.asList(start, end));
                }
            }
        }

        return result;
    }
}
