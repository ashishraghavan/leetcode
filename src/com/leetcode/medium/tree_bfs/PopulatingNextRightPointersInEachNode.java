package com.leetcode.medium.tree_bfs;

import com.leetcode.medium.tree_dfs.TreeNode;

import java.util.*;

//#116
public class PopulatingNextRightPointersInEachNode {
    public static void main(String[] args) {
        //1,2,3,4,5,6,7
        //Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31)
        //Arrays.asList(-1000, 0, 1000, -999, -1, 1, 999)
        //Arrays.asList(-1, -2, -3, -4, -5, -6, -7)
        //Arrays.asList(0, 0, 0)
        //Arrays.asList(5, 5, 5, 5, 5, 5, 5)
        //Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15)
        //Arrays.asList(1, 2, 3)
        //Arrays.asList(1)
        //Arrays.asList()
        Node root = NodeTreeBuilder.buildTree(Arrays.asList());
        Node updRoot = connect(root);
        if(updRoot != null) {
            NodeTreeBuilder.printLevelOrder(updRoot);
        }
    }

    public static Node connect(Node root) {
        if(root==null)return null;
        Node updRoot = root;
        Queue<Node> dq = new ArrayDeque<>();
        dq.offer(root);
        while(!dq.isEmpty()) {
            Node prev = null;
            Node curr = null;
            int size = dq.size();
            for(int i=0;i<size;i++) {
                curr = dq.poll();
                if(prev != null) {
                    prev.next = curr;
                }
                prev = curr;
                if(curr.left != null) {
                    dq.offer(curr.left);
                }
                if(curr.right != null) {
                    dq.offer(curr.right);
                }
            }
            curr.next = null;
        }
        return updRoot;
    }
}
