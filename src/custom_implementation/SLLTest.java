package custom_implementation;

public class SLLTest {
    public static void main(String[] args) {
        SLL list = new SLL();

        list.addFirst(5);
        list.addFirst(4);
        list.addFirst(3);
        list.addFirst(2);
        list.addFirst(1);

        list.addLast(100);

        list.add(6, 4);
        list.display();
        System.out.println("\nSize: " + list.size());

        System.out.println("\nDeleted node: " + list.delete(4));
        list.display();
        System.out.println("\nDeleted node: " + list.deleteFirst());
        list.display();
        System.out.println("\nDeleted node: " + list.deleteLast());
        list.display();
        System.out.println("\nSize: " + list.size());
    }
}
