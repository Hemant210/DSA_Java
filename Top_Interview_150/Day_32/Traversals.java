package Top_Interview_150.Day_32;

import java.util.LinkedList;
import java.util.Queue;

public class Traversals {
    static class Node {
        int data;
        Node left, right;

        Node(int d) {
            data = d;
            left = right = null;
        }
    }

    static int idx = -1;

    public static Node preorder_traversal(int[] preorder) {
        idx++;

        if (preorder[idx] == -1) {
            return null;
        }

        Node root = new Node(preorder[idx]);

        root.left = preorder_traversal(preorder);
        root.right = preorder_traversal(preorder);
        return root;
    }

    public static void inorder_traversal(Node root) {
        if (root == null) {
            return;
        }

        inorder_traversal(root.left);
        System.out.println(root.data + " ");
        inorder_traversal(root.right);
    }

    public static void postorder_traversal(Node root) {
        if (root == null) {
            return;
        }

        postorder_traversal(root.left);
        postorder_traversal(root.right);
        System.out.println(root.data + " ");
    }

    public static void levelorder(Node root){
        if(root == null) return ;
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);

        while (q.size() > 0) {
            Node curr = q.peek();
            q.remove();

            if (curr == null) {
                if (!q.isEmpty()) {
                    System.out.println(" ");
                    q.add(null);
                    continue;
                } else {
                    break;
                }
            }
            
            System.out.println(curr.data + " ");

            if (curr.left != null) {
                q.add(curr.left);
            }

            if (curr.right != null) {
                q.add(curr.right);
            }
        }

        System.out.println();
    }

    public static void main(String[] args) {
        // --> Binary tree
        //       1
        //      / \
        //     2   3
        //    / \   \
        //   4   5   6
        int[] preorder = { 1, 2, -1, -1, 3, 4, -1, -1, 5, -1, -1 };

        System.out.println("Inorder traversals :- ");

        Node root = preorder_traversal(preorder);
        inorder_traversal(root);

        System.out.println("Preorder traversals :- ");
        System.out.println(root.data);
        System.out.println(root.left.data);
        System.out.println(root.right.data);

        System.out.println("Postorder traversals :- ");
        postorder_traversal(root);

        System.out.println("Level order traversals :- ");
        levelorder(root);
    }
}
