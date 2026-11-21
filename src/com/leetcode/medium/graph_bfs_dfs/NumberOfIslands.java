package com.leetcode.medium.graph_bfs_dfs;

//#200
//refer https://share.gemini.google/OSZVr6dkyrnL for elegant, intuitive & easy to understand solution
public class NumberOfIslands {
    public static void main(String[] args) {
        //{
        //    {'1', '1', '1', '1', '0'},
        //    {'1', '1', '0', '1', '0'},
        //    {'1', '1', '0', '0', '0'},
        //    {'0', '0', '0', '0', '0'}
        //}

//        new char[][]{
//                {'1', '1', '0', '0', '0'},
//                {'1', '1', '0', '0', '0'},
//                {'0', '0', '1', '0', '0'},
//                {'0', '0', '0', '1', '1'}
//        }; // Expected: 3

        char[][] input = new char[][]{
                {'1', '1', '0', '1'},
                {'1', '1', '0', '0'},
                {'0', '0', '1', '0'},
                {'1', '1', '0', '0'}
        }; // Expected: 0
//        char[][] input = new char[][]{
//                {'1', '1', '1', '1', '1'},
//                {'0', '0', '0', '0', '1'},
//                {'1', '1', '1', '0', '1'},
//                {'1', '0', '0', '0', '1'},
//                {'1', '1', '1', '1', '1'}
//        }; // Expected: 1
        System.out.println(numIslands(input));
    }

    public static int numIslands(char[][] grid) {
        if(grid == null || grid.length == 0) {
            return 0;
        }
        int count = 0;
        int r = grid.length;
        int c = grid[0].length;
        for(int i=0;i<r;i++) {
            for(int j=0;j<c;j++) {
                if(grid[i][j] == '1') {
                    count++;
                    sinkIsland(grid,i,j);
                }
            }
        }
        return count;
    }

    public static void sinkIsland(char[][] grid,int row,int col) {
        if(row < 0 || row >= grid.length || col < 0 || col >= grid[0].length || grid[row][col] == '0') {
            return;
        }
        grid[row][col] = '0';
        sinkIsland(grid,row-1,col);
        sinkIsland(grid,row+1,col);
        sinkIsland(grid,row,col-1);
        sinkIsland(grid,row,col+1);
    }
}
