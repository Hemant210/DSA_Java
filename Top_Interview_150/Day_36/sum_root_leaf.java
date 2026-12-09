package Top_Interview_150.Day_36;

public class sum_root_leaf {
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

    public static int sum = 0;
    public static int sumNumbers(TreeNode root){
        helper(root, 0);
        return sum;
    }

    public static void helper(TreeNode node, int path){
        if(node == null) return;

        path = path * 10 + node.val;

        if (node.left == null && node.right == null) {
            sum += path;
        }

        helper(node.left, path);
        helper(node.right, path);
    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(9);
        root.right = new TreeNode(0);
        root.left.left = new TreeNode(5);
        root.left.right = new TreeNode(1);
    
        System.out.println(sumNumbers(root));
    }

}
