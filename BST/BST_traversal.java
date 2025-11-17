package cli.BST;
import java.util.*;

public class BST_traversal {

    public class Node{
       int data;
       Node left;
       Node right;

       Node(int val){
        data=val;
        left=right=null;
       }
    }

    public Node insert(Node root,int val){
        if(root == null){
            return new Node(val);
        }
        if(val < root.data){
            root.left = insert(root.left , val);
        }
        else if(val > root.data){
            root.right = insert(root.right,val);
        }
        return root;
    }

    public void inorder(Node root){
        if(root == null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public boolean searchNode(Node root,int key){
        if(root == null){
            return false;
        }
        else if(root.data == key){
            return true;
        }
        else if(root.data > key){
          return  searchNode(root.left, key);
        }
        else{
          return  searchNode(root.right, key);
        }
    }

    private int minValue(Node root){
        int min = root.data;
        while(root.left != null){
            root = root.left;
            min = root.data;
        }
        return min;
    }
    
    public Node delNode(Node root,int key){
        if(root == null){
            return null;
        }
        if(key < root.data){
            root.left = delNode(root.left,key);
        }
        else if(key > root.data){
            root.right = delNode(root.right, key);
        }
        else{
            if(root.left == null){
                return root.right;
            }
            else if(root.right == null){
                return root.left;
            }
            else{
                root.data = minValue(root.right);
                root.right = delNode(root.right, root.data);
            }
        }
        return root;
    }

    public Node buildBST(List<Integer> arr){
       Node root = null;
       for(int val : arr){

            root =  insert(root,val);
       }
       return root;
    }

    
    public static void main(String[] args) {
        BST_traversal bst = new BST_traversal();
        List<Integer> arr =  Arrays.asList(8, 3, 10, 1, 6, 14, 4, 7, 13);
        Node root = bst.buildBST(arr);
        System.out.println("inorder Traversal : ");
        bst.inorder(root);
        
        System.out.println();

        System.out.println("search 6 : " + bst.searchNode(root, 6));
        System.out.println("search 11 : " + bst.searchNode(root, 11));

        root = bst.delNode(root, 7);
        System.out.println("After deleting node 7 : ");
        bst.inorder(root);
    }
}
