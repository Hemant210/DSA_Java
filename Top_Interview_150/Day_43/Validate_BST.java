package Top_Interview_150.Day_43;

public class Validate_BST {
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

    public static boolean isvaliddate(TreeNode root) {
        return valid(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private static boolean valid(TreeNode node, int min, int max){
        if(node == null) return true;

        if(node.val <= min || node.val >= max) return false;

        return valid(node.left, min, node.val) &&
               valid(node.right, node.val, max);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(2);
        root.left = new TreeNode(1);
        root.right = new TreeNode(3);
        //root.left.right = new TreeNode(2);


        System.out.println(isvaliddate(root));
    }
}
