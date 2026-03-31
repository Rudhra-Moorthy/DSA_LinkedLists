package custom_implementation;

public class CLL {

    private Node head;
    private Node tail;
    private int size;

    public CLL() {
        this.size = 0;
        this.head = null;
        this.tail = null;
    }

    public int size() {
        return this.size;
    }

    // Insert at first - > O(1)
    public void addFirst(int data) {
        Node node = new Node(data);

        node.next = head;
        head = node;

        if(tail == null) {
            tail = head;
        }
        tail.next = node;

        size++;
    }

    // insert at last - > O(1)
    public void addLast(int data) {
        Node node = new Node(data);
        if(tail == null) {
            addFirst(data);
            return;
        }

        tail.next = node;
        node.next = head;
        tail = node;

        size++;
    }

    // Insert at any position - > O(n)
    public void add(int data, int idx) {
        if(idx == 0) {
            addFirst(data);
            return;
        }

        if(idx == size - 1) {
            addLast(data);
            return;
        }

        Node node = new Node(data);
        Node prev = get(idx - 1);

        node.next = prev.next;
        prev.next = node;
        size++;

    }

    // delete at first - > O(1)
    public int deleteFirst() {
        int data = head.data;
        Node next = head.next;
        head.next = null;
        head = next;

        if(head == null) {
            tail = null;
        } else {
            tail.next = head;
        }
        size--;

        return data;
    }

    // delete at last -> O(1)
    public int deleteLast() {
        if(size <= 1) {
            return deleteFirst();
        }

        Node prev = get(size - 2);
        prev.next = tail.next;
        int data = tail.data;
        tail.next = null;
        tail = prev;
        size--;

        return data;
    }

    // delete at any position -> O(n)
    public int delete(int idx) {
        if(idx == 0) {
            return deleteFirst();
        }

        if(idx == size - 1) {
            return deleteLast();
        }

        Node prev = get(idx - 1);
        Node next = prev.next.next;
        int data = prev.next.data;
        prev.next.next = null;

        prev.next = next;
        size--;
        return data;
    }


    public Node get(int idx) {
        Node node = head;

        for(int i = 0; i < idx; i++) {
            node = node.next;
        }

        return node;
    }

    public void display() {
        Node node = head;

        do {
            System.out.print(node.data + " -> ");
            node = node.next;
        } while(node != head);
        System.out.println("HEAD");
    }

    private class Node {
        private int data;
        private Node next;

        public Node(int data) {
            this.data = data;
        }

        public Node (int data, Node next) {
            this.data = data;
            this.next = next;
        }
    }
}
