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
    // space: O(V)
    public Node cloneGraph(Node node) {
        if(node == null){
            return null;
        }
        Map<Node, Node> ogToClone = new HashMap<>();
        dfs(node, ogToClone);
        return ogToClone.get(node);
    }

    private void dfs(Node node, Map<Node, Node> ogToClone){
        if(node == null){
            return;
        }
        Node clone = new Node(node.val);
        ogToClone.put(node, clone);
        List<Node> cloneNei = new ArrayList<>();
        for(Node nei:node.neighbors){
            if(!ogToClone.containsKey(nei)){
                dfs(nei, ogToClone);
            }
            cloneNei.add(ogToClone.get(nei));
        }
        clone.neighbors = cloneNei;
    }
}