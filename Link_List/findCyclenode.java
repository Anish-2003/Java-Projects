package cli.Link_List;

public class findCyclenode {

    public static Node cycle_node(Node head){
        Node slow=head;
        Node fast=head;

       

        
        while(fast!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(fast==slow) break;
        }
        Node temp=head;
        while(temp!=slow){
            slow=slow.next;
            temp=temp.next;
        }
        return slow;
    }

    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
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
         e.next=a;

        Node p=cycle_node(a);
        System.out.println(p.data);
      
        
    }
    
}
