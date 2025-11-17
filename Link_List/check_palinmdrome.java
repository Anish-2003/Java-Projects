package cli.Link_List;

public class check_palinmdrome {

    public static class Node{
        int data;Node next;
        Node(int data){
           this.data=data;
        }
    }

    public static Node reverse(Node head){
        Node curr=head;
        Node Next=null;
        Node prev = null;
        while(curr!=null){
            Next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=Next;
        }
        return prev;
    }

    public static boolean ISpalindrome(Node head){
        Node fast=head;
        Node slow=head;
        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }

        Node temp=reverse(slow.next);
        slow.next=temp;
        Node p1=head;
        Node p2=slow.next;
        while(p2!=null){
            if(p1.data!=p2.data) return false;
            p1=p1.next;
            p2=p2.next;
        }
        return true;
    }

   
    public static void main(String[] args) {

        Node a = new Node(2);
        Node b = new Node(12);
        Node c = new Node(22);
        Node d = new Node(12);
        Node e = new Node(2);
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        e.next=null;
       System.out.println(ISpalindrome(a));
        
    }
    
}
