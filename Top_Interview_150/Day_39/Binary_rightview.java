package Top_Interview_150.Day_39;

import java.util.ArrayList;
import java.util.List;

public class Binary_rightview {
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

    public static List<Integer> rightSideview(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        rightview(root, res, 0);
        return res;
    }

    public static void rightview(TreeNode curr, List<Integer> result, int currpath) {
        if (curr == null) {
            return;
        }

        if (currpath == result.size()) {
            result.add(curr.val);
        }

        rightview(curr.right, result, currpath + 1);
        rightview(curr.left, result, currpath + 1);
    }

    public static void main(String[] args) {
                // Example 1: Standard LeetCode test case [1, 2, 3, null, 5, null, 4]
        //       1
        //      / \
        //     2   3
        //      \   \
        //       5   4
        TreeNode root1 = new TreeNode(1);
        root1.left = new TreeNode(2);
        root1.right = new TreeNode(3);
        root1.left.right = new TreeNode(5);
        root1.right.right = new TreeNode(4);

        System.out.println("Test Case 1 Right Side View: " + rightSideview(root1)); // Expected: [1, 3, 4]

        // Example 2: Deeper left subtree visible from the right [1, 2, 3, 4]
        //       1
        //      / \
        //     2   3
        //    /
        //   4
        TreeNode root2 = new TreeNode(1, new TreeNode(2, new TreeNode(4), null), new TreeNode(3));
        System.out.println("Test Case 2 Right Side View: " + rightSideview(root2)); // Expected: [1, 3, 4]

        // Example 3: Empty tree []
        TreeNode root3 = null;
        System.out.println("Test Case 3 Right Side View: " + rightSideview(root3)); // Expected: []
    }
}
