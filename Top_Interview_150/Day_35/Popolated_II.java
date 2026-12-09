package Top_Interview_150.Day_35;

import java.util.LinkedList;
import java.util.Queue;

public class Popolated_II {
    static class Node {
        public int val;
        public Node left;
        public Node right;
        public Node next;

        public Node() {}

        public Node(int _val) {
            val = _val;
        }

        public Node(int _val, Node _left, Node _right, Node _next) {
            val = _val;
            left = _left;
            right = _right;
            next = _next;
        }
    }

    public static Node connect(Node root) {
        if (root == null) return null;

        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);

        Node prev = null;

        while (!q.isEmpty()) {
            Node curr = q.poll();

            if (curr == null) {
                if (q.isEmpty()) {
                    break;
                } else {
                    q.add(null);
                }
            } else {
                if (curr.left != null) {
                    q.add(curr.left);
                }
                if (curr.right != null) {
                    q.add(curr.right);
                }
                if (prev != null) {
                    prev.next = curr;
                }
            }

            prev = curr;
        }

        return root;
    }

    public static void printNextPointers(Node root) {
        Node levelStart = root;
        while (levelStart != null) {
            Node curr = levelStart;
            levelStart = null;

            while (curr != null) {
                System.out.print(curr.val + " -> ");
                if (levelStart == null) {
                    levelStart = (curr.left != null) ? curr.left : curr.right;
                }
                curr = curr.next;
            }
            System.out.println("null");
        }
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2, new Node(4), new Node(5), null);
        root.right = new Node(3, null, new Node(7), null);

        connect(root);
        printNextPointers(root);
    }
}
