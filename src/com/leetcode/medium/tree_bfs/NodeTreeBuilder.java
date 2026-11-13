package com.leetcode.medium.tree_bfs;

import java.util.*;

public class NodeTreeBuilder {

    /**
     * Builds a binary tree of Node objects from a level-order list (LeetCode style).
     * All `next` pointers remain null initially.
     *
     * @param values List containing node values and nulls in level order.
     * @return The root Node of the constructed tree.
     */
    public static Node buildTree(List<Integer> values) {
        if (values == null || values.isEmpty() || values.get(0) == null) {
            return null;
        }

        Node root = new Node(values.get(0));
        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);

        int i = 1;
        while (!queue.isEmpty() && i < values.size()) {
            Node current = queue.poll();

            // Set left child
            if (i < values.size()) {
                Integer leftVal = values.get(i++);
                if (leftVal != null) {
                    current.left = new Node(leftVal);
                    queue.offer(current.left);
                }
            }

            // Set right child
            if (i < values.size()) {
                Integer rightVal = values.get(i++);
                if (rightVal != null) {
                    current.right = new Node(rightVal);
                    queue.offer(current.right);
                }
            }
        }

        return root;
    }

    // Helper method to verify the tree structure via level-order traversal
    public static void printLevelOrder(Node root) {
        if (root == null) {
            System.out.println("[]");
            return;
        }

        List<String> output = new ArrayList<>();
        Node leftmost = root;

        while (leftmost != null) {
            Node curr = leftmost;
            Node nextLeftmost = null;

            while (curr != null) {
                output.add(String.valueOf(curr.val));

                if (nextLeftmost == null) {
                    nextLeftmost = (curr.left != null) ? curr.left : curr.right;
                }

                curr = curr.next;
            }

            output.add("#");
            leftmost = nextLeftmost;
        }

        System.out.println("[" + String.join(",", output) + "]");
    }

    public static void main(String[] args) {
        // Example input for LeetCode #116: [1, 2, 3, 4, 5, 6, 7]
        List<Integer> input = Arrays.asList(1, 2, 3, 4, 5, 6, 7);

        Node root = buildTree(input);

        // Verify constructed tree
        printLevelOrder(root);
    }
}
