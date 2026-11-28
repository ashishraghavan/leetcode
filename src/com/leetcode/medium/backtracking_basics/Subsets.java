package com.leetcode.medium.backtracking_basics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//#78
public class Subsets {
    public static void main(String[] args) {
        int[][] testCases = new int[][]{
                new int[]{1, 2, 3},
                new int[]{0},
                new int[]{1, 2},
                new int[]{-1, 0, 1},
                new int[]{-10, 10},
                new int[]{5, 1, 3},
                new int[]{-5, -2, -9},
                new int[]{1, 2, 3, 4},
                new int[]{2, 4, 6, 8, 10},
                new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}
        };

        for (int i = 0; i < testCases.length; i++) {
            List<List<Integer>> res = subsets(testCases[i]);
            System.out.println("Test " + (i + 1) + " (count = " + res.size() + "): " + res);
        }
    }

    //[1,2,3]
    //[[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]
    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        //add empty subset
        result.add(Arrays.asList());
        backTrack(0,nums,new ArrayList<>(),result);
        return result;
    }

    //[1,2,3]
    //[[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]
    public static void backTrack(int idx,int[] nums,List<Integer> curr,List<List<Integer>> result) {
        if(idx == nums.length) {
            return;
        }
        for(int i=idx;i<nums.length;i++) {
            curr.add(nums[i]);
            result.add(new ArrayList<>(curr));
            backTrack(i+1,nums,curr,result);
            curr.remove(curr.size()-1);
        }
    }
}
