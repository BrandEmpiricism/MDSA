package com.apex.dsa.graph.binarytree.binarytree;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class PreorderTraversal {
    public List<Integer> preorderTraversalIterative(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;

        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            result.add(node.val); // Visit Root

            // Push Right child first so that Left is processed first (LIFO)
            if (node.right != null) stack.push(node.right);
            if (node.left != null) stack.push(node.left);
        }

        return result;

    }
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        helper(root, result);
        return result;
    }
    private void helper(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }
        // 1. Visit Root
        result.add(node.val);
        // 2. Traverse Left
        helper(node.left, result);
        // 3. Traverse Right
        helper(node.right, result);
    }

    public List<Integer> preorderTraversalMorris(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        TreeNode current = root;

        while (current != null) {
            if (current.left == null) {
                // No left child, so visit this node and move right
                result.add(current.val);
                current = current.right;
            } else {
                // Find the inorder predecessor (rightmost node in left subtree)
                TreeNode predecessor = current.left;
                while (predecessor.right != null && predecessor.right != current) {
                    predecessor = predecessor.right;
                }

                if (predecessor.right == null) {
                    // Create a temporary thread back to current
                    result.add(current.val); // Visit root BEFORE going left
                    predecessor.right = current;
                    current = current.left;
                } else {
                    // Thread already exists, meaning we finished the left subtree
                    predecessor.right = null; // Cut the thread to restore tree
                    current = current.right;
                }
            }
        }
        return result;

    }

}

//class TreeNode {
//    int val;
//    TreeNode left;
//    TreeNode right;
//    TreeNode(int val) { this.val = val; }
//    TreeNode(int val, TreeNode left, TreeNode right) {
//        this.val = val;
//        this.left = left;
//        this.right = right;
//    }
//}
