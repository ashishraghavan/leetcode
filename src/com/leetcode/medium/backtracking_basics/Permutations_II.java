package com.leetcode.medium.backtracking_basics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//#47
//refer https://share.gemini.google/Wzl0zpm6MBiJ for intuitive approach & reasoning!!!
//refer https://share.gemini.google/7G7TR2igqWUI for interactive visualization of each recursive step
//Also follow youtube video referenced in problem #46(permutations) to gain a deeper understanding
// of why we always start from index 0 when backtracking!!!
public class Permutations_II {
    public static void main(String[] args) {
        int[][] testCases = new int[][]{
                new int[]{1, 1, 2},
                new int[]{1, 2, 3},
                new int[]{2, 2, 2, 2},
                new int[]{5},
                new int[]{0, 1, 0},
                new int[]{-1, -1, 2},
                new int[]{3, 1, 2, 1},
                new int[]{1, 1, 2, 2},
                new int[]{-2, 0, -2, 2},
                new int[]{1, 1, 1, 2, 3}
        };

        for (int i = 0; i < testCases.length; i++) {
            List<List<Integer>> res = permuteUnique(testCases[i]);
            System.out.println("Test " + (i + 1) + " (unique count = " + res.size() + "): " + res);
        }
    }

    //[1, 1, 2]
    //[[1,1,2],[1,2,1],[1,1,2],[1,2,1],[2,1,1]] ==> [[1,1,2],[1,2,1],[2,1,1]]
    //sort nums -> in the outermost loop when i=1, we check if nums[i]==nums[i-1] & if used[i-1] is false -
    //if yes, we prune this branch because we have already seen this same value earlier & have gone down the backtracking path
    //if not, we continue the execution because we are not starting a new branch but just continuing
    //as a child of one of the branches
    public static List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        Arrays.sort(nums);
        backTrack(nums,result,curr,used);
        return result;
    }

    public static void backTrack(int[] nums,List<List<Integer>> result,List<Integer> curr,boolean[] used) {
        if(curr.size() == nums.length) {
            result.add(new ArrayList<>(curr));
            return;
        }
        for(int i=0;i<nums.length;i++) {
            if(used[i] || (i > 0 && nums[i]==nums[i-1] && !used[i-1]))continue;
            curr.add(nums[i]);
            used[i]=true;
            backTrack(nums,result,curr,used);
            curr.remove(curr.size()-1);
            used[i]=false;
        }
    }
}
