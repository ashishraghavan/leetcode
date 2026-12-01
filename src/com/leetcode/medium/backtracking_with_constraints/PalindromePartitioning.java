package com.leetcode.medium.backtracking_with_constraints;

import java.util.ArrayList;
import java.util.List;

//#131
//refer https://share.gemini.google/Za8fhb9kGWHp for intuitive explanation
//refer https://share.gemini.google/n6El3zmyiLht for interactive visualization
public class PalindromePartitioning {
    public static void main(String[] args) {
        String s = "aab";
        System.out.println(partition(s));
    }

    public static List<List<String>> partition(String s) {
        if(s.length() == 1)return List.of(List.of(s));
        List<List<String>> result = new ArrayList<>();
        backTrack(0,s,new ArrayList<>(),result);
        return result;
    }

    //aab ==> [["a","a","b"],["aa","b"]]
    //first do single character - a,a,b [single character is always a palindrome]
    //then do 2 characters - aa,ab
    //then do 3 characters - aab
    //and so on...
    //a is palindrome = true,
    //if(s.charAt(i) == s.charAt(s.length()-i-1)) {
    // //????
    //}
    public static void backTrack(int idx,String s,List<String> list,List<List<String>> result) {
        if(idx == s.length()) {
            result.add(new ArrayList<>(list));
            return;
        }
        for(int i=idx;i<s.length();i++) {
            if(isPalindrome(s,idx,i)) {
                list.add(s.substring(idx,i+1));
                backTrack(i+1,s,list,result);
                list.remove(list.size()-1);
            }
        }
    }

    public static boolean isPalindrome(String s,int left,int right) {
        while(left < right) {
            if(s.charAt(left++) != s.charAt(right--))return false;
        }
        return true;
    }
}
