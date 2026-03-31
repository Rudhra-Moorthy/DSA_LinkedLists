package custom_implementation;

public class CLLTest {
    public static void main(String[] args) {
        CLL list = new CLL();
        list.addLast(6);
        list.addFirst(5);
        list.addFirst(4);
        list.addFirst(3);
        list.addFirst(2);
        list.addFirst(1);
        list.add(7, 3);
        list.display();

        System.out.println(list.deleteFirst());
        list.display();

        System.out.println(list.deleteLast());
        list.display();

        System.out.println(list.delete(3));
        list.display();


    }
}
