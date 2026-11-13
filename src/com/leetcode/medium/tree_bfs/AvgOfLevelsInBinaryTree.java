package com.leetcode.medium.tree_bfs;

import com.leetcode.medium.tree_dfs.BinaryTreeBuilder;
import com.leetcode.medium.tree_dfs.TreeNode;

import java.util.*;

public class AvgOfLevelsInBinaryTree {
    public static void main(String[] args) {
        //3,9,20,null,null,15,7
        //3,9,20,15,7
        //2147483647,2147483647,2147483647
        TreeNode root = BinaryTreeBuilder.buildTree(Arrays.asList(2147483647,2147483647,2147483647));
        System.out.println(averageOfLevels(root));
    }

    public static List<Double> averageOfLevels(TreeNode root) {
        if(root==null)return new ArrayList<>();
        Queue<TreeNode> dq = new ArrayDeque<>();
        List<Double> result = new ArrayList<>();
        dq.offer(root);
        while(!dq.isEmpty()) {
            int size = dq.size();
            long sum = 0;
            for(int i=0;i<size;i++) {
                TreeNode node = dq.poll();
                sum += node.val;
                if(node.left != null) {
                    dq.offer(node.left);
                }
                if(node.right != null) {
                    dq.offer(node.right);
                }
            }
            result.add((double)sum/size);
        }
        return result;
    }
}
