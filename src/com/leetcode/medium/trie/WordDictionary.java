package com.leetcode.medium.trie;

//#211
public class WordDictionary {
    public TrieNode root;
    public static void main(String[] args) {
        // Test 1: Standard Exact & Wildcard Search
        WordDictionary d1 = new WordDictionary();
        d1.addWord("bad");
        d1.addWord("dad");
        d1.addWord("mad");
//        check(1, "search(pad)", d1.search("pad"), false);
//        check(1, "search(bad)", d1.search("bad"), true);
//        check(1, "search(.ad)", d1.search(".ad"), true);
//        check(1, "search(b..)", d1.search("b.."), true);

        // Test 2: Multi-Hop Wildcard Branching
        WordDictionary d2 = new WordDictionary();
        d2.addWord("bad");
        d2.addWord("baad");
        d2.addWord("bode");
        //check(2, "search(b..d)", d2.search("b..d"), true);
        check(2, "search(b.d.)", d2.search("b.d."), false);

//        // Test 3: Prefix vs. Full Word
//        WordDictionary d3 = new WordDictionary();
//        d3.addWord("apple");
//        check(3, "search(app)", d3.search("app"), false);
//        check(3, "search(a.p)", d3.search("a.p"), false);
//        check(3, "search(apple)", d3.search("apple"), true);
//        check(3, "search(a....)", d3.search("a...."), true);
//
//        // Test 4: Empty WordDictionary Lookup
//        WordDictionary wordDictionary = new WordDictionary();
//        check(4, "search(a) on empty", wordDictionary.search("a"), false);
//        check(4, "search(.) on empty", wordDictionary.search("."), false);
//        check(4, "search(..) on empty", wordDictionary.search(".."), false);
//
//        // Test 5: Length Mismatch
//        WordDictionary d5 = new WordDictionary();
//        d5.addWord("car");
//        check(5, "search(ca)", d5.search("ca"), false);
//        check(5, "search(carr)", d5.search("carr"), false);
//        check(5, "search(c.r.)", d5.search("c.r."), false);
//
//        // Test 6: Single-Character & Alphabet Boundaries
//        WordDictionary d6 = new WordDictionary();
//        d6.addWord("a");
//        d6.addWord("z");
//        check(6, "search(.)", d6.search("."), true);
//        check(6, "search(a)", d6.search("a"), true);
//        check(6, "search(b)", d6.search("b"), false);
//
//        // Test 7: Partial Branch Success vs. Full Backtrack Failure
//        WordDictionary d7 = new WordDictionary();
//        d7.addWord("cat");
//        d7.addWord("cut");
//        check(7, "search(c.t)", d7.search("c.t"), true);
//        check(7, "search(c.x)", d7.search("c.x"), false);
//
//        // Test 8: All-Wildcard Query
//        WordDictionary d8 = new WordDictionary();
//        d8.addWord("ab");
//        d8.addWord("cd");
//        check(8, "search(..)", d8.search(".."), true);
//
//        // Test 9: Duplicate addWord Calls
//        WordDictionary d9 = new WordDictionary();
//        d9.addWord("hello");
//        d9.addWord("hello");
//        check(9, "search(h.llo)", d9.search("h.llo"), true);
//        check(9, "search(hell.)", d9.search("hell."), true);
//
//        // Test 10: Multiple Valid Paths
//        WordDictionary d10 = new WordDictionary();
//        d10.addWord("xyz");
//        d10.addWord("xzz");
//        check(10, "search(x.z)", d10.search("x.z"), true);
//        check(10, "search(.yz)", d10.search(".yz"), true);
//        check(10, "search(..z)", d10.search("..z"), true);
    }

    private static void check(int testNum, String label, boolean actual, boolean expected) {
        if (actual == expected) {
            System.out.println("Test " + testNum + " [" + label + "]: PASS");
        } else {
            System.out.println("Test " + testNum + " [" + label + "]: FAIL (expected " + expected + ", got " + actual + ")");
        }
    }

    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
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
        return wildCardSearch(0,word,root);
    }

    //insert = bad,baad,bode
    //baad :: [1]->[0]->[0]->[3]
    //search = bad,b..d,b.d.
    //b..d = any [26]children of b has a d? for each child of b check if it leads to d i.e. for each of the 26 children of b, does
    //any child lead to d?
    public boolean wildCardSearch(int idx,String word,TrieNode curr) {
        if(curr == null)return false;
        if(idx == word.length())return curr.isEndOfWord;
        char ch = word.charAt(idx);
        if(ch == '.') {
            for(int i=0;i<26;i++) {
                if(curr.children[i] != null && wildCardSearch(idx+1,word,curr.children[i])) {
                    return true;
                }
            }
            return false;
        } else {
            int childIndex = word.charAt(idx) - 'a';
            return wildCardSearch(idx+1,word,curr.children[childIndex]);
        }
    }
}
