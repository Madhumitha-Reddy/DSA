class AllOne {
    private class Node {
        int count;
        Set<String> keys;
        Node prev, next;

        Node(int count) {
            this.count = count;
            keys = new LinkedHashSet<>();
        }
    }

    private Node head, tail;
    private Map<String, Node> map;

    public AllOne() {
        head = new Node(0);
        tail = new Node(0);
        head.next = tail;
        tail.prev = head;
        map = new HashMap<>();
    }

    public void inc(String key) {
        if (!map.containsKey(key)) {
            if (head.next == tail || head.next.count != 1) {
                insertAfter(head, new Node(1));
            }

            head.next.keys.add(key);
            map.put(key, head.next);
        } else {
            Node curr = map.get(key);

            if (curr.next == tail || curr.next.count != curr.count + 1) {
                insertAfter(curr, new Node(curr.count + 1));
            }

            Node next = curr.next;
            next.keys.add(key);
            map.put(key, next);

            curr.keys.remove(key);

            if (curr.keys.isEmpty()) {
                remove(curr);
            }
        }
    }

    public void dec(String key) {
        if (!map.containsKey(key)) {
            return;
        }

        Node curr = map.get(key);

        if (curr.count == 1) {
            map.remove(key);
        } else {
            if (curr.prev == head || curr.prev.count != curr.count - 1) {
                insertAfter(curr.prev, new Node(curr.count - 1));
            }

            Node prev = curr.prev;
            prev.keys.add(key);
            map.put(key, prev);
        }

        curr.keys.remove(key);

        if (curr.keys.isEmpty()) {
            remove(curr);
        }
    }

    public String getMaxKey() {
        return tail.prev == head ? "" : tail.prev.keys.iterator().next();
    }

    public String getMinKey() {
        return head.next == tail ? "" : head.next.keys.iterator().next();
    }

    private void insertAfter(Node curr, Node node) {
        node.next = curr.next;
        node.prev = curr;
        curr.next.prev = node;
        curr.next = node;
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
}

/**
 * Your AllOne object will be instantiated and called as such:
 * AllOne obj = new AllOne();
 * obj.inc(key);
 * obj.dec(key);
 * String param_3 = obj.getMaxKey();
 * String param_4 = obj.getMinKey();
 */