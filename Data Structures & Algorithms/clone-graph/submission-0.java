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
    Set<Integer> set;
    Map<Node, Node> map;

    public Node cloneGraph(Node node) {
        if (node == null) {
            return node;
        }
        set = new HashSet<>();
        map = new HashMap<>();
        set.add(node.val);
        build(node);
        for(Map.Entry<Node, Node> entry : map.entrySet()){
            List<Node> n = new ArrayList<>();
            for(Node neighbor : entry.getKey().neighbors){
                n.add(map.get(neighbor));
            }
            entry.getValue().neighbors = n;
        }
        return map.get(node);
    }

    public void build(Node node) {
        System.out.println(node.val);
        map.put(node, new Node(node.val));
        for (Node n : node.neighbors) {
            if (!set.contains(n.val)) {
                set.add(n.val);
                build(n);
            }
        }
    }
}