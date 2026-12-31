package Top_Interview_150.Day_44;

public class Course_schedule {
    public static boolean isCyclicDFS(int src, boolean[] vis, boolean[] recpath, int[][] edges) {
        vis[src] = true;
        recpath[src] = true;

        for (int i = 0; i < edges.length; i++) {
            int v = edges[i][0];
            int u = edges[i][1];

            if (u == src) {
                if (!vis[v]) {
                    if (isCyclicDFS(v, vis, recpath, edges)) {
                        return true;
                    } else if (recpath[v]) {
                        return true;
                    }
                }
            }
        }

        recpath[src] = false;
        return false;
    }

    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        boolean vis[] = new boolean[numCourses];
        boolean recpath[] = new boolean[numCourses];

        for (int i = 0; i < numCourses; i++) {
            if (!vis[i]) {
                if (isCyclicDFS(i, vis, recpath, prerequisites)) {
                    return false;
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {
        int numCourses = 2;
        int prerequisites[][] = { { 1, 0 }, { 0, 1 } };

        System.out.println(canFinish(numCourses, prerequisites));
    }
}
