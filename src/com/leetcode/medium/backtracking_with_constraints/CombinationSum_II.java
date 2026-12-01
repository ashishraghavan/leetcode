package com.leetcode.medium.backtracking_with_constraints;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//#40
public class CombinationSum_II {
    public static void main(String[] args) {
        //int[] candidates = new int[]{10,1,2,7,6,1,5}; | 8
        //int[] candidates = new int[]{2, 5, 2, 1, 2}; | 5
        int[] candidates = new int[]{10,1,2,7,6,1,5};
        int target = 8;
        System.out.println(combinationSum2(candidates,target));
    }

    public static List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> result = new ArrayList<>();
        backTrack(0,target,candidates,new ArrayList<>(),result);
        return result;
    }

    //[1,1,2,5,6,7,10]
    //[[1, 1, 6], [1, 2, 5], [1, 7], [2, 6], [1, 2, 5]X, [1, 7]X]
    public static void backTrack(int idx,int remain,int[] candidates,List<Integer> curr,List<List<Integer>> result) {
        if(remain == 0) {
            result.add(new ArrayList<>(curr));
            return;
        }
        for(int i=idx;i<candidates.length;i++) {
            if(candidates[i] > remain)break;
            if(i > idx && candidates[i-1] == candidates[i])continue;
            curr.add(candidates[i]);
            backTrack(i+1,remain-candidates[i],candidates,curr,result);
            curr.remove(curr.size()-1);
        }
    }
}
