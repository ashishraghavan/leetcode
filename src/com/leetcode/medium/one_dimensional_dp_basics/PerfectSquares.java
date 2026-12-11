package com.leetcode.medium.one_dimensional_dp_basics;

import java.util.Arrays;

//#279
public class PerfectSquares {
    public static void main(String[] args) {
        //12
        //13
        //7
        //8
        //9999
        //48
        System.out.println(numSquares(48));
    }

    public static int numSquares(int n) {
        if(n==1)return 1;
        int[] dp = new int[n+1];
        Arrays.fill(dp,n+1);
        dp[0]=0;
        dp[1] = 1;
        for(int i=2;i<=n;i++) {
            for(int j=1;j*j<=i;j++) {
                dp[i] = Math.min(dp[i],1+dp[i-j*j]);
            }
        }
        return dp[dp.length-1];
    }
}
