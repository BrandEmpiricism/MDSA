package com.apex.dsa.graph.binarytree.binarytree;

public class SumRootToNodeBinary {

    public int sumRootToLeaf(TreeNode root) {
        return dfs(root,0);
    }

    // curr represents the accumulated value calculated so far
    private int dfs(TreeNode node, int curr) {
        if (node == null) return 0;

        // Build the binary number along the path
        // curr << 1 is bit manipulation  for x 2 since it shifts 1
        // node.val  takes of most significant bit
        curr = (curr << 1) | node.val;

        // If leaf, contribute the full path number
        if (node.left == null && node.right == null) {
            return curr;
        }

        // Sum from both subtrees
        return dfs(node.left, curr) + dfs(node.right, curr);
    }

}
