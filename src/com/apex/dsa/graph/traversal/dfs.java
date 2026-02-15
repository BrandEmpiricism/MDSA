package com.apex.dsa.graph.traversal;

import java.util.List;

public class dfs {

    static void dfsRecursive(int node, List<List<Integer>> graph){

        System.out.println(node);
        for(Integer neighbour: graph.get(node)){
            dfsRecursive(node, graph);
        }
    }
}
