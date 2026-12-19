package com.leetcode.medium.string_sequence_dp;

//#583
//refer https://share.gemini.google/awfvtKmwZCbO for correction to original implementation
public class DeleteOperationForTwoStrings {
    public static void main(String[] args) {
        int runOnlyTest = -1; // Change to 1..10 to run a single test case, or -1 to run ALL

        String[][] testCases = new String[][]{
                {"sea", "eat"},
                {"leetcode", "etco"},
                {"abcdef", "abcdef"},
                {"abc", "xyz"},
                {"a", "a"},
                {"a", "b"},
                {"abcde", "ace"},
                {"abcd", "dcba"},
                {"aabbcc", "abc"},
                {"park", "spake"}
        };

        int[] expected = new int[]{2, 4, 0, 6, 0, 2, 2, 6, 3, 3};

        String[] names = new String[]{
                "Standard Equal-Length Case",
                "Standard Asymmetric Case",
                "Identical Strings",
                "Completely Disjoint Strings",
                "Single-Character Match (1x1)",
                "Single-Character Mismatch (1x1)",
                "Non-Contiguous Subsequence",
                "Reversed Strings (Order Sensitivity)",
                "Repeated Characters / Frequency Trap",
                "Sparse / Greedy Trap"
        };

        int passed = 0;
        int executed = 0;

        for (int i = 0; i < testCases.length; i++) {
            int testNum = i + 1;
            if (runOnlyTest != -1 && testNum != runOnlyTest) {
                continue;
            }

            executed++;
            String word1 = testCases[i][0];
            String word2 = testCases[i][1];
            int actual = minDistance(word1, word2);

            if (actual == expected[i]) {
                System.out.println("Test " + testNum + " [" + names[i] + "]: PASS");
                passed++;
            } else {
                System.out.println("Test " + testNum + " [" + names[i] + "]: FAIL | Expected: " + expected[i] + ", Actual: " + actual);
            }
        }

        System.out.println("\nResult: " + passed + "/" + executed + " test case(s) passed.");
    }

    //add dummy row & column
    //set first row as 0,1,2....longStr.length()-1 because the problem asks to
    //word1 = leetcode, word2 = etco
    // find minimum delete steps required to make word1 -> word2. We consider first row & column as
    // empty strings corresponding to word1 & word2.
    // How many characters do we delete to make l->"" => 1 char. Similarly, to make le->"" we delete 2 char, lee -> "" 3 char...etc
    //set first column as 0,1,2....shortStr.length()-1. The same logic applies to first column.
    // How many characters do we delete to make e -> "" => 1 char. Similarly, to make et->"" we delete 2 char, etc->"" 3 char...etc
    public static int minDistance(String text1, String text2) {
        String shortStr = text1.length() <= text2.length() ? text1 : text2;
        String longStr = text2.length() >= text1.length() ? text2 : text1;
        int rows = shortStr.length();
        int cols = longStr.length();
        int[][] dp = new int[rows+1][cols+1];
        //set first row = 0,1,2....rows.length-1
        for(int i=0;i<=cols;i++) {
            dp[0][i] = i;
        }
        //set first column = 0,1,2...cols.length-1
        for(int j=0;j<=rows;j++) {
            dp[j][0] = j;
        }
        for(int i=1;i<=rows;i++) {
            for(int j=1;j<=cols;j++) {
                if(shortStr.charAt(i-1) == longStr.charAt(j-1)) {
                    dp[i][j] = dp[i-1][j-1];
                } else {
                    dp[i][j] = 1 + Math.min(dp[i-1][j],dp[i][j-1]);
                }
            }
        }
        return dp[rows][cols];
    }
}
