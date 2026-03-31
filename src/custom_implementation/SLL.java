package custom_implementation;

public class SLL {

    private Node head;
    private Node tail; // Adding at last done in O(1) constant time...
    private int size;

    public SLL(){
        this.size = 0;
    }

    public int size() {
        return this.size;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    // Insert at first
    public void addFirst(int data) {

        Node node = new Node(data);
        node.next = head;
        head = node;

        if(tail == null) {
            tail = head;
        }

        size += 1;

    }

    // Insert at last -> O(1)
    public void addLast(int data) {

        Node node = new Node(data);
        if(tail == null) { // before adding the node at last, check whether the list has elements or not....
            addFirst(data);
            return;
        }

        tail.next = node;
        tail = node;
        size += 1;

    }

    // Insert at any position -> O(n)
    public void add(int data, int idx) {

        // If the idx is 0, then add the node at first
        if(idx == 0) {
            addFirst(data);
            return;
        }

        // If the idx is equal to size, then add the node at last
        if(idx == size) {
            addLast(data);
            return;
        }

        Node temp = head;
        for(int i = 1; i < idx; i++) {
            temp = temp.next;
        }

        Node node;
        node = new Node(data, temp.next);
        temp.next = node;

        size += 1;

    }

    // Check whether present or not present -> O(n)
    public boolean contains(int data) {
        Node node = head;
        while(node != null){
            if(node.data == data) {
                return true;
            }
            node = node.next;
        }

        return false;
    }

    // returns particular node reference
    public Node get(int idx) {
        Node node = head;
        for(int i = 0; i < idx; i++) {
            node = node.next;
        }
        return node;
    }

    // delete at first -> O(1)
    public int deleteFirst() {

        int data = head.data;
        head = head.next;

        if(head == null) {
            tail = null;
        }
        size -= 1;

        return data;
    }

    // delete at last -> O(n)
    public int deleteLast() {
        if(size <= 1) {
            return deleteFirst();
        }

        Node secondLast = get(size - 2);
        int data = tail.data;
        tail = secondLast;
        tail.next = null;
        size -= 1;
        return data;
    }

    // delete at any position -> O(idx)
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
        size -= 1;

        return data;
    }

    // Display
    public void display() {
        Node temp = head;

        while(temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.print("END");
    }


    private class Node {
        private int data;
        private Node next;

        public Node(int data) {
            this.data = data;
        }

        public Node(int data, Node next) {
            this.data = data;
            this.next = next;
        }
    }
}
