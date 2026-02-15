package com.apex.dsa.graph.binarytree.binarytree;

import java.util.ArrayDeque;
import java.util.Deque;

public class SumRootToNodeIterative
{
    public int sumNumbers(TreeNode root) {
        if (root == null) return 0;

        Deque<Pair> stack = new ArrayDeque<>();
        stack.push(new Pair(root, 0));
        int total = 0;

        while (!stack.isEmpty()) {
            Pair p = stack.pop();
            TreeNode node = p.node;
            int curr = p.curr * 10 + node.val;

            if (node.left == null && node.right == null) {
                total += curr;
            } else {
                if (node.right != null) stack.push(new Pair(node.right, curr));
                if (node.left != null)  stack.push(new Pair(node.left, curr));
            }
        }
        return total;
    }

    private static class Pair {
        TreeNode node;
        int curr;
        Pair(TreeNode n, int c) { node = n; curr = c; }
    }
}
