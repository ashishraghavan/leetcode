package com.leetcode.medium.graph_bfs_dfs;

import java.util.ArrayDeque;
import java.util.Deque;

//#994
//refer https://share.gemini.google/mT72nBXu2HJI for intuitive explanation using leetcode #200(NumberOfIslands) as example
public class RottingOranges {
    public static void main(String[] args) {
        //[2,1,1],[1,1,0],[0,1,1]
        //new int[][]{{2, 1, 1}, {0, 1, 1}, {1, 0, 1}}
        //new int[][]{{0, 2}}
        //new int[][]{{1, 1, 1}, {1, 1, 1}}
        //new int[][]{{2, 1, 1, 1, 2}}
        //new int[][]{{2, 0, 1}, {0, 1, 0}, {1, 0, 2}}
        //new int[][]{{1}}
        //new int[][]{{2, 1, 1, 1}, {0, 0, 0, 1}, {1, 1, 1, 1}, {1, 0, 0, 0}, {1, 1, 1, 1}}
        int[][] grid = new int[][]{{2, 1, 1, 1}, {0, 0, 0, 1}, {1, 1, 1, 1}, {1, 0, 0, 0}, {1, 1, 1, 1}};
        System.out.println(orangesRotting(grid));
    }

    public static int orangesRotting(int[][] grid) {
        if(grid == null || grid.length == 0) {
            return 0;
        }
        int[][] dirs = new int[][]{{-1,0},{1,0},{0,1},{0,-1}};
        Deque<int[]> dq = new ArrayDeque<>();
        int freshCount = 0;
        int r = grid.length;
        int c = grid[0].length;
        for(int i=0;i<r;i++) {
            for(int j=0;j<c;j++) {
                if(grid[i][j] == 2) {
                    dq.offer(new int[]{i,j});
                } else if(grid[i][j] == 1) {
                    freshCount++;
                }
            }
        }
        if(freshCount == 0)return 0;
        int minutes = 0;
        while(!dq.isEmpty() && freshCount >0) {
            int levelSize = dq.size();
            minutes++;
            for(int i=0;i<levelSize;i++) {
                int[] curr = dq.poll();
                for(int[] dir : dirs) {
                    int nr = curr[0] + dir[0];
                    int nc = curr[1] + dir[1];

                    if(nr >= 0 && nr < r && nc >= 0 && nc < c && grid[nr][nc] == 1) {
                        grid[nr][nc] = 2;
                        freshCount--;
                        dq.offer(new int[]{nr,nc});
                    }
                }
            }
        }
        return freshCount == 0 ? minutes : -1;
    }

    //just for practice
    public static int orangesRottingPractice(int[][] grid) {
        if(grid == null || grid.length == 0)return -1;
        int r = grid.length;
        int c = grid[0].length;
        //deque to sequentially store the x, y co-ordinates of each cell/orange which is rotten to
        //track adjacent co-ordinates in E,W,N,S direction
        Deque<int[]> dq = new ArrayDeque<>();
        int freshCount = 0;
        int minutes = 0;
        int[][] DIRS = new int[][]{{-1,0},{1,0},{0,-1},{0,1}};
        for(int i=0;i<r;i++) {
            for(int j=0;j<c;j++) {
                if(grid[i][j] == 2) {
                    dq.offer(new int[]{i,j});
                } else if(grid[i][j]==1) {
                    freshCount++;
                }
            }
        }
        //none of the oranges are fresh
        if(freshCount == 0) {
            return 0;
        }
        while(!dq.isEmpty() && freshCount > 0) {
            minutes++;
            int levelSize = dq.size();
            for(int i=0;i<levelSize;i++) {
                int[] rc = dq.poll();
                for(int[] dir : DIRS) {
                    int nr = rc[0] + dir[0];
                    int nc = rc[1] + dir[1];
                    if(nr >= 0 && nr < grid.length && nc >= 0 && nc < grid[0].length && grid[nr][nc] == 1) {
                        freshCount--;
                        grid[nr][nc] = 2;
                        dq.offer(new int[]{nr,nc});
                    }
                }
            }
        }
        return freshCount == 0 ? minutes : -1;
    }
}
