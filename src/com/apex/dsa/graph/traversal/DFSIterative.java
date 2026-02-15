package com.apex.dsa.graph.traversal;

import java.util.*;

public class DFSIterative {
    static void dfsIterative(int start, List<List<Integer>> graph) {
        int n = graph.size();
        boolean[] visited = new boolean[n];
        Deque<Integer> stack = new ArrayDeque<>();

        stack.push(start);

        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (visited[node]) continue;

            visited[node] = true;
            System.out.println(node); // process on first visit (preorder)

            // Push neighbors in reverse (optional) so that lower-indexed neighbors
            // are processed first (to mimic typical recursive order if adjacency is sorted)
            List<Integer> neighbors = graph.get(node);
            for (int i = neighbors.size() - 1; i >= 0; i--) {
                int nei = neighbors.get(i);
                if (!visited[nei]) {
                    stack.push(nei);
                }
            }
        }
    }

    // If the graph may be disconnected and you want full coverage:
    static void dfsFull(List<List<Integer>> graph) {
        int n = graph.size();
        boolean[] visited = new boolean[n];
        for (int start = 0; start < n; start++) {
            if (visited[start]) continue;
            Deque<Integer> stack = new ArrayDeque<>();
            stack.push(start);
            while (!stack.isEmpty()) {
                int node = stack.pop();
                if (visited[node]) continue;
                visited[node] = true;
                System.out.println(node);
                List<Integer> neighbors = graph.get(node);
                for (int i = neighbors.size() - 1; i >= 0; i--) {
                    int nei = neighbors.get(i);
                    if (!visited[nei]) stack.push(nei);
                }
            }
        }
    }
}
