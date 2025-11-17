package cli.Link_List;

public class insertion_doublyLL {

    public static class Node{
        int data;
        Node next;Node prev;
        Node(int data){
             this.data=data;
        }
    }

    public static void display(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data + " ");
            temp=temp.next;
        }
    }

    public static Node InsertBegin(Node head){
        Node t = new Node(78);
        t.next=head;
        head.prev=t;
        head=t;
        return head;
    }

    public static void InsertIdx(Node head,int idx,int data){
        Node s=head;
        for(int i=1;i<=idx-1;i++){
            s=s.next;
        }
        Node r = s.next;
        Node t=new Node(data);
        s.next=t;
        t.prev=s;
        t.next=r;
        r.prev=t;
    }

    public static void InsertLast(Node head){
       
       Node temp=head;
       while(temp.next!=null){
        
        temp=temp.next;
       }
       Node p=new Node(67);
       temp.next=p;
       p.prev=temp;
         
    }


    public static void main(String[] args) {

        Node a = new Node(6);
        Node b = new Node(9);
        Node c = new Node(1);
        Node d = new Node(0);
        Node e = new Node(12);
        Node f = new Node(7);
         
        a.next=b;
        a.prev=null;
        b.next=c;
        b.prev=a;
        c.next=d;
        c.prev=b;
        d.next=e;
        d.prev=c;
        e.next=f;
        e.prev=d;
        f.next=null;
        f.prev=e;
        display(a);
     
        // System.out.println();
        // display(InsertBegin(a));
        // System.out.println();
        // InsertLast(a);
        // display(a);
        InsertIdx(a, 04, 13);
        System.out.println();
        display(a);
        
    }
    
}
