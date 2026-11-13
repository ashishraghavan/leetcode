package com.leetcode.medium.tree_bfs;

import com.leetcode.medium.tree_dfs.BinaryTreeBuilder;
import com.leetcode.medium.tree_dfs.TreeNode;

import java.util.*;

//#102
public class BinaryTreeLevelOrderTraversal {
    public static void main(String[] args) {
        //Arrays.asList(3,9,20,null,null,15,7)
        //Arrays.asList(1, 2, 3, 4, 5, 6, 7)
        //Arrays.asList(1, 2, null, 3, null, 4, null, 5)
        //Arrays.asList(1, null, 2, null, 3, null, 4, null, 5)
        //Arrays.asList(1, 2, 3, 4, null, null, 5, 6, null, null, 7)
        //Arrays.asList(0, -10, 10, -20, 0, null, 100)
        //Arrays.asList(1, null, 2)
        TreeNode root = BinaryTreeBuilder.buildTree(Arrays.asList(1, null, 2));
        System.out.println(levelOrder(root));
    }

    //[[3],[9,20],[15,7]]
    public static List<List<Integer>> levelOrder(TreeNode root) {
        //DO NOT RETURN IMMUTBALE LIST!!!
        //if(root==null)return Collections.emptyList();
        //return mutable list
        if(root==null)return new ArrayList<>();
        //Deque<TreeNode> dq = new ArrayDeque<>();
        //Use below to initialize a queue!!![unsure ]
        Queue<TreeNode> dq = new ArrayDeque<>();
        List<List<Integer>> result = new ArrayList<>();
        dq.offer(root);
        while(!dq.isEmpty()) {
            int size = dq.size();
            List<Integer> subList = new ArrayList<>(size);
            for(int i=0;i<size;i++) {
                TreeNode node = dq.poll();
                subList.add(node.val);
                if(node.left != null) {
                    dq.offer(node.left);
                }
                if(node.right != null) {
                    dq.offer(node.right);
                }
            }
            result.add(subList);
        }
        return result;
    }
}
