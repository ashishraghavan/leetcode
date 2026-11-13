package com.leetcode.medium.tree_bfs;

import com.leetcode.medium.tree_dfs.BinaryTreeBuilder;
import com.leetcode.medium.tree_dfs.TreeNode;

import java.util.*;

//#103
public class BinaryTreeZigzagLevelOrderTraversal {
    public static void main(String[] args) {
        //Arrays.asList(3,9,20,null,null,15,7)
        //Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15)
        //Arrays.asList(0, -10, 10, -20, 0, null, 100)
        TreeNode root = BinaryTreeBuilder.buildTree(Arrays.asList(0, -10, 10, -20, 0, null, 100));
        System.out.println(zigzagLevelOrder(root));
    }

    //[[3],[20,9],[15,7]]
    //Very similar to leetcode #102 but use LinkedList<Integer> instead of List<Integer> to build the subList.
    //if flag leftToRight is true, use subList.addLast(node.val) [as it is normally]
    //else use subList.addFirst(node.val) [reverse] - this works because addFirst will add all node values to the beginning of the list
    //effectively working as a reverse!!
    public static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        boolean leftToRight = true;
        if(root==null)return new ArrayList<>();
        //Deque<TreeNode> dq = new ArrayDeque<>();
        Deque<TreeNode> dq = new ArrayDeque<>();
        List<List<Integer>> result = new ArrayList<>();
        dq.offer(root);
        while(!dq.isEmpty()) {
            int size = dq.size();
            LinkedList<Integer> subList = new LinkedList<>();
            for(int i=0;i<size;i++) {
                TreeNode node = dq.poll();
                if(leftToRight) {
                    subList.addLast(node.val);
                } else {
                    subList.addFirst(node.val);
                }
                //subList.add(node.val);
                if(node.left != null) {
                    dq.offer(node.left);
                }
                if(node.right != null) {
                    dq.offer(node.right);
                }
            }
            result.add(subList);
            leftToRight = !(leftToRight);
        }
        return result;
    }
}
