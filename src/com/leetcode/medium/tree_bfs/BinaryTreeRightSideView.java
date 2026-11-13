package com.leetcode.medium.tree_bfs;

import com.leetcode.medium.tree_dfs.BinaryTreeBuilder;
import com.leetcode.medium.tree_dfs.TreeNode;

import java.util.*;

//#199
public class BinaryTreeRightSideView {
    public static void main(String[] args) {
        //1,2,3,null,5,null,4
        //1,2,3,4,null,null,null,5
        //1,null,3
        TreeNode root = BinaryTreeBuilder.buildTree(Arrays.asList(1,2,3,null,5,null,4));
        System.out.println(rightSideView(root));
    }

    //very similar to leetcode #102 but we want only the last element at each level i.e. if the tree is 1,2,3 - 1 is root with 2 as left
    //child and 3 as right child, we only want the root value & the right child of the root - [1,3]. For this, we can check if we have
    //reached the end of the deque - and if yes, we add the value corresponding to this node into the final result list.
    public static List<Integer> rightSideView(TreeNode root) {
        if(root==null)return new ArrayList<>();
        //Deque<TreeNode> dq = new ArrayDeque<>();
        //Use below to initialize a queue!!![unsure ]
        Queue<TreeNode> dq = new ArrayDeque<>();
        List<Integer> result = new ArrayList<>();
        dq.offer(root);
        //int right = -101;
        while(!dq.isEmpty()) {
            int size = dq.size();
            for(int i=0;i<size;i++) {
                TreeNode node = dq.poll();
                if(i == size-1) {
                    result.add(node.val);
                }
                if(node.left != null) {
                    dq.offer(node.left);
                }
                if(node.right != null) {
                    dq.offer(node.right);
                }
            }
        }
        return result;
    }
}
