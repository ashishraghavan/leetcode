package com.leetcode.medium.grid_dp;

//#221
public class MaximalSquare {
    public static void main(String[] args) {
        int passed = 0;

//        passed += runTest(1,  "Standard LeetCode Case",  new char[][]{{'1', '0', '1', '0', '0'}, {'1', '0', '1', '1', '1'}, {'1', '1', '1', '1', '1'}, {'1', '0', '0', '1', '0'}}, 4);
//        passed += runTest(2,  "All Zeros",               new char[][]{{'0', '0', '0'}, {'0', '0', '0'}},                                                                             0);
//        passed += runTest(3,  "All Ones (3x3)",          new char[][]{{'1', '1', '1'}, {'1', '1', '1'}, {'1', '1', '1'}},                                                            9);
//        passed += runTest(4,  "Single Cell '1' (1x1)",   new char[][]{{'1'}},                                                                                                        1);
//        passed += runTest(5,  "Single Cell '0' (1x1)",   new char[][]{{'0'}},                                                                                                        0);
//        passed += runTest(6,  "Single Row (1xn)",        new char[][]{{'0', '1', '1', '1', '0', '1'}},                                                                               1);
//        passed += runTest(7,  "Single Column (mx1)",     new char[][]{{'0'}, {'1'}, {'1'}, {'1'}, {'0'}},                                                                            1);
        passed += runTest(8,  "Diagonal Bottleneck",     new char[][]{
                {'0', '1', '1'},
                {'1', '1', '1'},
                {'1', '1', '1'}},                                                            4);
//        passed += runTest(9,  "Hollow Ring",             new char[][]{{'1', '1', '1', '1'}, {'1', '0', '0', '1'}, {'1', '0', '0', '1'}, {'1', '1', '1', '1'}},                       1);
//        passed += runTest(10, "Early Global Max (3x3)",  new char[][]{{'1', '1', '1', '0', '0'}, {'1', '1', '1', '0', '0'}, {'1', '1', '1', '1', '1'}, {'0', '0', '1', '1', '0'}},   9);

        System.out.println("\nSummary: " + passed + "/10 tests passed.");
    }

    private static int runTest(int testNum, String name, char[][] matrix, int expected) {
        int actual = maximalSquare(matrix);
        if (actual == expected) {
            System.out.println("Test " + testNum + " (" + name + "): PASS");
            return 1;
        } else {
            System.out.println("Test " + testNum + " (" + name + "): FAIL | Expected: " + expected + " | Actual: " + actual);
            return 0;
        }
    }

    public static int maximalSquare(char[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] dp = new int[rows+1][cols+1];
        int max = Integer.MIN_VALUE;
        for(int i=1;i<=rows;i++) {
            for(int j=1;j<=cols;j++) {
                if(matrix[i-1][j-1] == '1') {
                    dp[i][j] = Math.min(Math.min(dp[i-1][j-1],dp[i-1][j]),dp[i][j-1]) + 1;
                }
                max = Math.max(max,dp[i][j]);
            }
        }
        return max * max;
    }
}
