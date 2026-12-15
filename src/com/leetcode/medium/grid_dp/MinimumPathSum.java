package com.leetcode.medium.grid_dp;

//#64
public class MinimumPathSum {
    public static void main(String[] args) {
        int passed = 0;

        passed += runTest(1,  "Standard Square Grid",        new int[][]{{1, 3, 1}, {1, 5, 1}, {4, 2, 1}},                    7);
        passed += runTest(2,  "Wide Rectangular Grid",       new int[][]{{1, 2, 3}, {4, 5, 6}},                               12);
        passed += runTest(3,  "Single Cell (1x1)",           new int[][]{{5}},                                                5);
        passed += runTest(4,  "Single Row (1xn)",            new int[][]{{1, 2, 3, 4, 5}},                                    15);
        passed += runTest(5,  "Single Column (mx1)",         new int[][]{{2}, {4}, {6}, {8}},                                 20);
        passed += runTest(6,  "All-Zero Grid",               new int[][]{{0, 0, 0}, {0, 0, 0}},                               0);
        passed += runTest(7,  "Greedy Trap",                 new int[][]{{1, 2, 100}, {10, 100, 1}, {1, 1, 1}},               14);
        passed += runTest(8,  "Tall Zig-Zag Grid",           new int[][]{{1, 9, 9}, {1, 1, 9}, {9, 1, 1}, {9, 9, 1}},         6);
        passed += runTest(9,  "Zero-Cost Corridor",          new int[][]{{50, 0, 0}, {100, 100, 0}, {100, 100, 50}},          100);
        passed += runTest(10, "Max Values & Tied Paths",     new int[][]{{200, 200, 200}, {200, 1, 200}, {200, 200, 200}},    801);

        System.out.println("\nSummary: " + passed + "/10 tests passed.");
    }

    private static int runTest(int testNum, String name, int[][] grid, int expected) {
        int actual = minPathSum(grid);
        if (actual == expected) {
            System.out.println("Test " + testNum + " (" + name + "): PASS");
            return 1;
        } else {
            System.out.println("Test " + testNum + " (" + name + "): FAIL | Expected: " + expected + " | Actual: " + actual);
            return 0;
        }
    }

    ////Method uses two extra loops to populate row 0 and column 0.
    public static int minPathSum(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] dp = new int[rows][cols];
        dp[0][0] = grid[0][0];
        for(int i=1;i<rows;i++) {
            dp[i][0] = grid[i][0] + dp[i-1][0];
        }
        for(int j=1;j<cols;j++) {
            dp[0][j] = grid[0][j] + dp[0][j-1];
        }
        for(int i=1;i<rows;i++) {
            for(int j=1;j<cols;j++) {
                dp[i][j] = Math.min(dp[i-1][j],dp[i][j-1]) + grid[i][j];
            }
        }
        return dp[rows-1][cols-1];
    }
}
