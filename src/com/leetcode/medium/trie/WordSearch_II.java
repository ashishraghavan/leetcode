package com.leetcode.medium.trie;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//#212 *** HARD ***
//refer https://share.gemini.google/GqsdbhprPwY7 for approach to solution
public class WordSearch_II {
    public static void main(String[] args) {
        char[][] board = new char[][]{
                {'o', 'a', 'a', 'n'},
                {'e', 't', 'a', 'e'},
                {'i', 'h', 'k', 'r'},
                {'i', 'f', 'l', 'v'}};
        String[] words = new String[]{"oath", "pea", "eat", "rain"};
        System.out.println(findWords(board,words));
    }


    public static List<String> findWords(char[][] board, String[] words) {
        Trie trie = new Trie();
        List<String> result = new ArrayList<>();
        for(String word : words) {
            trie.insert(word);
        }
        int row = board.length;
        int col = board[0].length;
        boolean[][] visited = new boolean[row][col];
        TrieNode curr = trie.getRoot();
        for(int i=0;i<row;i++) {
            for(int j=0;j<col;j++) {
                int idx = board[i][j] - 'a';
                if(curr.children[idx] != null) {
                    backTrack(i,j,idx,board,curr,visited,result);
                }
            }
        }
        return result;
    }

    public static void backTrack(int r,int c,int idx,char[][] board,TrieNode curr,boolean[][] visited,List<String> result) {
        if(r < 0 || r >= board.length || c < 0 || c >= board[0].length || visited[r][c] || curr.children[idx] == null) {
            return;
        }
        visited[r][c] = true;
    }
}
