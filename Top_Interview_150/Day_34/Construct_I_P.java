package Top_Interview_150.Day_34;

import java.util.LinkedList;
import java.util.Queue;

public class Construct_I_P {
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

    public static TreeNode helper(int[] inorder, int[] postorder, int left, int right) {
        if (left > right)
            return null;

        TreeNode root = new TreeNode(postorder[preidx]);
        int intidx = search(inorder, left, right, postorder[preidx]);
        preidx--;

        root.right = helper(inorder, postorder, intidx + 1, right);
        root.left = helper(inorder, postorder, left, intidx - 1);

        return root;
    }

    public static TreeNode buildetree(int[] inorder, int[] postorder) {
        preidx = postorder.length - 1;
        return helper(inorder, postorder, 0, inorder.length - 1);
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
        int[] inorder = { 9, 3, 15, 20, 7 };
        int[] postorder = { 9, 15, 7, 20, 3 };

        TreeNode result = buildetree(inorder, postorder);
        printlevelOrder(result);
    }
}
