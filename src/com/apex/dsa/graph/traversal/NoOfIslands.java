package com.apex.dsa.graph.traversal;

import java.util.ArrayDeque;
import java.util.Deque;

public class NoOfIslands {

        public int numIslands(char[][] grid) {
            if (grid == null || grid.length == 0) return 0;
            int m = grid.length, n = grid[0].length;
            int count = 0;
            for (int r = 0; r < m; r++) {
                for (int c = 0; c < n; c++) {
                    if (grid[r][c] == '1') {
                        count++;
                        dfs(grid, r, c, m, n);
                    }
                }
            }
            return count;
        }

        private void dfs(char[][] grid, int r, int c, int m, int n) {
            if (r < 0 || c < 0 || r >= m || c >= n || grid[r][c] != '1') return;
            grid[r][c] = '0'; // mark visited
            dfs(grid, r + 1, c, m, n);
            dfs(grid, r - 1, c, m, n);
            dfs(grid, r, c + 1, m, n);
            dfs(grid, r, c - 1, m, n);
        }

        private static final int[][] DIRS = {{1,0},{-1,0},{0,1},{0,-1}};

        public int numIslandsStack(char[][] grid) {
            if (grid == null || grid.length == 0) return 0;
            int m = grid.length, n = grid[0].length, count = 0;

            for (int r = 0; r < m; r++) {
                for (int c = 0; c < n; c++) {
                    if (grid[r][c] == '1') {
                        count++;
                        Deque<int[]> stack = new ArrayDeque<>();
                        stack.push(new int[]{r, c});
                        grid[r][c] = '0';
                        while (!stack.isEmpty()) {
                            int[] cur = stack.pop();
                            for (int[] d : DIRS) {
                                int nr = cur[0] + d[0], nc = cur[1] + d[1];
                                if (nr >= 0 && nr < m && nc >= 0 && nc < n && grid[nr][nc] == '1') {
                                    grid[nr][nc] = '0';
                                    stack.push(new int[]{nr, nc});
                                }
                            }
                        }
                    }
                }
            }
            return count;
        }

}
