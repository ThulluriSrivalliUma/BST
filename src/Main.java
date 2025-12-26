import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        BST bst=new BST();
        System.out.println("Enter the number of nodes: ");
        int n=sc.nextInt();
        System.out.println("Enter the elements: ");
        for(int i=0;i<n;i++){
            bst.add(sc.nextInt());
        }
        System.out.print("BST: ");
        bst.inorder(bst.root);
        System.out.println("\nTree Size: "+bst.size());
        System.out.println("Enter the element to be searched: ");
        int search= sc.nextInt();
        if (bst.search(bst.root,search)) {
            System.out.println("Element "+search+" is found.");
        }
        else {
            System.out.println("Element "+search+" is not found.");
        }
    }
}
