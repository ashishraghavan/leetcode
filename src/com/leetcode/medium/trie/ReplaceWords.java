package com.leetcode.medium.trie;

import java.util.*;

//#648
public class ReplaceWords {
    public static void main(String[] args) {
        // Leave empty to run ALL test cases (1..10), or specify subset e.g. 3, 8
        runTests(1);
    }


    private static void runTests(int... selectedTests) {
        java.util.Set<Integer> filter = new java.util.HashSet<>();
        for (int num : selectedTests) {
            filter.add(num);
        }
        boolean runAll = filter.isEmpty();

        record TestCase(int num, String name, List<String> dict, String sentence, String expected) {}

        List<TestCase> cases = Arrays.asList(
                new TestCase(1, "Standard Case", new ArrayList<>(Arrays.asList("cat", "bat", "rat")),
                        "the cattle was rattled by the battery", "the cat was rat by the bat"),
                new TestCase(2, "Single-Character Roots", new ArrayList<>(Arrays.asList("a", "b", "c")),
                        "aadsfasf absbs bbab cadsfafs", "a a b c"),
                new TestCase(3, "Shortest Root Priority", new ArrayList<>(Arrays.asList("a", "aa", "aaa")),
                        "aabb", "a"),
                new TestCase(4, "Nested Roots", new ArrayList<>(Arrays.asList("ca", "cat")),
                        "caterer", "ca"),
                new TestCase(5, "Exact Word Equals Root", new ArrayList<>(Arrays.asList("bat", "ball")),
                        "bat ball", "bat ball"),
                new TestCase(6, "No Matching Roots", new ArrayList<>(Arrays.asList("xyz", "pqr")),
                        "abc def ghi", "abc def ghi"),
                new TestCase(7, "Word Shorter Than Root", new ArrayList<>(Arrays.asList("cat", "dog")),
                        "c", "c"),
                new TestCase(8, "Mid-Word Root Match Only", new ArrayList<>(Arrays.asList("cd", "ef")),
                        "abcdef", "abcdef"),
                new TestCase(9, "Alphabet End Boundary ('z')", new ArrayList<>(Arrays.asList("z")),
                        "zebra", "z"),
                new TestCase(10, "Partial Prefix Near-Miss", new ArrayList<>(Arrays.asList("pre", "pro", "anti")),
                        "prefix", "pre")
        );

        for (TestCase tc : cases) {
            if (!runAll && !filter.contains(tc.num())) {
                continue;
            }
            String actual = replaceWords(tc.dict(), tc.sentence());
            if (tc.expected().equals(actual)) {
                System.out.println("Test " + tc.num() + " (" + tc.name() + "): PASS");
            } else {
                System.out.println("Test " + tc.num() + " (" + tc.name() + "): FAIL | Expected: \"" + tc.expected() + "\" | Actual: \"" + actual + "\"");
            }
        }
    }

    //put each word in dictionary into trie
    //for each word in sentence, search trie for word & return string that matches at least one character and maximum of entire word.
    // If trie returns entire
    //update trie.search(String word) method to return the matched string i.e. if word = "cattle", return the closest match to word
    public static String replaceWords(List<String> dictionary, String sentence) {
        Trie trie = new Trie();
        for(String dicWord : dictionary) {
            trie.insert(dicWord);
        }
        String[] sentSplit = sentence.split("\\s");
        StringBuilder sb = new StringBuilder();
        for(String word : sentSplit) {
            if(!sb.isEmpty())sb.append(" ");
            String matched = trie.match(word);
            if(matched.isEmpty()) {
                sb.append(word);
            } else {
                sb.append(matched);
            }
        }
        return sb.toString();
    }
}
