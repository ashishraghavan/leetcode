package com.leetcode.medium.backtracking_basics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//#39
//refer https://share.gemini.google/OEPgyxfmMZgN for explanation!!!
//also refer this gemini canvas - https://share.gemini.google/EA1ex2Vq1vYu for visualization of program flow!
public class CombinationSum {
    public static void main(String[] args) {
        int[] candidates = new int[]{2,3,6,7};
        //int[] candidates = new int[]{2,3,7};
        int target = 7;
        System.out.println(combinationSum(candidates,target));
    }

    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> result = new ArrayList<>();
        backTrack(0,target,candidates,new ArrayList<>(),result);
        return result;
    }

    public static void backTrack(int idx,int remain,int[] candidates,List<Integer> curr,List<List<Integer>> result) {
        if(remain == 0) {
            result.add(new ArrayList<>(curr));
            return;
        }
        for(int i=idx;i<candidates.length;i++) {
            if(candidates[i] > remain)break;
            curr.add(candidates[i]);
            backTrack(i,remain-candidates[i],candidates,curr,result);
            curr.remove(curr.size()-1);
        }
    }
}
