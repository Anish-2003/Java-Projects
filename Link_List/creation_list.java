package cli.Link_List;

public class creation_list {

 public static class Node{
        int data;
        Node next;
 
          Node(int data){
            this.data=data;
        }
    }

    static void displayRecursive(Node head){
       // Node temp=a;
        if(head==null) return;
       displayRecursive(head.next); //reverse order
        System.out.print(head.data + " ");
    // displayRecursive(head.next);
    }
    public static void main(String[] args) {
        Node a = new Node(2);
        Node b = new Node(12);
        Node c = new Node(22);
        Node d = new Node(29);
        Node e = new Node(19);
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        Node head = a;
        //d.next=null;

        // System.out.print(a.data + "->");
        // System.out.print(b.data + "->");
        // System.out.print(c.data + "->");
        // System.out.print(d.data + " -> null");
        //Node temp=a;
        // for(int i=1;i<=4;i++){
        //     System.out.print(temp.data + " ");
        //     temp=temp.next;
        // }

        // while(temp!=null){
        //     System.out.print(temp.data);
        //     temp=temp.next;
        // }

        displayRecursive(head);
        System.out.println();
    }
}
