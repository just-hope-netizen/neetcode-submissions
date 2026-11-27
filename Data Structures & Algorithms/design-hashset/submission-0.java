class MyHashSet {
    private Node[] vals;

    public MyHashSet() {
        this.vals = new Node[10001];
    }

    public void add(int key) {
        int bucket = key % vals.length;
        Node head = vals[bucket];
        Node prev = null;
        while (head != null) {
            if (head.key == key){

                return;
            }
            prev = head;
            head = head.next;
        }
        Node curr = new Node();
        curr.key = key;
        if (prev == null) {
            vals[bucket] = curr;

        } else {
            prev.next = curr;
        }
    }

    public void remove(int key) {
        int bucket = key % vals.length;
        Node head = vals[bucket];
        Node prev = null;

        while (head != null) {
            if (head.key == key && prev == null) {
                vals[bucket] = head.next;

                return;
            } else if (head.key == key && prev != null) {
                prev.next = head.next;
                return;
            } else {
                prev = head;
                head = head.next;
            }
        }
    }

    public boolean contains(int key) {
        int bucket = key % vals.length;
        Node head = vals[bucket];
        while (head != null) {
            if (head.key == key){

                return true;
            }
            head = head.next;
        }

        return false;

    }
}

class Node {
    int key;
    Node next;
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */