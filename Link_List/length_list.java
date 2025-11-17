package cli.Link_List;

public class length_list {

    public static class Node{
        int data;
        Node next;

        Node(int data){
            this.data=data;
        }
    }

    static int lengthList(Node head){
        int count =0;
        while(head!=null){
            //System.out.println(count);
            head=head.next;
            count++;
        }
        return count;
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
        //Node head=a;
      int len =  lengthList(a);
      System.out.println(len);
        
    }
    
}
