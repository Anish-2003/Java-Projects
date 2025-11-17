package cli.Link_List;

public class doubllyLL_creation {

    public static class Node{
        int data;
        Node next;
        Node prev;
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

    public static void displayrev(Node tail){
        Node temp=tail;
        while(temp!=null){
            System.out.print(temp.data + " ");
            temp=temp.prev;
        }
    }

    public static void displayLL(Node random){
        Node temp=random;
        while(temp.prev!=null){
            System.out.print(temp.data + " ");
            temp=temp.prev;
        }
       
        while(temp!=null){
            System.out.print(temp.data + " ");
            temp=temp.next;
        }
    // System.out.println();
        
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
        System.out.println();
        displayrev(f);
        System.out.println();
        displayLL(e);

        
    }
    
}
