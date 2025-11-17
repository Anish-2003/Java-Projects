package cli.Link_List;

public class removeDuplicates {

  public static  class Node {
        int data;Node next;
        Node(int data){
            this.data=data;
        }
    }

    public static void display(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data + " ");
            temp=temp.next;
        }
    }

    public static Node deleteDuplicates(Node head){
        Node temp=head;
        while(temp!=null && temp.next!=null){
            if(temp.next.data==temp.data){
                temp.next=temp.next.next;
            }
            if(temp.next==null) return null;
            if(temp.next.data!=temp.data){
                temp=temp.next;
            }
        }
        return head;
    }
public static void main(String[] args) {
    Node a = new Node(2);
    Node b = new Node(12);
    Node c = new Node(12);
    Node d = new Node(19);
    Node e = new Node(19);
    Node f = new Node(19);
    Node g = new Node(1);
    Node h = new Node(1);
    a.next=b;
    b.next=c;
    c.next=d;
    d.next=e;
    e.next=f;
    f.next=g;
    g.next=h;
    deleteDuplicates(a);
    display(a);

}
    
}
