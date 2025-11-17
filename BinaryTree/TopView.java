package cli.BinaryTree;

import java.util.Map;
import java.util.TreeMap;

public class TopView {
    static class Node{
        int data;
        Node left,right;
        Node(int val){
            data=val;
            left=right=null;
        }
    }

    static int idx = -1;
    public static Node buildTree(int[] preorder){
        idx++;
        if(idx >= preorder.length || preorder[idx] == -1) {
            return null;
    }
    Node root = new Node(preorder[idx]);
    root.left = buildTree(preorder);
    root.right = buildTree(preorder);
    return root;
}

static class Info {
    int val,depth;
    Info(int v,int d){
        val=v;depth=d;
    }
}

public static void topViews(Node root,int hd,int depth, Map<Integer,Info> map){
if (root == null) return;

        if (!map.containsKey(hd) || depth < map.get(hd).depth) {
            map.put(hd, new Info(root.data, depth));
        }

        topViews(root.left, hd - 1, depth + 1, map);
        topViews(root.right, hd + 1, depth + 1, map);
}

public static void printView(Node root){
    Map<Integer,Info> map = new TreeMap<>();
    topViews(root,0,0,map);
    for(Info info : map.values()){
        System.out.print(info.val + " ");
    }
}
    public static void main(String[] args) {
        int[] preorder = {1,2,-1,-1,3,4,-1,-1,5,-1,-1};
        Node root = buildTree(preorder);
        System.out.println("Top view : ");
        printView(root);
    }
}
