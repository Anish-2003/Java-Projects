package cli.Link_List;

public class LL_ques01 {

    public static class ListNode{
        int val;
        ListNode next;

        ListNode(int val){
           this.val=val;
        }
    }

    public static class Linklist{

        public void deleteNode(ListNode a){
             a.val=a.next.val;
             a.next=a.next.next;
        }

    }
    public static void main(String[] args) {
          ListNode a = new ListNode(2);
          ListNode b = new ListNode(12);
          ListNode c = new ListNode(52);
          ListNode d = new ListNode(192);
              
        a.next=b;
        b.next=c;
        c.next=d;
       
        
    }
    
}
