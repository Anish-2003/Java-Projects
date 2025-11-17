package cli.Link_List;

public class palindrome_DLL {

    public static class Node{
        int data;
        Node next;Node prev;
        Node(int data){
            this.data=data;
        }
    }

    public static boolean ispalindrome(Node head){
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        Node h=head;
        Node t=temp;
        while(h!=t){
            if(h.data!=t.data) return false;
            h=h.next;
            t=t.prev;
        }
        return true;
    }

    public static void sum(Node head,int target){
        Node h=head;
        Node t=head;
       
        while(t.next!=null){
            t=t.next;
        }
      
        
        while(h!=t && t.next!=h){
            if((h.data+t.data)==target){
                
                System.out.println(h.data + "," + t.data);
                h=h.next;
                t=t.prev;
            }
            
            else if((h.data+t.data)>target)
                t=t.prev;
            
            else
                h=h.next;
            
        }
        
    }
    public static void main(String[] args) {

        Node a = new Node(6);
        Node b = new Node(9);
        Node c = new Node(10);
        Node d = new Node(11);
        Node e = new Node(12);
        Node f = new Node(16);
        int target=21;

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
      //  System.out.println(ispalindrome(a));
        sum(a, target);
       
    }
    
}
