package TreeImplement;

class TreeNode{
    int data;
    TreeNode left;
    TreeNode right;

    TreeNode(int data){
        this.data=data;
        left=null;
        right=null;
    }

    public void insertLeft(TreeNode node,int data){
        TreeNode newNode = new TreeNode(data);
        node.left=newNode;
    }

    public void insertRight(TreeNode node,int data){
        TreeNode newNode = new TreeNode(data);
        node.right=newNode;
    }

    public void preOrder(TreeNode node){
        if(node==null)
            return;
        System.out.print(node.data+" ");
        preOrder(node.left);
        preOrder(node.right);
    }

    public void inOrder(TreeNode node){
        if(node==null)
            return;
        inOrder(node.left);
        System.out.print(node.data+" ");
        inOrder(node.right);
    }

    public void postOrder(TreeNode node){
        if(node==null)
            return;
        postOrder(node.left);
        postOrder(node.right);
        System.out.print(node.data+" ");
    }
}

class Main{
    public static void main(String args[]){
        TreeNode root=new TreeNode(20);
        root.insertLeft(root,15);
        root.insertRight(root,18);
        root.insertLeft(root.left,20);
        root.insertLeft(root.right,13);
        root.insertRight(root.right,30);
        root.insertRight(root.left,34);


        root.preOrder(root);
        System.out.println(" ");
        root.inOrder(root);
        System.out.println(" ");
        root.postOrder(root);
    }
}

