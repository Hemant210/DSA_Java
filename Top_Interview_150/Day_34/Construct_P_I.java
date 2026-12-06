package Top_Interview_150.Day_34;

import java.util.LinkedList;
import java.util.Queue;

public class Construct_P_I {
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

    private static int preidx = 0;

    private static int search(int[] inorder, int left, int right, int val) {
        for (int i = left; i <= right; i++) {
            if (inorder[i] == val) {
                return i;
            }
        }

        return -1;
    }

    public static TreeNode helper(int[] preorder, int[] inorder, int left, int right) {
        if (left > right)
            return null;

        TreeNode root = new TreeNode(preorder[preidx]);
        int intidx = search(inorder, left, right, preorder[preidx]);
        preidx++;

        root.left = helper(preorder, inorder, left, intidx - 1);
        root.right = helper(preorder, inorder, intidx + 1, right);

        return root;
    }

    public static TreeNode buildetree(int[] preorder, int[] inorder) {
        return helper(preorder, inorder, 0, inorder.length - 1);
    }

    public static void printlevelOrder(TreeNode node) {
        if (node == null)
            return;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(node);

        while (!q.isEmpty()) {
            TreeNode curr = q.poll();

            if (curr == null) {
                System.out.print("null ");
                continue;
            }

            System.out.print(curr.val + " ");

            // Offer children even if they are null
            q.offer(curr.left);
            q.offer(curr.right);
        }
    }

    public static void main(String[] args) {
        int[] preorder = { 3, 9, 20, 15, 7 };
        int[] inorder = { 9, 3, 15, 20, 7 };

        TreeNode result = buildetree(preorder, inorder);
        printlevelOrder(result);
    }
}
