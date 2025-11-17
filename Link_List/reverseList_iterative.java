package cli.Link_List;

public class reverseList_iterative {

    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }

    public static Node REVERSE(Node head){
        Node curr=head;
        Node prev=null;
        Node Next=null;
        while(curr!=null){
           Next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=Next;
        }
        return prev;
    }

    public static void display(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data + " ");
            temp=temp.next;
        }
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
        REVERSE(a);
        System.out.println();
        display(e);
        
    }
    
}
