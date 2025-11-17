package cli.Link_List;

public class FindnodeFromEnd {

    public static Node nthEnd(Node head,int n){
        int size=0;
        Node temp=head;
        while(temp!=null){
            size++;
            temp=temp.next;
        }
        int m = size-n+1;
        temp=head;
        for(int i=1;i<=m-1;i++){
             temp=temp.next;
        }
        return temp;
    }

    public static Node nth2(Node head,int x){
        Node slow=head;
        Node fast=head;
        for(int i=1;i<=x;i++){
            fast=fast.next;
        }
        while(fast!=null){
            slow=slow.next;
            fast=fast.next;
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

        // Node q = nthEnd(a,2);
        // System.out.println(q.data);
        Node p=nth2(a, 4);
        System.out.println(p.data);
        
    }
    
}
