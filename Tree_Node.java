import com.sun.source.tree.Tree;

import javax.swing.*;

public class Tree_Node {
    int data;
    Tree_Node left;
    Tree_Node right;

    public Tree_Node(){

    }

    public Tree_Node(int data) {
        this.data = data;
    }

    public Tree_Node(int data, Tree_Node left, Tree_Node right) {
        this.data = data;
        this.left = left;
        this.right = right;
    }

    public static Tree_Node insert(int data,Tree_Node root) {
        if (root == null) {
            root = new Tree_Node(data);
        }
        else if(data < root.data) {
            root.left = insert(data, root.left);
            }

        else if(data > root.data) {
            root.right = insert(data, root.right);
        }
        return root;
    }

    public static void inorder(Tree_Node root) {
        if(root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    public static void preorder(Tree_Node root) {
        if(root != null) {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    public static void postorder(Tree_Node root) {
        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }
    }

    public static int search(Tree_Node root, int val)
        {
         if(root == null)
             return -1;

         if(root.data == val)
             return root.data;
         else if(root.data > val)
             return search(root.left, val);
         else
             return search(root.right, val);
    }
    public static Tree_Node findMin(Tree_Node root) {
        if(root.left!=null)
            return findMin(root.left);
        else
            return root;
    }

    public static Tree_Node delete(Tree_Node root, int val) {
        if(root == null)
            return null;
        else if(root.data>val)
            root.left = delete(root.left, val);
        else if(root.data<val)
            root.right = delete(root.right, val);
        else {
            //case 1
            if(root.left == null && root.right == null)
                root = null;

            //case 2.1
            else if(root.left == null)
            {
                root = root.right;
            }
            //case 2.2
            else if(root.right == null)
            {
                root = root.left;
            }
            //case 3
            else {
                Tree_Node temp = findMin(root.right);
                root.data = temp.data;
                root.right = delete(root.right, temp.data);
            }

        }
        return root;
    }
}
