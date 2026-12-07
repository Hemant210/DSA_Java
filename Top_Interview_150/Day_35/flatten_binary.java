package Top_Interview_150.Day_35;

import java.util.LinkedList;
import java.util.Queue;

public class flatten_binary {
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

    private static TreeNode nextright = null;

    public static void flatten(TreeNode root) {
        if (root == null)
            return;

        flatten(root.right);
        flatten(root.left);

        root.left = null;
        root.right = nextright;
        nextright = root;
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

        System.out.println("null");
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2, new TreeNode(3), new TreeNode(4));
        root.right = new TreeNode(4, new TreeNode(6), null);

        nextright = null;
        flatten(root);
        printlevelOrder(root);
    }
}
