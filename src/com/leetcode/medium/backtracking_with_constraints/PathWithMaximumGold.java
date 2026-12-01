package com.leetcode.medium.backtracking_with_constraints;

//#1219
////THIS PROBLEM IS NOT PART OF LEETCODE PROBLEMS TO SOLVE!!!
public class PathWithMaximumGold {
    public static void main(String[] args) {
//        int[][] grid = new int[][]{
//                {1, 0, 7},
//                {2, 0, 6},
//                {3, 4, 5},
//                {0, 3, 0},
//                {9, 0, 20}};
        int[][] grid = new int[][]{{0, 6, 0}, {5, 8, 7}, {0, 9, 0}};
        System.out.println(getMaximumGold(grid));
    }

    public static int getMaximumGold(int[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        int max = 0;
        for(int i=0;i<row;i++) {
            for(int j=0;j<col;j++) {
                if(grid[i][j] > 0) {
                    max = Math.max(max,backTrack(i,j,0,grid));
                }
            }
        }
        return max;
    }

    public static int backTrack(int r,int c,int sum,int[][] grid) {
        if(r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || grid[r][c] == 0) {
            return sum;
        }
        sum += grid[r][c];
        int temp = grid[r][c];
        grid[r][c] = 0;
        int right = backTrack(r+1,c,sum,grid);
        int left = backTrack(r-1,c,sum,grid);
        int top = backTrack(r,c+1,sum,grid);
        int bottom = backTrack(r,c-1,sum,grid);
        grid[r][c] = temp;
        return Math.max(Math.max(left,right), Math.max(top,bottom));
    }
}
