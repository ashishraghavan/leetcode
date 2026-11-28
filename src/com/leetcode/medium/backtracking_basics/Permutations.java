package com.leetcode.medium.backtracking_basics;

import java.util.ArrayList;
import java.util.List;

//#46
//refer https://share.gemini.google/5HocMRFv5P3t, https://www.youtube.com/watch?v=T8hqjK94Fig
// for intuitive approach & reasoning!!!
public class Permutations {
    public static void main(String[] args) {
        //1,2,3
        int[] nums = new int[]{1,2,3};
        System.out.println(permuteII(nums));
    }

    //1,2,3
    public static List<List<Integer>> permute(int[] nums) {
        List<Integer> curr = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        backTrack(nums,curr,result,used);
        return result;
    }

    public static void backTrack(int[] nums,List<Integer> curr,List<List<Integer>> result,boolean[] used) {
        if(curr.size() == nums.length) {
            result.add(new ArrayList<>(curr));
        } else {
            for(int i=0;i<nums.length;i++) {
                if(used[i])continue;
                curr.add(nums[i]);
                used[i] = true;
                backTrack(nums,curr,result,used);
                curr.remove(curr.size()-1);
                used[i] = false;
            }
        }
    }


    public static List<List<Integer>> permuteII(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        backTrackII(nums,result,curr,used);
        return result;
    }

    public static void backTrackII(int[] nums,List<List<Integer>> result,List<Integer> curr,boolean[] used) {
        if(curr.size() == nums.length) {
            result.add(new ArrayList<>(curr));
            return;
        }
        for(int i=0;i<nums.length;i++) {
            if(used[i])continue;
            curr.add(nums[i]);
            used[i]=true;
            backTrackII(nums,result,curr,used);
            curr.remove(curr.size()-1);
            used[i]=false;
        }
    }
}
