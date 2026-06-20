package LinkedListImplement;

public class DoubleLinkedListDemo {

    Node head;
    Node tail;

    DoubleLinkedListDemo(){
        head=null;
        tail=null;
    }

    class Node{
        int data;
        Node addr;
        Node prev;
        Node(int val){
            data=val;
            addr=null;
            prev=null;
        }
    }

    public void insertAtBeginning(int num){

        Node newNode = new Node(num);
        if(head==null){
            head=newNode;
            tail=newNode;
        }
        else{
            head.prev=newNode;
            newNode.addr=head;
            head=newNode;
        }
    }

    public void insertAtPos(int pos,int num){

        if(pos==0){
            insertAtBeginning(num);
        }
        else{
            Node temp=head;
            Node newNode = new Node(num);
            for(int i=0;i<pos;i++){
                temp=temp.addr;
                if(temp==null){
                    throw new IndexOutOfBoundsException("List is Empty");
                }
            }
            newNode.addr=temp.addr;
            newNode.prev=temp;

            if(temp==tail){
                tail=newNode;
            }
            else{
                temp.addr.prev=newNode;
            }
            temp.addr=newNode;
        }
    }

    public void insertLast(int num){

        Node newnode=new Node(num);
        Node temp=head;
        while(temp.addr != null){
            temp=temp.addr;
        }
        temp.addr=newnode;
        newnode.prev=temp;
        tail=newnode;
    }

    public void deletePos(int pos){
        Node temp=head;
        for(int i=0;i<pos;i++){

        }
    }

    public void displayFront(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.addr;
        }
    }

   public void displayReverse(){
        Node temp=tail;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.prev;
        }
   }

}
