package LinkedListImplement;

public class SingleLinkedListDemo {

    Node head;

     SingleLinkedListDemo() {
         head = null;
    }

    class Node {
        int data;
        Node addr;

        Node(int val) {
            data = val;
            addr = null;
        }
    }

    public void checkParticularElement(int num){

         Node temp=head;
         boolean flag=false;
         while(temp!=null){
             if(temp.data==num) {
                 flag = true;
                 System.out.println("Element found");
                 break;
             }
             temp=temp.addr;
         }
         if(!flag){
             System.out.println("Element not found");
         }
    }

    public void updateElement(int pos,int num){
         Node temp=head;
         for(int i=0;i<pos-1;i++){
             temp.data=num;
         }
    }

    public void insertAtBeginning(int num) {
        Node newnode = new Node(num);
        if (head == null) {
            head=newnode;
        }
        else{
            newnode.addr=head;
            head=newnode;
        }
    }

    public void insertAtLast(int num){
        Node newnode= new Node(num);
         Node temp=head;
         while(temp.addr!=null) {
             temp = temp.addr;
         }
         temp.addr=newnode;
    }

    public void insertAtPos(int num,int pos){
         if(pos==0){
             insertAtBeginning(num);
             return;
         }
         Node newnode = new Node(num);
         Node temp=head;
         for(int i=0;i<pos-1;i++){
             temp=temp.addr;
             if(temp==null){
                 throw new IndexOutOfBoundsException("Invalid Position "+pos);
             }
         }
         newnode.addr=temp.addr;
         temp.addr=newnode;
    }

    public void swap(int pos1,int pos2){
         Node temp=head;
         Node n1=null;
         Node n2=null;
         int pos=0;
         while(temp!=null){
             if(pos==pos1)
                 n1=temp;
             if(pos==pos2)
                 n2=temp;
             temp=temp.addr;
             pos++;
         }
         if(n1==null || n2==null) {
             System.out.println("Enter correct position");
             return;
         }
         int t=n1.data;
         n1.data=n2.data;
         n2.data=t;
    }

    public void deleteAtBeginning(int pos){
        if(head==null){
            throw new IndexOutOfBoundsException("List is Empty");
        }
        if(pos==0){
            head=head.addr;
        }
    }

    public void deleteAtPos(int pos){

        if(head==null){
            throw new IndexOutOfBoundsException("List is Empty");
        }
        if(pos==0){
            deleteAtBeginning(pos);
            return;
        }

         Node temp=head;
         //Node prev=null;
         for(int i=0;i<pos;i++){
             //prev=temp;
             temp=temp.addr;
         }
         //prev.addr=temp.addr;
        temp.addr=temp.addr.addr;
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

}

