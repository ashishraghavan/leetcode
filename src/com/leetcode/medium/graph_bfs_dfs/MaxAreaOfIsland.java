package com.leetcode.medium.graph_bfs_dfs;

//#695
//refer https://share.gemini.google/dplmdTFVPuRL for bfs explanation!!!
public class MaxAreaOfIsland {
    public static void main(String[] args) {
        //new int[][]{{1, 1, 0, 1, 0}, {1, 1, 0, 0, 0}, {0, 0, 1, 1, 0}, {1, 1, 1, 1, 1}}; -> 7
        //new int[][]{{0, 0, 0, 0}, {0, 0, 0, 0}}; -> 0
        //new int[][]{{1, 1, 1}, {1, 1, 1}, {1, 1, 1}} -> 9
        //new int[][]{{1}} -> 1
        //new int[][]{{0}} -> 0
        //new int[][]{{1, 1, 1, 1, 1}, {1, 0, 0, 0, 1}, {1, 0, 1, 0, 1}, {1, 0, 0, 0, 1}, {1, 1, 1, 1, 1}} -> 16
        //new int[][]{{1}, {0}, {1}, {1}, {1}, {1}, {0}} -> 4
        //new int[][]{{0, 1, 0, 0}, {1, 1, 1, 0}, {0, 1, 0, 0}, {1, 1, 0, 0}} -> 7
        //new int[][]{{1, 1, 0, 1, 1, 1, 0, 1}} -> 3
        int[][] grid = new int[][]{{1, 1, 0, 1, 1, 1, 0, 1}};
        System.out.println(maxAreaOfIsland(grid));
    }

    public static int maxAreaOfIsland(int[][] grid) {
        if(grid == null || grid.length == 0)return 0;
        int maxCnt = 0;
        int r = grid.length;
        int c = grid[0].length;
        for(int i=0;i<r;i++) {
            for(int j=0;j<c;j++) {
                if(grid[i][j] == 1) {
                    int count = sinkIsland(grid,i,j);
                    maxCnt = Math.max(count,maxCnt);
                }
            }
        }
        return maxCnt;
    }

    public static int sinkIsland(int[][] grid,int r,int c) {
        if(r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || grid[r][c] == 0) {
            return 0;
        }
        grid[r][c] = 0;
        return 1 + sinkIsland(grid,r-1,c) + sinkIsland(grid,r+1,c) +
                sinkIsland(grid,r,c-1) + sinkIsland(grid,r,c+1);
    }
}
