package com.leetcode.medium.string_sequence_dp;

//#1312
//refer https://share.gemini.google/H6DRBZDt7w1q for correction to original attempt & intuitive explanation
public class MinInsertionsToMakeStringPalindrome {
    public static void main(String[] args) {
        int runOnlyTest = -1; // Change to 1..10 to run a specific test case, or -1 to run ALL

        String[] testCases = new String[]{
                "zzazz",
                "mbadm",
                "leetcode",
                "a",
                "ab",
                "aa",
                "aaaaa",
                "abcdef",
                "abca",
                "xaybzba"
        };

        int[] expected = new int[]{0, 2, 5, 0, 1, 0, 0, 5, 1, 2};

        String[] names = new String[]{
                "Already Palindrome (Odd Length)",
                "Standard Case (Matching Ends)",
                "Standard Asymmetric Case",
                "Single Character (N = 1)",
                "Two Distinct Characters (N = 2)",
                "Two Identical Characters (N = 2)",
                "All Identical Characters",
                "All Distinct Characters",
                "Outer Match / Inner Mismatch",
                "Nested Palindrome with Outliers"
        };

        int passed = 0;
        int executed = 0;

        for (int i = 0; i < testCases.length; i++) {
            int testNum = i + 1;
            if (runOnlyTest != -1 && testNum != runOnlyTest) {
                continue;
            }

            executed++;
            String s = testCases[i];
            int actual = minInsertions(s);

            if (actual == expected[i]) {
                System.out.println("Test " + testNum + " [" + names[i] + "]: PASS");
                passed++;
            } else {
                System.out.println("Test " + testNum + " [" + names[i] + "]: FAIL | Input: \"" + s
                        + "\" | Expected: " + expected[i] + ", Actual: " + actual);
            }
        }

        System.out.println("\nResult: " + passed + "/" + executed + " test case(s) passed.");
    }


    public static int minInsertions(String s) {
        int n = s.length();
        int[][] dp = new int[n+1][n+1];
        for(int i = 1; i <= n; i++) {
            for(int j=1;j <= n;j++) {
                if(s.charAt(i-1) == s.charAt(n-j)) {
                    dp[i][j] = 1 + dp[i-1][j-1];
                } else {
                    dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }
        return s.length() - dp[n][n];
    }
}
