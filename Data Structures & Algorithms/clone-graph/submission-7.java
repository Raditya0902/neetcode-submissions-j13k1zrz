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
    public Node cloneGraph(Node node) {
        if(node == null) return null;
        return clone(node, new HashMap<>());
    }

    Node clone(Node curr, Map<Node, Node> map){
        if(map.containsKey(curr)) return map.get(curr);
        Node copy = new Node(curr.val);
        map.put(curr, copy);
        for(Node nei: curr.neighbors){
            copy.neighbors.add(clone(nei, map));
        }
        return copy;
    }
}
