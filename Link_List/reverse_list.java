package cli.Link_List;

public class reverse_list {

    public static class Node{
        int data;Node next;
        Node(int data){
            this.data=data;
        }
    }

    public static Node reverse(Node head){
        if(head.next==null) return head;
        Node newhead = reverse(head.next);
        head.next.next=head;
        head.next=null;
        return newhead;
    }

    public static void displayRev(Node head){
        if(head==null) return ;
        displayRev(head.next);
        System.out.print(head.data + " ");
    }

    public static void display(Node head){
        if(head==null) return;
       System.out.print(head.data + " ");
        display(head.next);
        //System.out.println();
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
        e.next=null;

        display(a);
        a=reverse(a);
        display(a);
        
    }
    
}
