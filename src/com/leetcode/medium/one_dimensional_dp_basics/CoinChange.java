package com.leetcode.medium.one_dimensional_dp_basics;

import java.util.Arrays;

//#322
//refer https://share.gemini.google/OObFPcAbYbOH for intuitive solution & explanation
public class CoinChange {
    public static void main(String[] args) {
        int[][] coinsList = {
                new int[]{1, 2, 5},
                new int[]{2},
                new int[]{1},
                new int[]{1, 3, 4},
                new int[]{1, 6, 7, 9, 11},
                new int[]{5, 10, 25},
                new int[]{10, 2, 5, 1},
                new int[]{3},
                new int[]{1, 2147483647},
                new int[]{186, 419, 83, 408}
        };

        int[] amounts = {11, 3, 0, 6, 13, 3, 10, 9, 2, 6249};
        int[] expected = {3, -1, 0, 2, 2, -1, 1, 3, 2, 20};

        String[] names = {
                "Standard Case",
                "Impossible Amount (Parity)",
                "Zero Amount Boundary",
                "Classic Greedy Trap",
                "Larger Greedy Trap",
                "All Coins Larger Than Amount",
                "Unsorted Exact Match",
                "Single Coin Exact Multiple",
                "32-Bit Integer Overflow Trap",
                "Complex Non-Greedy Stress Test"
        };

        for (int i = 0; i < coinsList.length; i++) {
            int actual = coinChange(coinsList[i], amounts[i]);
            String status = (actual == expected[i]) ? "PASS" : "FAIL";
            System.out.printf("Test %2d (%s): %s | Expected: %d, Actual: %d%n",
                    i + 1, names[i], status, expected[i], actual);
        }
    }

    //We build our solution bottom-up using dp. We declare dp[] with size = amount+1 because the final answer will be in dp[amount]
    //i.e. the min # of coins to make amount. We also fill dp with value = amount+1 because we apply min function to compute each index in dp
    //We know that to make 0 amount, we need 0 coins. So dp[0]=0
    //Next we populate dp[i] for each i in (1,amount). Ex. if coins={1,2,5}, amount = 11 & in process of building dp[],
    // to find min coins needed to get to amount = 6 i.e. dp[6]
    //we loop over each coin denomination in coins - (1,2,5). If we have coin 1, we choose 1 & remaining = amount(6)-1 = 5. Since we
    // have chosen 1 coin we add 1 to the total # of possible coins i.e. 1 + dp[5] => min(dp[6],1+dp[5]). Then we choose
    // coin 2 => min(dp[6],1+dp[6-2]) = min(dp[6],1+dp[4]). Because we have already found the minium coins required to make
    // amount = 4 i.e. dp[4], we can find the min # of coins required to make the amount = 6
    public static int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount+1];
        Arrays.fill(dp,amount+1);
        dp[0]=0;
        for(int amt = 1;amt < amount + 1; amt++) {
            for (int coin : coins) {
                if (amt - coin >= 0) {
                    dp[amt] = Math.min(dp[amt], 1 + dp[amt - coin]);
                }
            }
        }
        return dp[dp.length-1] > amount ? -1 : dp[dp.length-1];
    }
}
