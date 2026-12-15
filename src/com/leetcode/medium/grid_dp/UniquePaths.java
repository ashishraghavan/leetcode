package com.leetcode.medium.grid_dp;

//#62
//refer https://share.gemini.google/uEaHrcAqw9hp for intutive solution
public class UniquePaths {
    public static void main(String[] args) {
        int[][] inputs = new int[][]{
                {3, 7},
                {3, 2},
                {1, 1},
                {1, 10},
                {10, 1},
                {2, 2},
                {3, 3},
                {7, 3},
                {10, 10},
                {51, 9}
        };

        int[] expected = new int[]{
                28,
                3,
                1,
                1,
                1,
                2,
                6,
                28,
                48620,
                1916797311
        };

        String[] names = new String[]{
                "Standard Rectangular Grid (3,7)",
                "Small Asymmetric Grid (3,2)",
                "Minimum Boundary (1,1)",
                "Single Row Strip (1,10)",
                "Single Column Strip (10,1)",
                "Minimal Square (2,2)",
                "Small Square (3,3)",
                "Transposed Symmetry (7,3)",
                "Medium Square (10,10)",
                "Near 32-bit Int Limit (51,9)"
        };

        for (int i = 0; i < inputs.length; i++) {
            int m = inputs[i][0];
            int n = inputs[i][1];
            int actual = uniquePaths(m, n);
            if (actual == expected[i]) {
                System.out.println("Test " + (i + 1) + " [" + names[i] + "]: PASS");
            } else {
                System.out.println("Test " + (i + 1) + " [" + names[i] + "]: FAIL | Expected: " + expected[i] + ", Actual: " + actual);
            }
        }
    }

    //m=rows,n=columns
    public static int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        for(int i=0;i<m;i++) {
            dp[i][0] = 1;
        }
        for(int j=0;j<n;j++) {
            dp[0][j] = 1;
        }
        for(int i=1;i<m;i++) {
            for(int j=1;j<n;j++) {
                dp[i][j] = dp[i-1][j] + dp[i][j-1];
            }
        }
        return dp[m-1][n-1];
    }
}
