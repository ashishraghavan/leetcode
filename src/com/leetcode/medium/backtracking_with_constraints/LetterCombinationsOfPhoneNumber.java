package com.leetcode.medium.backtracking_with_constraints;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

//#17
public class LetterCombinationsOfPhoneNumber {
    public static void main(String[] args) {
        String[] testCases = new String[]{"23", "", "2", "7", "9", "236", "22", "79", "345", "7979"};
        for (int i = 0; i < testCases.length; i++) {
            String digits = testCases[i];
            List<String> res = letterCombinations(digits);
            System.out.println("Test " + (i + 1) + " (\"" + digits + "\", count=" + res.size() + "): " + res);
        }
    }

    //
    public static List<String> letterCombinations(String digits) {
        Map<Character,String> map = Map.of('2',"abc",'3',"def",'4',"ghi",
                '5',"jkl",'6',"mno",'7',"pqrs",'8',"tuv",'9',"wxyz");
        List<String> result = new ArrayList<>();
        backTrack(0,digits,new StringBuilder(),map,result);
        return result;
    }

    //2 = abc, 3 = def
    //a & def, b & def, c & def ==> ["ad","ae","af","bd","be","bf","cd","ce","cf"]

    //2 = abc, 3 = def, 6 = mno
    //"adm", "adn", "ado", "aem", "aen", "aeo", "afm", "afn", "afo", "bdm", "bdn", "bdo", "bem", "ben", "beo", "bfm", "bfn", "bfo", "cdm", "cdn", "cdo", "cem", "cen", "ceo", "cfm", "cfn", "cfo"
    public static void backTrack(int idx,String digits,StringBuilder curr,Map<Character,String> map,List<String> result) {
        if(idx == digits.length()) {
            result.add(curr.toString());
            return;
        }
        String word = map.get(digits.charAt(idx));
        for(int i=0;i<word.length();i++) {
            curr.append(word.charAt(i));
            backTrack(idx+1,digits,curr,map,result);
            curr.deleteCharAt(curr.length()-1);
        }
    }
}
