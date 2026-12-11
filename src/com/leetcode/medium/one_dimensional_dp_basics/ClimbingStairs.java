package com.leetcode.medium.one_dimensional_dp_basics;

//#70
//refer https://share.gemini.google/H904pyTygv88 for improvements & understanding of dynamic programming
public class ClimbingStairs {
    public static void main(String[] args) {
        //3
        int n = 45;
        System.out.println(climbStairs(n));
    }

    public static int climbStairs(int n) {
        int[] dpArr = new int[n+1];
        return dp(0,n,dpArr);
    }

    public static int dp(int step,int n,int[] dpArr) {
        if(step > n) {
            return 0;
        }
        if(step == n) {
            return 1;
        }
        if(dpArr[step] != 0) {
            return dpArr[step];
        }
        dpArr[step] = dp(step+1,n,dpArr) + dp(step+2,n,dpArr);
        return dpArr[step];
    }
}
