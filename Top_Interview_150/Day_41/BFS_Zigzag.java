package Top_Interview_150.Day_41;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BFS_Zigzag {
    public static class TreeNode {
        int val;
        TreeNode right, left;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        boolean lefttoright = true;

        while (!q.isEmpty()) {
            List<Integer> ans = new ArrayList<>();
            int n = q.size();

            for(int i = 0; i < n; i++){
                TreeNode curr = q.poll();

                if (lefttoright) {
                    ans.add(curr.val);
                } else {
                    ans.add(0, curr.val);
                }

                if(curr.left != null) q.add(curr.left);
                if(curr.right != null) q.add(curr.right);
            }

            result.add(ans);
            lefttoright = !lefttoright;
        }

        return result;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(7);
        root.right.right = new TreeNode(15);

        System.out.println(zigzagLevelOrder(root));
    }
}
