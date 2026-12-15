package com.leetcode.medium.grid_dp;

import java.util.ArrayList;
import java.util.List;

//#120
//refer https://share.gemini.google/7Joln0whXsrD for explanation & intuitive solution
public class Triangle {
    public static void main(String[] args) {
        int passed = 0;

        passed += runTest(1,  "Standard LeetCode Example 1", new int[][]{
                {2},
                {3, 4},
                {6, 5, 7},
                {4, 1, 8, 3}
        },                                                11);
//        passed += runTest(2,  "Single Row Negative (N = 1)", new int[][]{{-10}},                                                                              -10);
//        passed += runTest(3,  "Greedy Trap",                 new int[][]{{-1}, {2, 3}, {1, -1, -3}},                                                          -1);
//        passed += runTest(4,  "Pure Left-Edge Path",         new int[][]{{1}, {2, 100}, {3, 100, 100}, {4, 100, 100, 100}},                                   10);
//        passed += runTest(5,  "Pure Right-Edge Path",        new int[][]{{1}, {100, 2}, {100, 100, 3}, {100, 100, 100, 4}},                                   10);
//        passed += runTest(6,  "All Zeros",                   new int[][]{{0}, {0, 0}, {0, 0, 0}, {0, 0, 0, 0}},                                               0);
//        passed += runTest(7,  "All Negative Values",         new int[][]{{-1}, {-2, -3}, {-4, -5, -6}, {-7, -8, -9, -10}},                                    -20);
//        passed += runTest(8,  "Zig-Zag Interior Path",       new int[][]{{1}, {10, 2}, {10, 1, 10}, {10, 10, 1, 10}, {10, 10, 1, 10, 10}},                    6);
//        passed += runTest(9,  "Constraint Extremes",         new int[][]{{10000}, {-10000, 10000}, {10000, -10000, 10000}, {-10000, 10000, -10000, 10000}},   -20000);
//        passed += runTest(10, "Two-Row Tied Paths (N = 2)",  new int[][]{{5}, {3, 3}},                                                                        8);

        System.out.println("\nSummary: " + passed + "/10 tests passed.");
    }

    private static int runTest(int testNum, String name, int[][] arr, int expected) {
        List<List<Integer>> triangle = new ArrayList<>();
        for (int[] row : arr) {
            List<Integer> listRow = new ArrayList<>();
            for (int val : row) {
                listRow.add(val);
            }
            triangle.add(listRow);
        }

        int actual = minimumTotalOptimized(triangle);
        if (actual == expected) {
            System.out.println("Test " + testNum + " (" + name + "): PASS");
            return 1;
        } else {
            System.out.println("Test " + testNum + " (" + name + "): FAIL | Expected: " + expected + " | Actual: " + actual);
            return 0;
        }
    }

    //     2
    //    3 4
    //   6 5 7
    //  4 1 8 3
    //sol #1: use priority queue for each sub list i.e. for [[2],[3,4],[6,5,7],[4,1,8,3]], use 4 priority queues
    //pq1 = [2], pq2 = [3], pq3 = [5], pq4 = [1]
    //return ans = pq1.pop() + p2.pop() + pq3.pop() + pq4.pop();

    //for each row starting from 1, dp[i][j] = min(dp[i-1][j-1],dp[i][j]) + triangle.get(i).get(j);
    //for each element, the best possible result including it can be either the element one row above & same column OR the element one row
    //above & column-1. ex. dp[2][1] = min(dp[1][0],dp[1][1]) + triangle.get(2).get(1)
    public static int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[][] dp = new int[triangle.size()][];
        dp[0] = new int[triangle.get(0).size()];
        dp[0][0] = triangle.get(0).get(0);
        int minValue = Integer.MAX_VALUE;
        int ans = minValue;
        for(int i=1;i<triangle.size();i++) {
            int cols = triangle.get(i).size();
            dp[i] = new int[cols];
            for(int j=0;j<cols;j++) {
                int top_left = j > 0 ? dp[i-1][j-1] : minValue;
                int top = i == j ? minValue : dp[i-1][j];
                dp[i][j] = Math.min(top_left,top) + triangle.get(i).get(j);
            }
        }
        for(int i=0;i<dp[n-1].length;i++) {
            ans = Math.min(ans,dp[n-1][i]);
        }
        return ans;
    }

    // Bottom-up O(N) space example
    public static int minimumTotalOptimized(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[] dp = new int[n + 1]; // extra 0s at the bottom handle the base case

        for (int i = n - 1; i >= 0; i--) {
            for (int j = 0; j <= i; j++) {
                dp[j] = Math.min(dp[j], dp[j + 1]) + triangle.get(i).get(j);
            }
        }
        return dp[0];
    }
}
