class LRUCache {
    class Node {
        int key;
        int value;
        Node prev;
        Node next;

        public Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private HashMap<Integer, Node> map;
    private int size;
    private Node first;
    private Node last;

    public LRUCache(int capacity) {
        this.map = new HashMap<>();
        this.size = capacity;
    }

    public int get(int key) {
        Node node;
        if (map.containsKey(key)) {
            node = map.get(key);
        } else {
            return -1;
        }
        updateNodes(node);
        return node.value;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            Node node = map.get(key);
            node.value = value;
            updateNodes(node);
        } else {
            if (map.size() == size) {
                map.remove(last.key);
                last = last.prev;
                if (last != null) {
                    last.next = null;
                } else {
                    first = null;
                }
            }
            Node node = new Node(key, value);
            node.next = first;
            if (first != null) {
                first.prev = node;
            }
            first = node;
            if (last == null) {
                last = first;
            }
            map.put(key, node);
        }
    }

    public void updateNodes(Node node) {
        if (node == first) {
            return;
        }
        if (node == last) {
            last = node.prev;
        }
        if (node.prev != null) {
            node.prev.next = node.next;
        }
        if (node.next != null) {
            node.next.prev = node.prev;
        }
        node.prev = null;
        node.next = first;
        if (first != null) {
            first.prev = node;
        }
        first = node;
    }
}