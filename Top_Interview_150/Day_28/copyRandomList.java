package Top_Interview_150.Day_28;

import java.util.HashMap;

public class copyRandomList {
    static class Node {
        int val;
        Node next;
        Node random;

        public Node(int val) {
            this.val = val;
            this.next = null;
            this.random = null;
        }
    }

    public static Node copy_randomlist(Node head) {
        if (head == null)
            return null;

        HashMap<Node, Node> map = new HashMap<>();
        Node current = head;

        while (current != null) {
            map.put(current, new Node(current.val));
            current = current.next;
        }

        current = head;
        while (current != null) {
            Node copy = map.get(current);
            copy.next = map.get(current.next);
            copy.random = map.get(current.random);
            current = current.next;
        }

        return map.get(head);
    }

    public static void printList(Node node) {
        while (node != null) {
            String randomVal = (node.random != null) ? String.valueOf(node.random.val) : "null";
            System.out.print("[" + node.val + ", random:" + randomVal + "]" + (node.next != null ? " -> " : ""));
            node = node.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);
        Node n4 = new Node(4);
        Node n5 = new Node(5);

        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;

        n1.random = n3;
        n2.random = n1;
        n3.random = n5;
        n4.random = null;
        n5.random = n2;

        Node result = copy_randomlist(n1);
        printList(result);
    }
}
