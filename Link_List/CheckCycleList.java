package cli.Link_List;

public class CheckCycleList {

    public static class Node{
        int data;Node next;
        Node(int data){
            this.data=data;
        }
    }

    public static boolean findCycle(Node head){
        Node slow=head;
        Node fast=head;
        if(head==null) return false;
        if(head.next==null) return false;

        while(slow!=null && fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(fast==slow) return true;
        }
        return false;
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
        e.next=c;

        System.out.println(findCycle(a));
        
    }
    
}
