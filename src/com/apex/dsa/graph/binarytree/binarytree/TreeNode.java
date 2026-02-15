package com.apex.dsa.graph.binarytree.binarytree;

public class TreeNode {

        int val;
        com.apex.dsa.graph.binarytree.binarytree.TreeNode left;
        com.apex.dsa.graph.binarytree.binarytree.TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, com.apex.dsa.graph.binarytree.binarytree.TreeNode left, com.apex.dsa.graph.binarytree.binarytree.TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }

}
