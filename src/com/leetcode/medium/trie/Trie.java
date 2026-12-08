package com.leetcode.medium.trie;

public class Trie {
    TrieNode root;
    public Trie() {
        root = new TrieNode();
    }

    public TrieNode getRoot() {
        return this.root;
    }

    public void insert(String word) {
        TrieNode curr = root;
        for(int i=0;i<word.length();i++) {
            int idx = word.charAt(i) - 'a';
            if(curr.children[idx] == null) {
                curr.children[idx] = new TrieNode();
            }
            curr = curr.children[idx];
        }
        curr.isEndOfWord = true;
    }

    public boolean search(String word) {
        TrieNode node = findNode(word);
        return node != null && node.isEndOfWord;
    }

    public String match(String word) {
        StringBuilder matched = new StringBuilder(word.length());
        TrieNode curr = root;
        for(int i=0;i<word.length();i++) {
            if(curr.isEndOfWord) {
                return matched.toString();
            }
            int idx = word.charAt(i) - 'a';
            if(curr.children[idx] == null) {
                break;
            }
            matched.append(word.charAt(i));
            curr = curr.children[idx];
        }
        return !curr.isEndOfWord ? "":matched.toString();
    }

    public TrieNode findNode(String word) {
        TrieNode curr = root;
        for(int i=0;i<word.length();i++) {
            int idx = word.charAt(i) - 'a';
            if(curr.children[idx] == null) {
                return null;
            }
            curr = curr.children[idx];
        }
        return curr;
    }

    public boolean startsWith(String prefix) {
        return findNode(prefix) != null;
    }
}
