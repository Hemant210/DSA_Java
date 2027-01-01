package Top_Interview_150.Day_45;

import java.util.ArrayList;
import java.util.Stack;

public class Topological_sort {
    // Time Complexity: O(V + E) & Space Complexity: O(V)
    public static void DFS(int curr, boolean[] vis, ArrayList<ArrayList<Integer>> adj, Stack<Integer> s) {
        vis[curr] = true;

        for (int v : adj.get(curr)) {
            if (!vis[v]) {
                DFS(v, vis, adj, s);
            }
        }

        // Push in Stack after visit all neighbours
        s.push(curr);
    }

    public static void topo_sort(int V, ArrayList<ArrayList<Integer>> adj) {
        boolean[] vis = new boolean[V];
        Stack<Integer> s = new Stack<>();

        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                DFS(i, vis, adj, s);
            }
        }

        while (!s.isEmpty()) {
            System.out.println(s.pop() + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {
        int V = 6;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        adj.get(3).add(1);
        adj.get(2).add(3);
        adj.get(4).add(0);
        adj.get(4).add(1);
        adj.get(5).add(0);
        adj.get(5).add(3);

        topo_sort(V, adj);
    }
}
