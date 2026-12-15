package com.leetcode.medium.grid_dp;

//#931
public class MinimumFallingPathSum {
    public static void main(String[] args) {
        int[][][] testCases = new int[][][]{
                {{2, 1, 3}, {6, 5, 4}, {7, 8, 9}},
                {{-19, 57}, {-40, -5}},
                {{-48}},
                {{0, 0, 0}, {0, 0, 0}, {0, 0, 0}},
                {{1, 2, 10}, {100, 100, 1}, {100, 100, 1}},
                {{100, 100, 30, 1}, {-100, 30, 40, 1}, {100, 30, 40, 1}, {100, 30, 40, 1}},
                {{10, 1, 10, 10}, {10, 10, 1, 10}, {10, 1, 10, 10}, {1, 10, 10, 10}},
                {{-1, -2, -3}, {-4, -5, -6}, {-7, -8, -9}},
                {{100, -100, 100}, {-100, 100, -100}, {100, -100, 100}},
                {{5, 5, 5}, {5, 5, 5}, {5, 5, 5}}
        };

        int[] expected = new int[]{13, -59, -48, 0, 4, 4, 4, -18, -300, 15};

        String[] testNames = new String[]{
                "Standard 3x3 Case",
                "Negative Values (2x2)",
                "Single Cell (1x1)",
                "All Zeros (3x3)",
                "Greedy Top-Row Trap",
                "Right-Edge Boundary (No Wrap)",
                "Diagonal Zig-Zag (1D DP Overwrite Trap)",
                "All Negative Matrix (3x3)",
                "Constraint Extremes (-100 & 100)",
                "Uniform Non-Zero / Tied Paths"
        };

        int passed = 0;
        for (int i = 0; i < testCases.length; i++) {
            int actual = minFallingPathSum(testCases[i]);
            if (actual == expected[i]) {
                System.out.println("Test " + (i + 1) + " [" + testNames[i] + "]: PASS");
                passed++;
            } else {
                System.out.println("Test " + (i + 1) + " [" + testNames[i] + "]: FAIL | Expected: " + expected[i] + ", Actual: " + actual);
            }
        }

        System.out.println("\nResult: " + passed + "/" + testCases.length + " test cases passed.");
    }

    //2,1,3
    //6,5,4
    //7,8,9
    //int[][] dp = new int[matrix.length][matrix[0].length];
    //copy first row of matrix to dp
    // dp[1][0] = min(dp[0][0],dp[0][1]) + matrix[1][0] = 7
    // dp[1][1] = min(dp[0][0],dp[0][1],dp[0][2]) + matrix[1][1] = 6
    // dp[1][2] = min(dp[0][2],dp[0][1]) + matrix[1][2] = 5
    //2,1,3
    //7,6,5
    //?,?,?
    // dp[2][0] = min(dp[1][0],dp[1][1]) + matrix[2][0] = min(7,6) + 7 = 13
    // dp[2][1] = min(dp[1][0],dp[1][1],dp[1][2]) + matrix[2][1] = min(7,6,5) + 8 = 13
    // dp[2][2] = min(dp[1][1],dp[1][2]) + matrix[2][2] = min(6,5) + 9 = 14
    //2,1,3
    //7,6,5
    //13,13,14
    //return minimum of last row as answer
    //dp[1][1],dp[2][1],dp[]
    public static int minFallingPathSum(int[][] matrix) {
        int[][] dp = new int[matrix.length][matrix[0].length];
        int minVal = Integer.MAX_VALUE;
        int rows = matrix.length;
        int cols = matrix[0].length;
        System.arraycopy(matrix[0], 0, dp[0], 0, matrix.length);
        for(int i=1;i<rows;i++) {
            for(int j=0;j<cols;j++) {
                int first = j > 0 ? dp[i-1][j-1] : minVal;
                int second = dp[i-1][j];
                int third = j+1 < cols ? dp[i-1][j+1] : minVal;
                dp[i][j] = Math.min(Math.min(first,second),third) + matrix[i][j];
            }
        }
        int ans = Integer.MAX_VALUE;
        for(int j=0;j<cols;j++) {
            ans = Math.min(ans,dp[cols-1][j]);
        }
        return ans;
    }
}
