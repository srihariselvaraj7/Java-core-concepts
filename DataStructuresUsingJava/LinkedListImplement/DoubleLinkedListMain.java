package LinkedListImplement;

public class DoubleLinkedListMain {

    public static void main(String[] args) {

        DoubleLinkedListDemo list = new DoubleLinkedListDemo();

        list.insertAtBeginning(2);
//        list.insertAtBeginning(3);
//        list.insertAtBeginning(5);
//
//        list.insertAtPos(2,8);
        list.insertLast(3);

        list.displayFront();

        System.out.println();

        list.displayReverse();
    }
}
