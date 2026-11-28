package com.leetcode.medium.backtracking_basics;

import java.util.ArrayList;
import java.util.List;

//#77
public class Combinations {
    public static void main(String[] args) {
        int[][] testCases = new int[][]{
                new int[]{4, 2},
                new int[]{1, 1},
                new int[]{5, 1},
                new int[]{4, 4},
                new int[]{3, 2},
                new int[]{5, 4},
                new int[]{5, 3},
                new int[]{6, 3},
                new int[]{7, 2},
                new int[]{10, 5}
        };

        for (int i = 0; i < testCases.length; i++) {
            int n = testCases[i][0];
            int k = testCases[i][1];
            List<List<Integer>> res = combine(n, k);
            System.out.println("Test " + (i + 1) + " (n=" + n + ", k=" + k + ", count=" + res.size() + "): " + res);
        }
    }

    //[1,2,3,4]
    //k=2 -> [1,2],[1,3],[1,4],[2,3],[2,4],[3,4]
    ////INCORRECT, PENDING!!!!!
    public static List<List<Integer>> combine(int n, int m) {
        List<List<Integer>> result = new ArrayList<>();
        backTrack(1,n,m,new ArrayList<>(),result);
        return result;
    }

    public static void backTrack(int idx,int n,int m,List<Integer> curr,List<List<Integer>> result) {
        if(curr.size() == m) {
            result.add(new ArrayList<>(curr));
            return;
        }
        for(int i=idx;i<=n;i++) {
            curr.add(i);
            backTrack(i+1,n,m,curr,result);
            curr.remove(curr.size()-1);
        }
    }
}
