package com.apex.dsa.heap;

public class ArrayRepOfBST {

        String[] tree;
        int size;

        public ArrayRepOfBST(int capacity) {
            tree = new String[capacity];
            size = 0;
        }

        // Insert a node at the next available position
        public void insert(String value) {
            if (size >= tree.length) {
                System.out.println("Tree is full");
                return;
            }
            tree[size] = value;
            size++;
        }

        // Get left child of node at index i
        public String getLeftChild(int i) {
            int leftIndex = 2 * i + 1;
            if (leftIndex < size) {
                return tree[leftIndex];
            }
            return null;
        }

        // Get right child of node at index i
        public String getRightChild(int i) {
            int rightIndex = 2 * i + 2;
            if (rightIndex < size) {
                return tree[rightIndex];
            }
            return null;
        }

        // Get parent of node at index i
        public String getParent(int i) {
            if (i == 0 || i >= size) {
                return null;
            }
            int parentIndex = (i - 1) / 2;
            return tree[parentIndex];
        }

        // Display the tree as an array
        public void displayTree() {
            for (int i = 0; i < size; i++) {
                System.out.print(tree[i] + " ");
            }
            System.out.println();
        }

        public static void main(String[] args) {
            ArrayRepOfBST bt = new ArrayRepOfBST(10);
            bt.insert("A");
            bt.insert("B");
            bt.insert("C");
            bt.insert("D");
            bt.insert("E");
            bt.insert("F");

            bt.displayTree();

            System.out.println("Left child of B: " + bt.getLeftChild(1));
            System.out.println("Right child of B: " + bt.getRightChild(1));
            System.out.println("Parent of E: " + bt.getParent(4));
        }


}
