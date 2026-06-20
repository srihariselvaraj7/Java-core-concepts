public class linkedDemo {
    Node head;
    linkedDemo(){
        head=null;
    }
    class Node{
        int val;
        Node addr;

        Node(int n){
            val=n;
            addr=null;
        }
    }

    public void insertBeginning(int data){
        Node node = new Node(data);
        if(head==null)
            head=node;
        else{
            node.addr=head;
            head=node;
        }
    }

    public void display(){
        Node itr=head;
        while(itr!=null){
            System.out.print(itr.val+" ");
            itr=itr.addr;
        }
    }
}
