public class BST {
    MyNode root;
    void add(int key) {
        MyNode newNode=new MyNode(key);
        root=add(root,newNode);
    }
    int size() {
        return treeSize(root);
    }
    private int treeSize(MyNode node) {
        if (node==null)
            return 0;
        return 1+treeSize(node.left)+treeSize(node.right);
    }
    private MyNode add(MyNode current,MyNode newNode) {
        if (current==null) {
            return newNode;
        }
        if (newNode.compareTo(current)<0) {
            current.left =add(current.left,newNode);
        }
        else if (newNode.compareTo(current)>0) {
            current.right =add(current.right,newNode);
        }
        return current;
    }
    void inorder(MyNode node) {
        if (node!=null) {
            inorder(node.left);
            System.out.print(node.key+" ");
            inorder(node.right);
        }
    }
}
