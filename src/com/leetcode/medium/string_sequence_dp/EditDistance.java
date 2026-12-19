package com.leetcode.medium.string_sequence_dp;

//#72
//refer solution explanation at https://docs.google.com/document/d/1r3OkhhBImMrjPsVJzhRIc1SxfY_xU3vmoQ6_wYFtfiM/edit?usp=sharing
public class EditDistance {
    public static void main(String[] args) {
        String word1 = "horse";
        String word2 = "ros";
        System.out.println(minDistance(word1,word2));
    }


//    Trap 2 — Mapping the 3 Operations to Neighbors: Think strictly in one direction: converting w1 (columns j) into w2 (rows i).
//    If characters MATCH (w1.charAt(j - 1) == w2.charAt(i - 1)): No edit needed! Copy the diagonal: dp[i][j] = dp[i - 1][j - 1].
//    If characters DO NOT MATCH: Take 1 + min of the 3 neighbors:
//    Replace w1[j-1] with w2[i-1] → Both characters are now handled, so look Diagonal: dp[i - 1][j - 1] + 1
//    Delete w1[j-1] → We drop a character from w1 (j shrinks by 1), so look Left: dp[i][j - 1] + 1
//    Insert w2[i-1] into w1 → The newly inserted character matches w2[i-1] (i shrinks by 1), so look Above: dp[i - 1][j] + 1
    public static int minDistance(String text1, String text2) {
        String shortStr = text1.length() <= text2.length() ? text1 : text2;
        String longStr = text2.length() >= text1.length() ? text2 : text1;
        int rows = shortStr.length();
        int cols = longStr.length();
        int[][] dp = new int[rows+1][cols+1];
        //set first row = 0,1,2....rows.length-1
        for(int i=0;i<=cols;i++) {
            dp[0][i] = i;
        }
        //set first column = 0,1,2...cols.length-1
        for(int j=0;j<=rows;j++) {
            dp[j][0] = j;
        }
        for(int i=1;i<=rows;i++) {
            for(int j=1;j<=cols;j++) {
                if(shortStr.charAt(i-1) == longStr.charAt(j-1)) {
                    dp[i][j] = dp[i-1][j-1];
                } else {
                    //replace shortStr[i-1] with longStr[j-1]
                    int replace = dp[i-1][j-1];
                    //delete longStr[i-1]
                    int delete = dp[i][j-1];
                    //insert shortStr[i-1] into longStr[j-1]
                    int insert = dp[i-1][j];
                    dp[i][j] = 1 + Math.min(Math.min(replace,delete),insert);
                }
            }
        }
        return dp[shortStr.length()][longStr.length()];
    }
}
