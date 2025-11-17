package cli.BinaryTree;

import java.util.LinkedList;
import java.util.Queue;

public class TreeTraverse {

    public class Node {
        int data;
        Node left;
        Node right;

        public Node(int val) {
            data = val;
            left = right = null;
        }
    }

    static int idx = -1;

    // Build tree from preorder array (with -1 as null marker)
    public Node buildTree(int[] preorder) {
        idx++;
        if (idx >= preorder.length || preorder[idx] == -1) {
            return null;
        }
        Node root = new Node(preorder[idx]);
        root.left = buildTree(preorder);
        root.right = buildTree(preorder);
        return root;
    }

    // Preorder traversal
    public void preOrder(Node root) {
        if (root == null) return;
        System.out.print(root.data + " "); // print in same line
        preOrder(root.left);
        preOrder(root.right);
    }

    public void inOrder(Node root) {
        if(root == null) return;
            inOrder(root.left);
            System.out.print(root.data + " ");
            inOrder(root.right);
        
    }

    public void postOrder(Node root){
        if(root == null) return;
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data + " ");
    }

    public void levelOrder(Node root){
        if(root==null) return;
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);
        while(q.size() > 0){

        Node curr = q.peek();
        q.poll();

        if(curr == null){
            if(!q.isEmpty()){
                System.out.println();
                q.add(null);
                continue;
            }
            else{
                break;
            }
        }
        System.out.print(curr.data + " ");
        if(curr.left != null){
            q.add(curr.left);
        }
         if(curr.right != null){
            q.add(curr.right);
         }
    }
    
}

public int height(Node root){
    if(root == null) return 0;

    int leftHeight = height(root.left);
    int rightHeight = height(root.right);

    return Math.max(leftHeight,rightHeight) + 1;
}
public int sum(Node root){
    if(root == null){
        return 0;
    }
int leftSum = sum(root.left);
int rightSum = sum(root.right);
root.data += leftSum + rightSum;
return root.data; 
}

public int countNodes(Node root){
    if(root == null) return 0;
    int leftCount = countNodes(root.left);
    int rightCount = countNodes(root.right);
    return (leftCount + rightCount) + 1;
}

public int sumNodes(Node root){
    if(root == null) return 0;
    int leftSum = sumNodes(root.left);
    int rightSum = sumNodes(root.right);
    return (leftSum + rightSum) + root.data;
}
    public static void main(String[] args) {
        int[] treeArr = {1,2,-1,-1,3,4,-1,-1,5,-1,-1};
        TreeTraverse tree = new TreeTraverse();
        Node root = tree.buildTree(treeArr);
        tree.preOrder(root);
        System.out.println();
        tree.sum(root);
        tree.preOrder(root);
        
        //System.out.println("sum of nodes : " + tree.sumNodes(root));
        // System.out.println("Inorder Traversal:");
        // tree.inOrder(root);
    }
}
