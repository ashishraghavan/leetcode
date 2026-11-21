package com.leetcode.medium.graph_bfs_dfs;

import java.util.ArrayDeque;
import java.util.Deque;

//#1091
public class ShortestPathInBinaryMatrix {
    public static void main(String[] args) {
        //{{0,0,0},{1,1,0},{1,1,0}}
        //new int[][]{{0, 0, 0}, {0, 0, 0}, {0, 0, 1}}
        //new int[][]{{0, 0, 1, 0}, {1, 0, 1, 0}, {1, 0, 0, 0}, {1, 1, 1, 0}}
        //new int[][]{{0, 1, 1, 1}, {1, 0, 1, 1}, {1, 1, 0, 1}, {1, 1, 1, 0}}
        //new int[][]{{0, 0, 0}, {0, 0, 0}, {0, 0, 0}}
        //new int[][]{{1}}
        //new int[][]{{0}}
        //new int[][]{{1, 0, 0}, {1, 1, 0}, {1, 1, 0}}
        int[][] grid = new int[][]{{1, 0, 0}, {1, 1, 0}, {1, 1, 0}};
        System.out.println(spPractice(grid));
    }

    public static int shortestPathBinaryMatrix(int[][] grid) {
        if(grid == null || grid.length == 0)return 0;
        int rows = grid.length;
        int cols = grid[0].length;
        if(grid[0][0] != 0 || grid[rows-1][cols-1] != 0)return -1;
        if(rows == 1 && cols == 1)return 1;
        int[][] dirs = new int[][]{{-1,-1},{-1,0},{-1,1},{0,1},{1,1},{1,0},{1,-1},{0,-1}};
        boolean[][] visited = new boolean[rows][cols];
        Deque<int[]> dq = new ArrayDeque<>();
        dq.offer(new int[]{0,0,1});
        while(!dq.isEmpty()) {
            int[] curr = dq.poll();
            int r = curr[0];
            int c = curr[1];
            int dist = curr[2];
            for(int[] dir : dirs) {
                int nr = r + dir[0];
                int nc = c + dir[1];
                if(nr < 0 || nr >= rows || nc < 0 || nc >= cols) {
                    continue;
                }
                if(visited[nr][nc] || grid[nr][nc] != 0) {
                    continue;
                }
                if(nr == rows - 1 && nc == cols - 1) {
                    return dist + 1;
                }
                visited[nr][nc] = true;
                dq.offer(new int[]{nr,nc,dist+1});
            }
        }
        return -1;
    }

    public static int spPractice(int[][] grid) {
        if(grid == null || grid.length == 0 || grid[0].length == 0)return -1;
        int rows = grid.length;
        int cols = grid[0].length;
        if(grid[0][0] != 0 || grid[rows-1][cols-1] != 0) {
            return -1;
        }
        if(rows == 1 && cols == 1)return 1;
        int[][] dirs = new int[][]{{-1,-1},{-1,0},{-1,1},{0,1},{1,1},{1,0},{1,-1},{0,-1}};
        boolean[][] visited = new boolean[rows][cols];
        Deque<int[]> dq = new ArrayDeque<>();
        dq.offer(new int[]{0,0,1});
        while(!dq.isEmpty()) {
            int size = dq.size();
            for(int i=0;i<size;i++) {
                int[] curr = dq.poll();
                for(int[] dir : dirs) {
                    int nr = curr[0] + dir[0];
                    int nc = curr[1] + dir[1];
                    int dist = curr[2];
                    //check if out of bounds
                    if(nr < 0 || nr >= rows || nc < 0 || nc >= cols)continue;
                    //if this cell position is already visited or won't contribute towards a valid path
                    if(visited[nr][nc] || grid[nr][nc] != 0)continue;
                    visited[nr][nc] = true;
                    //if we have reached bottom right
                    if(nr == rows - 1 && nc == cols - 1) {
                        return dist + 1;
                    }
                    dq.offer(new int[]{nr,nc,dist + 1});
                }
            }
        }
        return -1;
    }
}
