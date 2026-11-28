package com.leetcode.medium.backtracking_basics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//#90 - https://leetcode.com/problems/subsets-ii/
//refer https://share.gemini.google/DuuJ7d4y6Jci to understand connections with problem - #47, #78
public class Subsets_II {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 2};
        System.out.println(subsetsWithDup(nums));
    }

    //[1,2,2]
    //[[],[1],[1,2],[1,2,2],[2],[2,2]]
    public static List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        //add empty subset
        result.add(Arrays.asList());
        backTrack(0,nums,new ArrayList<>(),result);
        return result;
    }

    //[1,2,3]
    //[[], [1], [1, 2], [1, 2, 3], [1, 3], [2], [2, 3], [3]]
    //[1,2,2]
    //[[], [1], [1, 2], [1, 2, 2], [1, 2], [2], [2, 2], [2]]
    //[[],[1],[1,2],[1,2,2],[2],[2,2]]
    public static void backTrack(int idx,int[] nums,List<Integer> curr,List<List<Integer>> result) {
        if(idx == nums.length) {
            return;
        }
        for(int i=idx;i<nums.length;i++) {
            //Within the same decision level, never make the same choice twice.
            if(i > idx && nums[i]==nums[i-1])continue;
            curr.add(nums[i]);
            result.add(new ArrayList<>(curr));
            backTrack(i+1,nums,curr,result);
            curr.remove(curr.size()-1);
        }
    }
}
