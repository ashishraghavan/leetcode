package com.leetcode.medium.one_dimensional_dp_basics;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

//#300
//refer https://share.gemini.google/SsB3bQRzcuM0 for intuitive explanation & solution
public class LongestIncreasingSubsequence {
    public static void main(String[] args) {
        int passed = 0;

        passed += runTest(1,  "Standard Case",               new int[]{10, 9, 2, 5, 3, 7, 101, 18},    4);
        passed += runTest(2,  "Greedy / Monotonic Trap",     new int[]{0, 1, 0, 3, 2, 3},              4);
        passed += runTest(3,  "All Identical Elements",      new int[]{7, 7, 7, 7, 7, 7, 7},           1);
        passed += runTest(4,  "Single Element",              new int[]{42},                            1);
        passed += runTest(5,  "Strictly Increasing",         new int[]{1, 2, 3, 4, 5, 6},              6);
        passed += runTest(6,  "Strictly Decreasing",         new int[]{9, 7, 5, 3, 1},                 1);
        passed += runTest(7,  "Global Max vs dp[n - 1]",     new int[]{1, 3, 6, 7, 9, 4, 10, 5, 6},    6);
        passed += runTest(8,  "Negatives & Zero Crossing",   new int[]{-10, -5, -12, -4, -3, 0, -2, 5}, 6);
        passed += runTest(9,  "Duplicate Tail Overwrite",    new int[]{4, 10, 4, 3, 8, 9},             3);
        passed += runTest(10, "Competing Disjoint Chains",   new int[]{10, 20, 30, 1, 2, 3, 4},        4);

        System.out.println("\nSummary: " + passed + "/10 tests passed.");
    }

    private static int runTest(int testNum, String name, int[] nums, int expected) {
        int actual = lengthOfLIS(nums);
        if (actual == expected) {
            System.out.println("Test " + testNum + " (" + name + "): PASS");
            return 1;
        } else {
            System.out.println("Test " + testNum + " (" + name + "): FAIL | Expected: " + expected + " | Actual: " + actual);
            return 0;
        }
    }


    //we use dp[] array with length = nums.length & populate each index in dp with 1 because the minimum
    // length of each subsequence that can end at a given index can be 1. Ex. if nums=[1,2], the max subsequence for i=0 will at least
    // be nums[0] itself i.e. cannot be less than 1. Therefore, dp=[1,1,1,1,1]
    //assume nums=[1,2,3,4,5]. We run an outer loop i:(1,nums.length-1), inner loop j:(0,i-1). Outer loop begins at 1 because there will
    //never be a case when nums[j]<nums[i] if both i,j start with 0. Assume i=2, j:(0,1). For j=0, nums[0]<nums[2] => dp[2]=max(1,1+dp[0])
    //We do max(dp[i],1+dp[j]) because dp[j] contains the max subsequence length that ends at j. Since nums[j]<nums[i], we can safely
    //extend our subsequence by 1 element & set this value to dp[i]. As we process j and find elements less than nums[i], the subsequence
    //length increases. By the end of the inner for loop, dp[i] will contain the max subsequence length that ends at index i.
    //We update max using Math.max(max,dp[i]) to make sure we track the global maximum
    public static int lengthOfLIS(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp,1);
        int max = 1;
        for(int i=1;i<nums.length;i++) {
            for(int j=0;j<i;j++) {
                if(nums[j] < nums[i]) {
                    dp[i] = Math.max(dp[i],1+dp[j]);
                }
            }
            max = Math.max(max,dp[i]);
        }
        return max;
    }

    //using concept of monotonic stack (daily temperatures - problem #739) we can populate array where each index
    // holds the value of the next greater number. Ex for A=[10,9,2,5,3,7,101,18], this array(A') will be [6, 5, 1, 2, 1, 1, 0, 0]
    //Now for each i in A', follow index A'[i] till it reaches 0(or goes out of bounds), keep track of length. Return max of this length
    //for given ex. i=0, A'[i]=6, cnt=1, A'[6]=0 => cnt=2 break.
    //for i=1, A'[1]=5, cnt=1, A'[i+5=6]=1, cnt=2, A'[6]=0 => cnt=3 break
    //for i=2, A'[2]=1, cnt=1, A`[2+1=3]=2, cnt=2, A`[3+2=5]=1, cnt=3, A'[5+1=6]=0, cnt=4 break
    //A=10,9,2,5,3,7,101,18
    //ir = [6, 6, 3, 5, 5, 6, 0, 0]
    ////Using monotonic stack is not the correct solution!!!
    //see https://share.gemini.google/zfRvlFhtL1Ik for reason
    public static int lengthOfLISWithMonotonicStack(int[] nums) {
        int[] intresult = monotonicStk(nums);
        System.out.println(Arrays.toString(intresult));
        int max = 0;
        for (int j : intresult) {
            int count = 0;
            int nextIdx = j;
            while (nextIdx < nums.length && intresult[nextIdx] != 0) {
                nextIdx = intresult[nextIdx];
                ++count;
            }
            max = Math.max(max, count);
        }
        return max+1;
    }

    ////monotonic stack is not the correct solution!!!
    public static int[] monotonicStk(int[] t) {
        Deque<Integer> stk = new ArrayDeque<>();
        int[] result = new int[t.length];
        for(int i=0;i<t.length;i++) {
            while(!stk.isEmpty() && t[i] > t[stk.peek()]) {
                int prevIdx = stk.poll();
                result[prevIdx] = i;
            }
            stk.push(i);
        }
        return result;
    }
}
