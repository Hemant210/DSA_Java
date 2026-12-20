package Top_Interview_150.Day_42;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


public class Nodedistance_K {
    public static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int x) {
            val = x;
        }
    }

    static List<Integer> ans = new ArrayList<>();
    static HashMap<TreeNode, TreeNode> child = new HashMap<>();
    static Set<TreeNode> visit = new HashSet<>();

    private static List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        find_parent(root);
        depthfirst(target, k);
        return ans;
    }

    private static void find_parent(TreeNode node) {
        if (node == null)
            return;

        if (node.left != null) {
            child.put(node.left, node);
            find_parent(node.left);
        }

        if (node.right != null) {
            child.put(node.right, node);
            find_parent(node.right);
        }
    }

    private static void depthfirst(TreeNode node, int k) {
        if (node == null || visit.contains(node)) {
            return;
        }

        visit.add(node);
        if (k == 0) {
            ans.add(node.val);
            return;
        }

        depthfirst(node.left, k - 1);
        depthfirst(node.right, k - 1);
        depthfirst(child.get(node), k - 1);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(5);
        root.right = new TreeNode(1);

        root.left.left = new TreeNode(6);
        root.left.right = new TreeNode(2);
        root.right.left = new TreeNode(0);
        root.right.right = new TreeNode(8);

        root.left.right.left = new TreeNode(7);
        root.left.right.right = new TreeNode(4);

        TreeNode target = root.left; // Node with value 5
        int k = 2;

        List<Integer> ans = distanceK(root, target, k);
        System.out.println("Output :- " + ans);
    }

}
