package com.leetcode.medium.one_dimensional_dp_basics;

//#213
public class HouseRobber_II {
    public static void main(String[] args) {
        int[] nums = new int[]{2, 3, 2};
        //int[] nums = new int[]{1, 2, 3, 1};
        //int[] nums = new int[]{1, 2, 3};
        //200, 3, 140, 20, 10
        //10, 20, 140, 3, 200
        //0, 0, 0, 0 --> FAIL
        //4, 4, 4, 4, 4
        //6, 6, 4, 8, 4, 3, 3, 10
        //int[] nums = new int[]{200, 3, 140, 20, 10};
        System.out.println(rob(nums));
    }

    //0,0,0,0
    //A :: start=0,end=3, dpArrA = [0,0,0]
    //B :: start=1,end=3, dpArrB = [0,0,0,0]
    public static int rob(int[] nums) {
        if(nums.length == 1)return nums[0];
        if(nums.length < 3)return Math.max(nums[0],nums[1]);
        int[] dpArrA = new int[nums.length-1];
        int[] dpArrB = new int[nums.length];
        dpArrA[0] = nums[0];
        dpArrA[1] = Math.max(nums[0],nums[1]);
        dp(2,nums.length-2,nums,dpArrA);
        dpArrB[1] = nums[1];
        dpArrB[2] = Math.max(nums[1],nums[2]);
        dp(3,nums.length-1,nums,dpArrB);
        return Math.max(dpArrA[dpArrA.length-1],dpArrB[dpArrB.length-1]);
    }

    public static void dp(int start,int end,int[] nums,int[] dpArr) {
        for(int i=start;i<=end;i++) {
            dpArr[i] = Math.max(dpArr[i-1],nums[i]+dpArr[i-2]);
        }
    }
}
