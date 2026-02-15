package com.apex.dsa.graph.binarytree.binarytree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

public class PostorderTraversal {
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        helper(root, result);
        return result;

    }

    private void helper(TreeNode node, List<Integer> result) {
        if (node == null) return;

        helper(node.left, result);  // Traverse Left
        helper(node.right, result); // Traverse Right
        result.add(node.val);       // Visit Root
    }

    public List<Integer> postorderTraversalIterative(TreeNode root) {
        LinkedList<Integer> result = new LinkedList<>();
        if (root == null) return result;

        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            // addFirst effectively reverses the order (Root-Right-Left becomes Left-Right-Root)
            result.addFirst(node.val);

            if (node.left != null) {
                stack.push(node.left);
            }
            if (node.right != null) {
                stack.push(node.right);
            }
        }
        return result;
    }

    
}
