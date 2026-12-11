package com.leetcode.medium.one_dimensional_dp_basics;

//#198
//refer answer to "Explain the meaning of this statement : dp[i] = max(dp[i - 1], nums[i] + dp[i - 2])" in
// https://share.gemini.google/TL8KynqnD7yF

//dp[i]  =  max(   dp[i - 1]  ,   nums[i] + dp[i - 2]   )
//                    ▲                    ▲
//             "Skip house i"        "Rob house i"
public class HouseRobber {
    public static void main(String[] args) {
        //int[] nums = new int[]{2, 7, 9, 3, 1};
        //new int[]{10, 20}
        //new int[]{0, 0, 0, 0}
        //new int[]{4, 4, 4, 4, 4}
        //new int[]{1, 2, 3, 4, 5, 6}
        //new int[]{100, 1, 1, 100, 1, 1, 100}
        //int[] nums = new int[]{100, 1, 1, 100, 1, 1, 100};
        //new int[]{9, 2, 7, 1, 2, 5, 1, 8, 10}
        //new int[]{2, 1, 1, 2}
        //int[] nums = new int[]{2, 1, 1, 2};
        int[] nums = new int[]{1, 2, 3, 1};
        System.out.println(rob(nums));
    }

    ////EXPLANATION OF THE CORE PRINCIPLE USED!!!!
    //at each i, should I skip house i ==> amount till now = dp[i-1] i.e. the same amount I could rob till index i-1 OR
    //rob house i ==> my amount = nums[i] + dp[i-2] ==> why dp[i-2] - because if I rob house i, I can't rob house i-1 given
    //the adjacency rule!!!
    //Therefore dp[i] = Math.max(dp[i-1],nums[i]+dp[i-2]);
    public static int rob(int[] nums) {
        if(nums.length == 1)return nums[0];
        int[] dpArr = new int[nums.length];
        dpArr[0] = nums[0];
        ////CORRECTED LOGIC!!
        dpArr[1] = Math.max(nums[0],nums[1]);
        dp(2,nums,dpArr);
        ////INCORRECT LOGIC!!
        //return Math.max(Math.max(nums[0],nums[1]),dpArr[dpArr.length-1]);
        return dpArr[dpArr.length-1];
    }

    //{2, 7, 9, 3, 1}
    public static void dp(int idx,int[] nums,int[] dpArr) {
        for(int i=idx;i<dpArr.length;i++) {
            if(dpArr[i] == 0) {
                dpArr[i] = Math.max(dpArr[i-1],nums[i]+dpArr[i-2]);
            }
        }
    }
}
