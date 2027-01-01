package Top_Interview_150.Day_45;

import java.util.ArrayList;

public class Cycle_directed {
    // Time Complexity: O(V + E) & Space Complexity: O(V)
    public static boolean isCycle_DFS(
            int curr,
            boolean[] vis,
            boolean[] recpath,
            ArrayList<ArrayList<Integer>> adj) {
        vis[curr] = true;
        recpath[curr] = true;

        for (int v : adj.get(curr)) {
            if (!vis[v]) {
                if (isCycle_DFS(v, vis, recpath, adj)) {
                    return true;
                }
            } else if (recpath[v]) {
                return true;
            }
        }

        recpath[curr] = false;
        return false;
    }

    public static boolean isCycle(int V, ArrayList<ArrayList<Integer>> adj) {
        boolean[] vis = new boolean[V];
        boolean[] recpath = new boolean[V];

        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                if (isCycle_DFS(i, vis, recpath, adj)) {
                    return true;
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {
        int V = 4; // Number of vertices

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        adj.get(0).add(1);
        adj.get(1).add(2);
        adj.get(2).add(3);
        adj.get(3).add(1);

        if (isCycle(V, adj)) {
            System.out.println("Cycle Detected.");
        } else {
            System.out.println("No Cycle");
        }
    }
}
