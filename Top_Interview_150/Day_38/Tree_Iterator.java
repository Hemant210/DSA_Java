package Top_Interview_150.Day_38;

import java.util.Stack;

public class Tree_Iterator {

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

    public static class BSTIterator {
        private Stack<TreeNode> order = new Stack<>();

        public BSTIterator(TreeNode root) {
            partialInorder(root);
        }

        private void partialInorder(TreeNode node) {
            while (node != null) {
                order.push(node);
                node = node.left;
            }
        }

        public int next() {
            TreeNode tmp = order.pop();
            partialInorder(tmp.right);
            return tmp.val;
        }

        public boolean hasNext() {
            return !order.isEmpty();
        }
    }

    public static void main(String[] args) {
        // Construct the valid BST from LeetCode Example 1: [7, 3, 15, null, null, 9,
        // 20]
        TreeNode root = new TreeNode(7);
        root.left = new TreeNode(3);
        root.right = new TreeNode(15);
        root.right.left = new TreeNode(9);
        root.right.right = new TreeNode(20);

        BSTIterator iterator = new BSTIterator(root);

        System.out.println("next(): " + iterator.next()); // returns 3
        System.out.println("next(): " + iterator.next()); // returns 7
        System.out.println("hasNext(): " + iterator.hasNext()); // returns true
        System.out.println("next(): " + iterator.next()); // returns 9
        System.out.println("hasNext(): " + iterator.hasNext()); // returns true
        System.out.println("next(): " + iterator.next()); // returns 15
        System.out.println("hasNext(): " + iterator.hasNext()); // returns true
        System.out.println("next(): " + iterator.next()); // returns 20
        System.out.println("hasNext(): " + iterator.hasNext()); // returns false
    }
}
