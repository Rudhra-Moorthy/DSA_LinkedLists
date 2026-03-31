package custom_implementation;

public class DLLTest {

    public static void main(String[] args) {
        DLL list = new DLL();
//        System.out.println("DLL list size: " + list.size());

        list.addFirst(12);
        list.addFirst(2);
        list.addFirst(3);
        list.addFirst(10);
        list.addFirst(1);
        list.addLast(20);
        list.add(40, 3);
        list.display();
        System.out.println(list.deleteFirst());
        System.out.println(list.delete(3));
        System.out.println(list.deleteLast());

        list.display();
//        list.displayReverse();

    }

}
