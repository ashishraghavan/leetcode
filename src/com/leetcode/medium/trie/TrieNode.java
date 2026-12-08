package com.leetcode.medium.trie;

public class TrieNode {
    public TrieNode[] children;
    public boolean isEndOfWord;

    public TrieNode() {
        this.children = new TrieNode[26];
        isEndOfWord = false;
    }
}
