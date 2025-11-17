package cli.BinaryTree;

public class KthLevel {
    public class Node {
        int data;
        Node left;
        Node right;

        Node(int val){
            data=val;
            left=right=null;
        }
    }

    static int idx = -1;
    public Node buildTree(int[] Arr){
        idx++;
        if(idx >= Arr.length || Arr[idx] == -1){
            return null;
        }
        Node root = new Node(Arr[idx]);
        root.left = buildTree(Arr);
        root.right= buildTree(Arr);
        return root;
    }

    public void kthLevel(Node root , int k){
        if(root == null) return;
        if(k == 1) {
            System.out.println(root.data);
            return;
        }
        kthLevel(root.left, k-1);
        kthLevel(root.right, k-1);
    }
    public static void main(String[] args) {
        int[] Arr = {1,2,7,-1,-1,-1,3,4,-1,-1,5,-1,-1};
        KthLevel tree = new KthLevel();
        Node root = tree.buildTree(Arr);
        tree.kthLevel(root,3);
    }
}
