package com.leetcode.medium.grid_dp;

public class UniquePaths_II {
    public static void main(String[] args) {
        int[][][] testCases = new int[][][]{
                {{0, 0, 0}, {0, 1, 0}, {0, 0, 0}},
                {{0, 1}, {0, 0}},
                {{1, 0, 0}, {0, 0, 0}, {0, 0, 0}},
                {{0, 0, 0}, {0, 0, 0}, {0, 0, 1}},
                {{0}},
                {{1}},
                {{0, 1, 0}, {0, 0, 0}, {1, 0, 0}},
                {{0, 0, 1, 0}},
                {{0, 0, 1}, {0, 1, 0}, {1, 0, 0}},
                {{0, 0, 0, 0, 0}, {0, 1, 0, 0, 0}, {0, 0, 0, 1, 0}, {0, 0, 0, 0, 0}}
        };

        int[] expected = new int[]{2, 1, 0, 0, 1, 0, 2, 0, 0, 7};

        String[] testNames = new String[]{
                "Standard Center Obstacle (3x3)",
                "Small Grid with Top Obstacle (2x2)",
                "Blocked Start Cell",
                "Blocked Destination Cell",
                "Single Cell Open (1x1)",
                "Single Cell Blocked (1x1)",
                "First Row & Col Domino Block",
                "Single Row Strip with Obstacle (1x4)",
                "Complete Diagonal Barrier (3x3)",
                "Asymmetric Grid with Multiple Obstacles (4x5)"
        };

        int passed = 0;
        for (int i = 0; i < testCases.length; i++) {
            int actual = uniquePathsWithObstacles(testCases[i]);
            if (actual == expected[i]) {
                System.out.println("Test " + (i + 1) + " [" + testNames[i] + "]: PASS");
                passed++;
            } else {
                System.out.println("Test " + (i + 1) + " [" + testNames[i] + "]: FAIL | Expected: " + expected[i] + ", Actual: " + actual);
            }
        }

        System.out.println("\nResult: " + passed + "/" + testCases.length + " test cases passed.");
    }

    public static int uniquePathsWithObstacles(int[][] og) {
        int rows = og.length;
        int cols = og[0].length;
        int[][] dp = new int[rows][cols];
        for(int i=0;i<rows;i++) {
            if(og[i][0] == 1)break;
            dp[i][0] = 1;
        }
        for(int j=0;j<cols;j++) {
            if(og[0][j] == 1)break;
            dp[0][j] = 1;
        }
        for(int i=1;i<rows;i++) {
            for(int j=1;j<cols;j++) {
                if(og[i][j] == 1) {
                    dp[i][j] = 0;
                } else {
                    dp[i][j] = dp[i-1][j] + dp[i][j-1];
                }
            }
        }
        return dp[rows-1][cols-1];
    }
}
