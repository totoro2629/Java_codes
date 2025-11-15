import javax.swing.tree.TreeNode;
import java.util.*;
public class BST_1 extends Tree_Node{

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first value: ");
        int val = sc.nextInt();
        Tree_Node root = new Tree_Node(val);
        System.out.println("To start enter 1: ");
        while(sc.nextInt()==1){
            int ch;
            System.out.println("Enter choice: ");
            ch = sc.nextInt();
            switch(ch)
            {
                case 2:
                    System.out.println("Enter value to be inserted: ");
                    int v = sc.nextInt();
                    insert(v,root);
                    break;
                case 3:
                    System.out.println("The inorder traversal is: ");
                    inorder(root);
                    break;
                case 4:
                    System.out.println("The preorder traversal is: ");
                    preorder(root);
                    break;
                case 5:
                    System.out.println("The postorder traversal is: ");
                    postorder(root);
                    break;
                case 6:
                    System.out.println("Enter value to be searched: ");
                    int a = sc.nextInt();
                    int k=search(root,a);
                    if(k==-1)
                        System.out.println("The searched value is not found");
                    else
                        System.out.println("The searched value is found");
                    break;
                case 7:
                    System.out.println("Enter value to be deleted: ");
                    int d = sc.nextInt();
                    delete(root,d);
                    break;

                default:
                    System.out.println("Invalid choice");
            }
            System.out.println();
            System.out.println("Press 1 to continue");
        }
    }
}
