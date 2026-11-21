package com.leetcode.medium.graph_bfs_dfs;

import java.util.Arrays;

//#733
//refer https://share.gemini.google/NdtxFAmWgZCs for bfs solution!!
public class FloodFill {
    public static void main(String[] args) {
        //new int[][]{{1,1,1}, {1,1,0}, {1,0,1}}
        //new int[][]{{0, 0, 0}, {0, 0, 0}}
        //new int[][]{{0, 0, 0}, {0, 1, 1}} | 1 | 1
        //new int[][]{{5}} | 0, 0, 9
        //new int[][]{{1, 1, 1}, {1, 1, 1}, {1, 1, 1}}
        //new int[][]{{1, 0, 1}, {0, 1, 0}, {1, 0, 1}}
        //new int[][]{{2, 2, 0, 2, 2}}
        //new int[][]{{3}, {3}, {1}, {3}}
        //new int[][]{{1, 1, 1, 1}, {1, 0, 0, 1}, {1, 0, 1, 1}, {1, 1, 1, 1}}
        //new int[][]{{0, 1, 2}, {3, 4, 5}, {6, 7, 8}}
        int[][] input = new int[][]{{0, 1, 2}, {3, 4, 5}, {6, 7, 8}};
        System.out.println(Arrays.deepToString(floodFill(input,2, 2, 0)));
    }

    public static int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if(image == null || image.length == 0) {
            return image;
        }
        int origColor = image[sr][sc];
        if(image[sr][sc] != color) {
            fill(image,sr,sc,color,origColor);
        }
        return image;
    }

    public static void fill(int[][] image,int r,int c,int color,int origColor) {
        if(r < 0 || r >= image.length || c < 0 || c >= image[0].length || image[r][c] != origColor) {
            return;
        }
        image[r][c] = color;
        fill(image,r-1,c,color,origColor);
        fill(image,r+1,c,color,origColor);
        fill(image,r,c-1,color,origColor);
        fill(image,r,c+1,color,origColor);
    }
}
