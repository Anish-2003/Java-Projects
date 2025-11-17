package cli.Link_List;

public class DeleteMiddlenode {

    public static Node RemoveMid(Node head){
        Node slow=head;
        Node fast=head;
        if(head==null){
            return null;
        }

        while(fast.next.next!=null && fast.next.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        slow.next=slow.next.next;
        return head;
    }
    public static void display(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data + " ");
            temp=temp.next;
        }
    }

    public static class Node{
        int data;Node next;
        Node(int data){
            this.data=data;
        }

    }
    public static void main(String[] args) {
        Node a = new Node(2);
        Node b = new Node(12);
        Node c = new Node(22);
        Node d = new Node(29);
       // Node e = new Node(19);
        a.next=b;
        b.next=c;
        c.next=d;
       // d.next=e;
        a=RemoveMid(a);
        display(a);
        
    }
    
}
