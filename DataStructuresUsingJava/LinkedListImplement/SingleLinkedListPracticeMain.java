package LinkedListImplement;

public class SingleLinkedListPracticeMain {

    public static void main(String[] args) {

        SingleLinkedListPractice list = new SingleLinkedListPractice();

        list.insertBeginning(4);
        list.insertBeginning(6);

        list.insertPos(0,23);

//        list.deletePos(0);
//
//        list.deleteBeginning(1);


        list.display();
        System.out.println();
        list.reverse();



        //list.sum();
    }
}
