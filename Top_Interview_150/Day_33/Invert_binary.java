package Top_Interview_150.Day_33;

import java.util.LinkedList;
import java.util.Queue;

public class Invert_binary {
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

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

    public static TreeNode invert(TreeNode root) {
        if (root == null) {
            return null;
        }

        TreeNode left = invert(root.left);
        root.left = invert(root.right);
        root.right = left;
        return root;
    }

    public static void printlevelOrder(TreeNode node) {
        if (node == null)
            return;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(node);

        while (!q.isEmpty()) {
            TreeNode curr = q.poll();
            System.out.println(curr.val + " ");
            if (curr.left != null) {
                q.offer(curr.left);
            } 

            if (curr.right != null) {
                q.offer(curr.right);
            }
        }
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2, new TreeNode(1), new TreeNode(3));
        root.right = new TreeNode(7, new TreeNode(6), new TreeNode(9));

        TreeNode res = invert(root);

        printlevelOrder(res);
    }
}
