package cli.Link_List;

public class findMiddlenode {

    public static Node find_Middle(Node head){
        Node slow=head;
        Node fast=head;

       
       while(fast!=null && fast.next!=null && fast.next.next!=null){
        slow=slow.next;
        fast=fast.next.next;
       }
       return slow;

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
         Node e = new Node(19);
         Node f = new Node(10);
        a.next=b;
        b.next=c;
        c.next=d;
         d.next=e;
         e.next=f;
        
      Node p=  find_Middle(a);
      System.out.println(p.data);
        
        
        
        
        
    }
    
}
