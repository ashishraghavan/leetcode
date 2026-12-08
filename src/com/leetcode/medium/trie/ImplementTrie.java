package com.leetcode.medium.trie;

//#208
public class ImplementTrie {
    public static void main(String[] args) {
        Trie t1 = new Trie();
        t1.insert("apple");
        check(1, "search(apple)", t1.search("apple"), true);
        check(1, "search(app) before insert", t1.search("app"), false);
        check(1, "startsWith(app)", t1.startsWith("app"), true);
        t1.insert("app");
        check(1, "search(app) after insert", t1.search("app"), true);

        // Test 2: Valid Prefix, Not a Word
//        Trie t2 = new Trie();
//        t2.insert("cat");
//        check(2, "search(ca)", t2.search("ca"), false);
//        check(2, "startsWith(ca)", t2.startsWith("ca"), true);
//        check(2, "search(cat)", t2.search("cat"), true);
//
//        // Test 3: Diverging & Extending Paths
//        Trie t3 = new Trie();
//        t3.insert("dog");
//        check(3, "search(door)", t3.search("door"), false);
//        check(3, "startsWith(do)", t3.startsWith("do"), true);
//        check(3, "startsWith(doggy)", t3.startsWith("doggy"), false);
//
//        // Test 4: Empty Trie Lookup
//        Trie t4 = new Trie();
//        check(4, "search(missing)", t4.search("missing"), false);
//        check(4, "startsWith(miss)", t4.startsWith("miss"), false);
//
//        // Test 5: Single-Character Strings
//        Trie t5 = new Trie();
//        t5.insert("a");
//        check(5, "search(a)", t5.search("a"), true);
//        check(5, "startsWith(a)", t5.startsWith("a"), true);
//        check(5, "search(b)", t5.search("b"), false);
//        check(5, "startsWith(b)", t5.startsWith("b"), false);
//
//        // Test 6: Branching Shared Prefix Tree
//        Trie t6 = new Trie();
//        t6.insert("car");
//        t6.insert("card");
//        t6.insert("care");
//        t6.insert("careful");
//        check(6, "search(car)", t6.search("car"), true);
//        check(6, "search(care)", t6.search("care"), true);
//        check(6, "startsWith(caref)", t6.startsWith("caref"), true);
//
//        // Test 7: Duplicate Word Insertion
//        Trie t7 = new Trie();
//        t7.insert("hello");
//        t7.insert("hello");
//        check(7, "search(hello)", t7.search("hello"), true);
//        check(7, "startsWith(hell)", t7.startsWith("hell"), true);
//
//        // Test 8: Alphabet End Boundary ('z')
//        Trie t8 = new Trie();
//        t8.insert("z");
//        t8.insert("za");
//        t8.insert("zab");
//        check(8, "search(z)", t8.search("z"), true);
//        check(8, "startsWith(zab)", t8.startsWith("zab"), true);
//
//        // Test 9: Disjoint Subtrees
//        Trie t9 = new Trie();
//        t9.insert("ab");
//        t9.insert("bc");
//        check(9, "search(ac)", t9.search("ac"), false);
//        check(9, "startsWith(ab)", t9.startsWith("ab"), true);
//        check(9, "startsWith(bc)", t9.startsWith("bc"), true);
//
//        // Test 10: Nested Chain of Prefixes
//        Trie t10 = new Trie();
//        t10.insert("pre");
//        t10.insert("prefix");
//        t10.insert("prefixtree");
//        check(10, "search(pre)", t10.search("pre"), true);
//        check(10, "search(prefix)", t10.search("prefix"), true);
//        check(10, "search(prefixtree)", t10.search("prefixtree"), true);
//        check(10, "search(pref)", t10.search("pref"), false);
    }

    private static void check(int testNum, String name, boolean actual, boolean expected) {
        if (actual == expected) {
            System.out.println("Test " + testNum + " (" + name + "): PASS");
        } else {
            System.out.println("Test " + testNum + " (" + name + "): FAIL - expected " + expected + ", got " + actual);
        }
    }
}
