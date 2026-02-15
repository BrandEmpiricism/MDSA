package com.apex.dsa.graph.binarytree.binarytree;

/**
 * We can use a helper method
 * However if we recalculate the target sum we can reuse hasPath method
 */
public class PathSum {


    public boolean hasPathSum(TreeNode root, int targetSum) {
        // BASE CASE 1: If the node is null, no path exists.
        if (root == null) {
            return false;
        }

        // BASE CASE 2: Check if we are at a leaf node.
        // A leaf node has no left or right children.
        if (root.left == null && root.right == null) {
            // If the current node's value equals the remaining targetSum,
            // we found a valid path.
            return targetSum == root.val;
        }

        // RECURSIVE STEP:
        // Subtract the current node's value from targetSum and
        // recursively check the left and right subtrees.
        // We use OR (||) because we only need ONE valid path to return true.
        int remainingSum = targetSum - root.val;

        // We are not using a helper method. So we need to pass targetsum which is remaining
        return hasPathSum(root.left, remainingSum) ||
                hasPathSum(root.right, remainingSum);
    }
}
