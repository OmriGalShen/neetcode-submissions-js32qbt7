class LRUCache {
    private Node head;
    private Node tail;
    private int cap;
    private Map<Integer, Node> keyToNode;

    private static class Node {
        Node prev;
        Node next;
        int val;
        int key;
    }

    public LRUCache(int capacity) {
        head = new Node();
        tail = new Node();
        head.next = tail;
        tail.prev = head;
        cap = capacity;
        keyToNode = new HashMap<>();
    }

    public int get(int key) {
        Node node = keyToNode.get(key);
        if (node == null) {
            return -1;
        }
        removeNode(node);
        addNodeToTail(node);
        return node.val;
    }

    public void put(int key, int value) {
        Node node = keyToNode.get(key);
        if (node == null) {
            node = new Node();
            node.key = key;
            keyToNode.put(key, node);
        } else {
            removeNode(node);
        }
        node.val = value;

        addNodeToTail(node);
        if (keyToNode.size() > cap) {
            Node nodeToRemove = head.next;
            removeNode(nodeToRemove);
            keyToNode.remove(nodeToRemove.key);
        }
    }

    private void removeNode(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void addNodeToTail(Node node) {
        Node prevTail = tail.prev;
        prevTail.next = node;
        node.prev = prevTail;
        tail.prev = node;
        node.next = tail;
    }
}
