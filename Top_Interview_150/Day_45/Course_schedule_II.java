package Top_Interview_150.Day_45;

import java.util.*;

public class Course_schedule_II {
    // Time Complexity: O(V + E) & Space Complexity: O(V)
    public static boolean iscycleDFS(int src, boolean[] vis, boolean[] recpath, int[][] edges) {
        vis[src] = true;
        recpath[src] = true;

        for (int i = 0; i < edges.length; i++) {
            int v = edges[i][0];
            int u = edges[i][1];

            if (src == u) {
                if (!vis[v]) {
                    if (iscycleDFS(v, vis, recpath, edges))
                        return true;
                } else if (recpath[v]) // Back -Track
                    return true;
            }
        }

        recpath[src] = false;
        return false;
    }

    public static void topoOrder(int src, boolean[] vis, Stack<Integer> s, int[][] edges) {
        vis[src] = true;

        for (int i = 0; i < edges.length; i++) {
            int v = edges[i][0];
            int u = edges[i][1];

            if (src == u) {
                if (!vis[v]) {
                    topoOrder(v, vis, s, edges);
                }
            }
        }

        s.push(src);
    }

    public static int[] findorder(int numcourses, int[][] prerequisites) {
        boolean[] vis = new boolean[numcourses];
        boolean[] recpath = new boolean[numcourses];

        for (int i = 0; i < numcourses; i++) {
            if (!vis[i]) {
                if (iscycleDFS(i, vis, recpath, prerequisites)) {
                    return new int[0];
                }
            }
        }

        // Topological sort
        Stack<Integer> s = new Stack<>();
        Arrays.fill(vis, false);

        for (int i = 0; i < numcourses; i++) {
            if (!vis[i]) {
                topoOrder(i, vis, s, prerequisites);
            }
        }

        int[] ans = new int[numcourses];
        int index = 0;

        while (!s.isEmpty()) {
            ans[index] = s.pop();
            index++;
        }

        return ans;
    }

    public static void main(String[] args) {
        int numCourses = 4;
        int prerequisites[][] = { { 1, 0 }, { 2, 0 }, { 3, 1 }, { 3, 2 } };

        int res[] = findorder(numCourses, prerequisites);
        System.out.println(Arrays.toString(res));
    }
}
