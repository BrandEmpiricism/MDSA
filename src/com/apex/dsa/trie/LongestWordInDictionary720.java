package com.apex.dsa.trie;

import java.util.Stack;

public class LongestWordInDictionary720 {

    public String longestWord(String[] words) {
        TrieNode root = new TrieNode();

        // Build Trie
        for (String word : words) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
                int i = c - 'a';
                if (node.children[i] == null) {
                    node.children[i] = new TrieNode();
                }
                node = node.children[i];
            }
            node.word = word;
        }

        // DFS
        String result = "";
        Stack<TrieNode> stack = new Stack<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            TrieNode node = stack.pop();
            if (node.word != null || node == root) {
                if (node.word != null) {
                    if (node.word.length() > result.length() ||
                            (node.word.length() == result.length() && node.word.compareTo(result) < 0)) {
                        result = node.word;
                    }
                }
                for (TrieNode child : node.children) {
                    if (child != null && child.word != null) {
                        stack.push(child);
                    }
                }
            }
        }
        return result;
    }
}

class TrieNode {
    TrieNode[] children = new TrieNode[26]; // One for each lowercase letter
    String word = null; // Stores the word ending at this node (if any)
}

