package Top_Interview_150.Day_42;

public class Kth_Small {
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

    public static int p = 0, r = 0;

    public static int kthSmall(TreeNode root, int k) {
        if (root == null)
            return 0;
        kthSmall(root.left, k);
        p++;

        if (p == k) {
            r = root.val;
        }

        kthSmall(root.right, k);
        return r;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(1);
        root.right = new TreeNode(4);
        root.left.right = new TreeNode(2);

        int k = 1;

        System.out.println(kthSmall(root, k));
    }
}
