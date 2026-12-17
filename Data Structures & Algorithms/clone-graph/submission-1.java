/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    // time: O(E+V)
    // space: O(E+V)
    public Node cloneGraph(Node node) {
        Map<Node, Node> ogToClone = new HashMap<>();
        return dfs(node, ogToClone);
    }

    private Node dfs(Node node, Map<Node, Node> ogToClone) {
        if (node == null) {
            return null;
        }
        if (ogToClone.containsKey(node)) {
            return ogToClone.get(node);
        }
        Node nodeClone = new Node(node.val);
        ogToClone.put(node, nodeClone);
        List<Node> nodeCloneChildren = new ArrayList<>();
        for (Node nei : node.neighbors) {
            nodeCloneChildren.add(dfs(nei, ogToClone));
        }
        nodeClone.neighbors = nodeCloneChildren;
        return nodeClone;
    }
}