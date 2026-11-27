class MyHashMap {
    private Node[] vals;

    public MyHashMap() {
        this.vals = new Node[1001];
    }

    public void put(int key, int value) {
        int index = key % vals.length;
        Node head = vals[index];
         Node prev = null;
        while (head != null) {
            if (head.key == key) {
                head.val = value;
                return;
            }
            prev = head;
            head = head.next;
        }
        Node v = new Node(key, value);
        if (prev == null) {
            vals[index] = v;
            return;
        }

        prev.next = v;
        
    }

    public int get(int key) {
        int index = key % vals.length;
        Node head = vals[index];
        while (head != null) {
            if (head.key == key) {
                return head.val;
            }
            head = head.next;
        }
        return -1;
    }

    public void remove(int key) {
        int index = key % vals.length;
        Node head = vals[index];
        Node prev = null;
        while (head != null) {
            if (head.key == key && prev == null) {
                vals[index] = head.next;
                return;
            }
            if (prev != null && head.key == key) {
                prev.next = head.next;
                return;
            }
            prev = head;
            head = head.next;
        }
    }
}

class Node {
     int key;
     int val;
     Node next;

    Node(int key, int val) {
        this.key = key;
        this.val = val;
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */