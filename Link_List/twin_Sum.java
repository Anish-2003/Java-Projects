package cli.Link_List;

public class twin_Sum {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }

    public static Node reverse(Node head){
        Node curr=head;
        Node Next=null;
        Node prev=null;
        while(curr!=null){
            Next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=Next;
        }
        return prev;
    }

    public static int TwinSum(Node head){
        Node fast=head;
        Node slow=head;
        while(fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        slow.next=reverse(slow.next);
        int Max=0;
        Node p1=head;
        Node p2=slow.next;
        
        while(p2!=null){
            int sum=p1.data+p2.data;
            if(Max<sum)
            Max=sum;
            p1=p1.next;
            p2=p2.next;
        }
        return Max;
    }

    public static void main(String[] args) {

        
        Node a = new Node(2);
        Node b = new Node(12);
        Node c = new Node(22);
        Node d = new Node(2);
        Node e = new Node(19);
        Node f = new Node(19);
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        e.next=f;
        f.next=null;
        System.out.println(TwinSum(a));
        
    }
    
}
