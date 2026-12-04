package Top_Interview_150.Day_32;

public class Binary_Tree {
    public static class Node {
        int data;
        Node left, right;

        Node(int d){
            data = d;
            left = null;
            right = null;
        }
    }

    public static void printholder(Node node){
        if(node == null) return ;
        printholder(node.left);
        System.out.println(node.data + " ");
        printholder(node.right);
    }
    public static void main(String[] args) {
        Node firstNode = new Node(2);
        Node secondNode = new Node(3);
        Node thirdNode = new Node(4);
        Node fourthNode = new Node(5);
        
        firstNode.left = secondNode;
        firstNode.right = thirdNode;
        secondNode.left = fourthNode;

        printholder(firstNode);
    }
}
