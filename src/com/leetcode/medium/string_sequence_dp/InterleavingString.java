package com.leetcode.medium.string_sequence_dp;

//#97
//refer https://share.gemini.google/coEVKt7aVHd0 for intuitive explanation!!!!
public class InterleavingString {
    public static void main(String[] args) {
        int runOnlyTest = -1; // Change to 1..10 to run a specific test case, or -1 to run ALL

        String[][] testCases = new String[][]{
                {"aabcc", "dbbca", "aadbbcbcac"},
                {"aabcc", "dbbca", "aadbbbaccc"},
                {"", "", ""},
                {"a", "b", "a"},
                {"", "abc", "abc"},
                {"abc", "", "axc"},
                {"aa", "ab", "aaba"},
                {"ab", "cd", "badc"},
                {"abcdef", "xy", "abxcdyef"},
                {"aaaaaaaaab", "aaaaaaaaac", "aaaaaaaaaaaaaaaaaaab"}
        };

        boolean[] expected = new boolean[]{
                true, false, true, false, true, false, true, false, true, false
        };

        String[] names = new String[]{
                "Standard Valid Interleaving",
                "Standard Invalid Interleaving",
                "All Empty Strings",
                "Length Mismatch",
                "Empty s1 (Row 0 Base Case)",
                "Empty s2 with Mid-Mismatch (Col 0 Trap)",
                "Greedy / Two-Pointer Trap",
                "Anagram / Order-Violation Trap",
                "Asymmetric Lengths (m >> n)",
                "Heavy Duplicate Branching (TLE Trap)"
        };

        int passed = 0;
        int executed = 0;

        for (int i = 0; i < testCases.length; i++) {
            int testNum = i + 1;
            if (runOnlyTest != -1 && testNum != runOnlyTest) {
                continue;
            }

            executed++;
            String s1 = testCases[i][0];
            String s2 = testCases[i][1];
            String s3 = testCases[i][2];
            boolean actual = isInterleave(s1, s2, s3);

            if (actual == expected[i]) {
                System.out.println("Test " + testNum + " [" + names[i] + "]: PASS");
                passed++;
            } else {
                System.out.println("Test " + testNum + " [" + names[i] + "]: FAIL | Expected: "
                        + expected[i] + ", Actual: " + actual);
            }
        }

        System.out.println("\nResult: " + passed + "/" + executed + " test case(s) passed.");
    }

    //{"abcdef", "xy", "abxcdyef"}
    //s1 = "abcdef", s2 = "xy", s3 = "abxcdyef"
    public static boolean isInterleave(String s1, String s2, String s3) {
        if(s1.length() + s2.length() != s3.length())return false;
        if(s1.isEmpty() || s2.isEmpty()) {
            return s1.isEmpty() ? s2.equals(s3) : s1.equals(s3);
        }
        //bind s1 to rows
        int rows = s1.length();
        //bind s2 to cols
        int cols = s2.length();
        //first dimension is rows, second is cols
        boolean[][] dp = new boolean[rows+1][cols+1];
        //Why set dp[0][0]=true? "Can 0 characters of s1 ("") and 0 characters of s2 ("") interleave to form 0 characters of s3 ("")?"
        dp[0][0] = true;
        //populate dummy first column
        for(int i=1;i<=rows;i++) {
            dp[i][0] = dp[i-1][0] && s1.charAt(i-1) == s3.charAt(i-1);
        }
        //populate dummy first row
        for(int j=1;j<=cols;j++) {
            dp[0][j] = dp[0][j-1] && s2.charAt(j-1) == s3.charAt(j-1);
        }
        //populate dp
        for(int i=1;i<=rows;i++) {
            for(int j=1;j<=cols;j++) {
                char targetCh = s3.charAt(i+j-1);
                boolean fromS1 = dp[i-1][j] && s1.charAt(i-1) == targetCh;
                boolean fromS2 = dp[i][j-1] && s2.charAt(j-1) == targetCh;
                dp[i][j] = fromS1 || fromS2;
            }
        }
        return dp[rows][cols];
    }
}
