package com.leetcode.medium.string_sequence_dp;

//#1143
//refer https://share.gemini.google/ngpGZ7xfWsZS to understand the intuition & reasoning behind using 2D DP
//refer HOW_TO_SPOT_DP.md to better understand spotting DP problems
public class LongestCommonSubsequence {
    public static void main(String[] args) {
        String[][] testCases = new String[][]{
                {"ace", "abcde"},
                {"abcde", "ace"},
                {"abc", "abc"},
                {"abc", "def"},
                {"z", "z"},
                {"a", "b"},
                {"aa", "a"},
                {"abac", "cab"},
                {"abcbdab", "bdcaba"},
                {"oxcpqrsvwf", "shmtulqrypy"}
        };

        int[] expected = new int[]{3, 3, 3, 0, 1, 0, 1, 2, 4, 2};

        String[] names = new String[]{
                "Standard Asymmetric (len1 < len2)",
                "Reversed Asymmetric (len1 > len2)",
                "Identical Strings",
                "Completely Disjoint Characters",
                "Single Character Match (1x1)",
                "Single Character Mismatch (1x1)",
                "Double-Counting Duplicate Trap",
                "Greedy Early-Match Trap",
                "Multi-Branch Tie-Breaker",
                "Sparse Interior Match Trap"
        };

        int passed = 0;
        for (int i = 0; i < testCases.length; i++) {
            String text1 = testCases[i][0];
            String text2 = testCases[i][1];
            int actual = longestCommonSubsequence(text1, text2);

            if (actual == expected[i]) {
                System.out.println("Test " + (i + 1) + " [" + names[i] + "]: PASS");
                passed++;
            } else {
                System.out.println("Test " + (i + 1) + " [" + names[i] + "]: FAIL | Expected: " + expected[i] + ", Actual: " + actual);
            }
        }

        System.out.println("\nResult: " + passed + "/" + testCases.length + " test cases passed.");
    }

    //how to equate min => i & max => j !??
    //will fail if text1="ace", text2="abcde"!!
    public static int longestCommonSubsequence(String text1, String text2) {
        String shortStr = text1.length() <= text2.length() ? text1 : text2;
        String longStr = text2.length() >= text1.length() ? text2 : text1;
        int[][] dp = new int[shortStr.length()+1][longStr.length()+1];
        for(int i=1;i<=shortStr.length();i++) {
            for(int j=1;j<=longStr.length();j++) {
                if(shortStr.charAt(i-1) == longStr.charAt(j-1)) {
                    dp[i][j] = 1 + dp[i-1][j-1];
                } else {
                    dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }
        return dp[shortStr.length()][longStr.length()];
    }
}
