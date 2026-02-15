package com.apex.dsa.graph.binarytree.binarytree;
//https://leetcode.com/problems/sum-root-to-leaf-numbers/description/

public class sumRootToNode {
    public int sumNumbers(TreeNode root) {
        return dfs(root, 0);
    }

    // curr represents the accumulated value calculated so far
    private int dfs(TreeNode node, int curr) {
        if (node == null) return 0;

        // Build the number along the path
        curr = curr * 10 + node.val;

        // Leaf: contribute the number
        if (node.left == null && node.right == null) {
            return curr;
        }

        // Sum from both sides
        return dfs(node.left, curr) + dfs(node.right, curr);
    }

}



