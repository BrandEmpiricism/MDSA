package com.apex.dsa.graph.binarytree.binarytree;
//https://leetcode.com/problems/binary-tree-inorder-traversal/
//Root → Left → Right.

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class InorderTraversal {

    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        helper(root, result);
        return result;

    }
    private void helper(TreeNode root, List<Integer> result) {
        // Base Case: If the node is null, we've reached the end of a branch
        if (root == null) {
            return;
        }

        // 1. Traverse Left
        helper(root.left, result);

        // 2. Visit Root (add to list)
        result.add(root.val);

        // 3. Traverse Right
        helper(root.right, result);
    }

    public static void main(String[] args) {
        // 1. Construct the Tree:
        //      1
        //       \
        //        2
        //       /
        //      3
        TreeNode root = new TreeNode(1);
        root.right = new TreeNode(2);
        root.right.left = new TreeNode(3);

        // 2. Initialize Solution
        InorderTraversal sol = new InorderTraversal();

        // 3. Get Result
        List<Integer> result = sol.inorderTraversal(root);
        List<Integer> result2 = sol.inorderTraversalIterative(root);

        // 4. Print and Verify
        // Expected Output: [1, 3, 2]
        System.out.println("Inorder Traversal Result: " + result);
        System.out.println("Inorder Traversal Result: " + result2);
    }

    public List<Integer> inorderTraversalIterative(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();
        TreeNode current = root;

        while (current != null || !stack.isEmpty()) {
            // Keep going left until we hit a null
            while (current != null) {
                stack.push(current);
                current = current.left;
            }

            // At this point, current is null, so we pop from stack
            current = stack.pop();
            result.add(current.val); // Add the "root"

            // Now move to the right subtree
            current = current.right;
        }

        return result;
    }
}





