package custom_implementation;

public class DLL {

    private Node head;
    private Node tail;
    private int size;

    public DLL() {
        this.size = 0;
    }

    public int size() {
        return this.size;
    }

    // add node at beginning - > O(1)
    public void addFirst(int data) {
        Node node = new Node(data);

        node.next = head;
        node.prev = null;
        if(head != null) { // check for NPE -> null pointer exception
            head.prev = node;
        }

        head = node;

        if(tail == null) {
            tail = head;
        }

        size += 1;
    }

    // add the node at end of the list -> O(1)
    public void addLast(int data) {
        Node node = new Node(data);
        node.next = null;
        if(tail == null) {
            addFirst(data);
            return;
        }

        tail.next = node;
        node.prev = tail;
        tail = node;
        size += 1;
    }

    // add the node at any position - > O(n)
    public void add(int data, int idx) {
        Node node = new Node(data);

        if(idx == 0) {
            addFirst(data);
            return;
        }

        if(idx == size) {
            addLast(data);
            return;
        }

        Node temp = head;
        for(int i = 1; i < idx; i++) {
            temp = temp.next;
        }

        node.next = temp.next;
        if(temp.next != null) temp.next.prev = node; // check for NPE
        temp.next = node;
        node.prev = temp;

        size += 1;
    }

    // returns the particular node reference
    public Node get(int idx) {
        Node node = head;
        for(int i = 0; i < idx; i++) {
            node = node.next;
        }

        return node;
    }

    // delete at start -> O(1)
    public int deleteFirst() {
        int data = head.data;
        Node node = head.next;
        node.prev = null;
        head.next = null;

        head = node;
        size -= 1;

        return data;

    }

    // delete at end -> O(1)
    public int deleteLast() {

        if(size <= 1) {
            return deleteFirst();
        }

        int data = tail.data;
        Node node= tail.prev;
        node.next = null;
        tail.prev = null;

        tail = node;
        size -= 1;
        return data;

    }

    // delete at any position -> O(n)
    public int delete(int idx) {
        if(idx == 0) {
            return deleteFirst();
        }

        if(idx == size - 1) {
            deleteLast();
        }

        Node prev = get(idx - 1);
        int data = prev.next.data;
        Node next = prev.next.next;
        next.prev = prev;
        prev.next.next = null;
        if(prev.next != null) prev.next.prev = null;
        prev.next = next;
        size -= 1;

        return data;
    }

    public void display() {
        Node node = head;
        while(node != null)  {
            System.out.print(node.data + " -> ");
            node = node.next;
        }
        System.out.print("END\n");
    }

    public void displayReverse() {
        Node node = tail;

        while(node != null) {
            System.out.print(node.data + " -> ");
            node = node.prev;
        }
        System.out.print("START\n");
    }

    private class Node {
        private int data;
        private Node next;
        private Node prev;

        public Node(int data) {
            this.data = data;
        }

        public Node(int data, Node  next, Node prev) {
            this.data = data;
            this.next = next;
            this.prev = prev;
        }
    }
}
