package com.apex.dsa.graph.binarytree.binarytree;

import java.util.ArrayList;
import java.util.List;

public class PathSumII {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {

        List<List<Integer>> res = new ArrayList<>();
        dfs(root, targetSum, new ArrayList<>(), res);
        return res;


    }


    private void dfs(TreeNode node, int remaining, List<Integer> path, List<List<Integer>> res) {
        if (node == null) return;

        // Choose
        path.add(node.val);
        remaining -= node.val;

        // Leaf check + sum check
        if (node.left == null && node.right == null && remaining == 0) {
            res.add(new ArrayList<>(path)); // add a COPY
        } else {
            // Explore
            dfs(node.left, remaining, path, res);
            dfs(node.right, remaining, path, res);
        }

        // Un-choose (backtrack)
        path.remove(path.size() - 1);
    }


}
