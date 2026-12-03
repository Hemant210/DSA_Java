package Top_Interview_150.Day_31;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class LRU {

    class Node {
        int key, value;
        Node prev, next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private int capacity;
    private HashMap<Integer, Node> map;
    private Node head;
    private Node tail;

    public LRU(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();
        head = new Node(-1, -1);
        tail = new Node(-1, -1);
        head.next = tail;
        tail.prev = head;
    }

    private void addNode(Node node) {
        Node temp = head.next;
        node.next = temp;
        node.prev = head;
        head.next = node;
        temp.prev = node;
    }

    private void deleteNode(Node node) {
        Node prevNode = node.prev;
        Node nextNode = node.next;
        prevNode.next = nextNode;
        nextNode.prev = prevNode;
    }

    public int get(int key) {
        if (!map.containsKey(key)) {
            return -1;
        }
        Node ansNode = map.get(key);

        deleteNode(ansNode);
        addNode(ansNode);

        return ansNode.value;
    }

    // ---------------- PUT ----------------
    public void put(int key, int value) {
        if (capacity <= 0)
            return;

        if (map.containsKey(key)) {
            Node oldNode = map.get(key);
            deleteNode(oldNode);
            map.remove(key);
        }

        if (map.size() == capacity) {
            Node lru = tail.prev;
            map.remove(lru.key);
            deleteNode(lru);
        }

        Node newNode = new Node(key, value);
        addNode(newNode);
        map.put(key, newNode);
    }

    public static void main(String[] args) {
        String[] commands = { "LRUCache", "put", "put", "get", "put", "get", "put", "get", "get", "get" };
        int[][] inputs = { { 2 }, { 1, 1 }, { 2, 2 }, { 1 }, { 3, 3 }, { 2 }, { 4, 4 }, { 1 }, { 3 }, { 4 } };

        List<Integer> output = new ArrayList<>();
        LRU lruCache = null;

        for (int i = 0; i < commands.length; i++) {
            switch (commands[i]) {
                case "LRUCache":
                    lruCache = new LRU(inputs[i][0]);
                    output.add(null);
                    break;
                case "put":
                    lruCache.put(inputs[i][0], inputs[i][1]);
                    output.add(null);
                    break;
                case "get":
                    output.add(lruCache.get(inputs[i][0]));
                    break;
            }
        }

        System.out.println(output);
    }
}
