package com.apex.dsa.graph.traversal;

import java.util.ArrayDeque;
import java.util.Deque;

public class FloodFill {

        public int[][] floodFill(int[][] image, int sr, int sc, int newColor) {
            int original = image[sr][sc];
            if (original == newColor) return image; // No-op guard
            dfs(image, sr, sc, original, newColor);
            return image;
        }

        private void dfs(int[][] img, int r, int c, int original, int newColor) {
            int rows = img.length, cols = img[0].length;

            // bounds + color check
            if (r < 0 || c < 0 || r >= rows || c >= cols || img[r][c] != original) return;

            // mark / paint
            img[r][c] = newColor;

            // 4-directional neighbors
            dfs(img, r + 1, c, original, newColor);
            dfs(img, r - 1, c, original, newColor);
            dfs(img, r, c + 1, original, newColor);
            dfs(img, r, c - 1, original, newColor);
        }


    public int[][] floodFillIterative(int[][] image, int sr, int sc, int newColor) {
        int rows = image.length, cols = image[0].length;
        int original = image[sr][sc];
        if (original == newColor) return image;

        Deque<int[]> stack = new ArrayDeque<>();
        stack.push(new int[]{sr, sc});

        while (!stack.isEmpty()) {
            int[] cell = stack.pop();
            int r = cell[0], c = cell[1];

            // bounds + color check
            if (r < 0 || c < 0 || r >= rows || c >= cols) continue;
            if (image[r][c] != original) continue;

            // mark / paint
            image[r][c] = newColor;

            // push 4-directional neighbors
            stack.push(new int[]{r + 1, c});
            stack.push(new int[]{r - 1, c});
            stack.push(new int[]{r, c + 1});
            stack.push(new int[]{r, c - 1});
        }

        return image;
    }



}
