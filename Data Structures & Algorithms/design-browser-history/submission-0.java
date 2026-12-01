class BrowserHistory {
    private Node head;
    private Node curr;

    private static class Node {
        Node prev;
        Node next;
        String val;
    }

    public BrowserHistory(String homepage) {
        curr = new Node();
        curr.val = homepage;
        head = new Node();
        head.next = curr;
        curr.prev = head;
    }

    public void visit(String url) {
        Node node = new Node();
        node.val = url;
        curr.next = node;
        node.prev = curr;
        curr = curr.next;
    }

    public String back(int steps) {
        for (int i = 0; i < steps && curr.prev != head; i++) {
            curr = curr.prev;
        }
        return curr.val;
    }

    public String forward(int steps) {
        for (int i = 0; i < steps && curr.next != null; i++) {
            curr = curr.next;
        }
        return curr.val;
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */