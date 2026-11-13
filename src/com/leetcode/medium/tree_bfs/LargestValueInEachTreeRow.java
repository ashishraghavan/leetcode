package com.leetcode.medium.tree_bfs;

import com.leetcode.medium.tree_dfs.BinaryTreeBuilder;
import com.leetcode.medium.tree_dfs.TreeNode;

import java.util.*;

//#515
public class LargestValueInEachTreeRow {
    public static void main(String[] args) {
        //1,3,2,5,3,null,9
        //1,2,3,null,5,null,4
        //1,2,3
        //1, 2, 3, 4, null, null, 5, 6, null, null, 7
        //5, 5, 5, 5, 5, 5, 5
        //1, null, 2, null, 3, null, 4, null, 5
        //1, 2, null, 3, null, 4, null, 5
        //0, 0, 0, 0, null, null, 0
        //-2147483648, -2147483648, 2147483647
        //-10, -20, -30, -5, -15, null, -25
        //42
        //[]
        TreeNode root = BinaryTreeBuilder.buildTree(Arrays.asList(-2147483648, -2147483648, 2147483647));
        System.out.println(largestValues(root));
    }

    //Using priority queue is an overkill - see https://share.gemini.google/keGanFf1Ur1b
    public static List<Integer> largestValues(TreeNode root) {
        if(root == null)return new ArrayList<>();
        List<Integer> result = new ArrayList<>();
        Deque<TreeNode> dq = new ArrayDeque<>();
        int max;
        dq.offer(root);
        while(!dq.isEmpty()) {
            max = Integer.MIN_VALUE;
            int size = dq.size();
            for(int i=0;i<size;i++) {
                TreeNode node = dq.poll();
                max = Math.max(max,node.val);
                if(node.left != null) {
                    dq.offer(node.left);
                }
                if(node.right != null) {
                    dq.offer(node.right);
                }
            }
            result.add(max);
        }
        return result;
    }
}
