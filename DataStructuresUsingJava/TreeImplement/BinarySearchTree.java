package TreeImplement;

class Node{
    int data;
    Node left,right;

    Node(int data){
        this.data=data;
        left=right=null;
    }

    public Node insert(Node root,int val){
        if(root==null)
            return new Node(val);
        if(root.data > val){
            root.left=insert(root.left,val);
        }else if(root.data < val){
            root.right=insert(root.right,val);
        }
        return root;
    }

    public void inorderTraverse(Node node){
        if(node==null)
            return;
        inorderTraverse(node.left);
        System.out.print(node.data+" ");
        inorderTraverse(node.right);
    }

    public Node searchNode(Node root,int val){
        if(root==null || root.data==val)
            return root;
        if(val < root.data)
            searchNode(root.left,val);
        else
            searchNode(root.right,val);
        return root;
    }
}
public class BinarySearchTree {
    public static void main(String[] args) {
        Node root = new Node(50);
        root.insert(root,70);
        root.insert(root,20);
        root.insert(root,45);
        root.insert(root,60);
        root.insert(root,56);
        root.insert(root,89);

        root.inorderTraverse(root);

        System.out.println();

        if(root.searchNode(root,56)==null)
            System.out.println("Element not Found");
        else
            System.out.println("Element Found");
    }
}
