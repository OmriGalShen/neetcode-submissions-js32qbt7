class MyHashSet {
    private int size = 1000;
    private Node[] arr;

    private static class Node {
        Node next;
        int val;
    }

    public MyHashSet() {
        arr = new Node[size];
        for (int i = 0; i < size; i++) {
            arr[i] = new Node();
        }
    }

    public void add(int key) {
        if(contains(key)){
            return;
        }
        int hashVal = key % arr.length;
        Node newNode = new Node();
        newNode.val = key;
        newNode.next = arr[hashVal].next;
        arr[hashVal].next = newNode;
    }

    public void remove(int key) {
        int hashVal = key % arr.length;
        Node curr = arr[hashVal];
        while (curr.next != null && curr.next.val != key) {
            curr = curr.next;
        }
        if (curr.next != null) {
            curr.next = curr.next.next;
        }
    }

    public boolean contains(int key) {
        int hashVal = key % arr.length;
        Node curr = arr[hashVal].next;
        while (curr != null && curr.val != key) {
            curr = curr.next;
        }
        return curr != null;
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */