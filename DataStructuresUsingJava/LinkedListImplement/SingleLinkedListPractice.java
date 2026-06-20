package LinkedListImplement;

public class SingleLinkedListPractice {

    Node head;

    SingleLinkedListPractice(){
        head=null;
    }

    class Node{
        int data;
        Node addr;
        Node(int val){
            addr=null;
            data=val;
        }

    }

    public void insertBeginning(int n){
        Node newNode = new Node(n);
        if(head==null){
            head=newNode;
        }
        else{
            newNode.addr=head;
            head=newNode;
        }
    }

    public void insertPos(int pos,int n){

        if(pos==0){
            insertBeginning(n);
            return;
        }
        Node newNode = new Node(n);
        Node temp=head;
        for(int i=0;i<pos-1;i++){
            temp=temp.addr;
            if(temp==null){
                throw new IndexOutOfBoundsException("Invalid position "+pos);
            }
        }
        newNode.addr=temp.addr;
        temp.addr=newNode;
    }

    public void deleteBeginning(int pos){

        if(pos==0){
            head=head.addr;
        }
        if(head==null){
            throw new IndexOutOfBoundsException("List is Empty");
        }
    }

    public void deletePos(int pos){

        if(pos==0){
            deleteBeginning(pos);
            return;
        }
        if(head==null){
            deleteBeginning(pos);
            return;
        }

        Node temp=head;
        Node prev=null;
        for(int i=0;i<pos;i++){
            prev=temp;
            temp=temp.addr;
        }
        prev.addr=temp.addr;
    }

    public void reverse(){
        Node prev=null;
        Node current=head;
        Node next=head.addr;
        while(current!=null){
            next=current.addr;
            current.addr=prev;
            prev=current;
            current=next;
        }
        head=prev;
    }

    public void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.addr;
        }
    }

//    public void sum(){
//        Node temp=head;
//        int sum = 0;
//        while(temp!=null){
//            sum+=temp.data;
//            temp=temp.addr;
//        }
//        System.out.println(sum);
//    }
}
