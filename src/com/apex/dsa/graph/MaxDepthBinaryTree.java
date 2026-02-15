package com.apex.dsa.graph;
//https://leetcode.com/problems/maximum-depth-of-binary-tree/description/

public class MaxDepthBinaryTree {
    public int maxDepth(TreeNode root) {
        // Base case: empty tree has depth 0
        if (root == null) {
            return 0;
        }

        // Recursively find the depth of left and right subtrees
        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);

        // Current depth = 1 (this node) + max of left/right depths
        return 1 + Math.max(leftDepth, rightDepth);
    }

}
