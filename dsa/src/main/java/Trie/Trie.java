package Trie;
class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean isWord;
}
public class Trie {
    private TrieNode root;
    public Trie() {
        root = new TrieNode();
        for(int i = 0; i < 26; i++){
            root.children[i] = null;
        }
    }
    public void insert(String word) {
        TrieNode node = root;
        for(int i = 0; i < word.length(); i++){
            int index = word.charAt(i)-'a';
            if(node.children[index] == null){
                node.children[index] = new TrieNode();
            }
            node = node.children[index];
        }
        node.isWord = true;
    }
    public boolean search(String word) {
        TrieNode node = root;
        for(int i = 0; i < word.length(); i++){
            int index = word.charAt(i)-'a';
            if(node.children[index] == null){
                return false;
            }
            node = node.children[index];
        }
        return node.isWord;
    }
    public void delete(String word) {
        root = deleteKey(root,word,0);
    }
    boolean isEmpty(TrieNode root) {
        for (int i = 0; i < 26; i++) {
            if (root.children[i] != null)
                return false; // Found a child node
        }
        return true; // No children present
    }
    private TrieNode deleteKey(TrieNode root, String word, int depth) {
        if(root == null)return null;
        if(depth == word.length()){
            if(root.isWord){
                root.isWord = false;
            }
            if (isEmpty(root)) {
                root = null;
            }
            return root;
        }
        int index = word.charAt(depth) - 'a';
        TrieNode node = deleteKey(root.children[index],word,depth+1);
        root.children[index] = node;
        if(isEmpty(root) && !root.isWord){
            root = null;
        }
        return root;
    }
    private boolean startsWith(TrieNode root, String prefix) {
        TrieNode node = root;
        for (int i = 0; i < prefix.length(); i++) {
            int index = prefix.charAt(i) - 'a';
            if(node.children[index] == null){
                return false;
            }
            node = node.children[index];
        }
        return true;
    }
}
