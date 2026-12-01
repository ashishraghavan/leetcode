package com.leetcode.medium.backtracking_with_constraints;

//#79
//refer https://share.gemini.google/cTtxE9aPeR7y for intuitive & simple explanation of solution!!!
public class WordSearch {
    public static void main(String[] args) {
        char[][] board = new char[][]{
                {'A', 'B', 'C', 'E'},
                {'S', 'F', 'C', 'S'},
                {'A', 'D', 'E', 'E'}};
        //String word = "SEE";
        //String word = "ABCCED";
        String word = "ABCB";
        System.out.println(exist(board,word));
    }

    public static boolean exist(char[][] board, String word) {
        int row = board.length;
        int col = board[0].length;
        for(int i=0;i<row;i++) {
            for(int j=0;j<col;j++) {
                if(board[i][j] == word.charAt(0)) {
                    if(backTrack(0,word,board,i,j))return true;
                }
            }
        }
        return false;
    }

    public static boolean backTrack(int idx,String word,char[][] board,int r,int c) {
        if(r < 0 || r >= board.length || c < 0 || c >= board[0].length || board[r][c] != word.charAt(idx)) {
            return false;
        } else if(idx == word.length()-1) {
            return true;
        } else {
            char temp = board[r][c];
            board[r][c] = '#';
            boolean found = backTrack(idx+1,word,board,r+1,c) ||
                    backTrack(idx+1,word,board,r-1,c) ||
                    backTrack(idx+1,word,board,r,c+1) ||
                    backTrack(idx+1,word,board,r,c-1);
            board[r][c] = temp;
            return found;
        }
    }
}
