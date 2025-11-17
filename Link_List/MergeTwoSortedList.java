package cli.Link_List;

public class MergeTwoSortedList {

    // public static Node merge_list(Node list1,Node list2){
    //     Node t1=list1;
    //     Node t2=list2;
    //     Node head=new Node(100);
    //     Node temp=head;

    //     while(t1!=null && t2!=null){
    //         if(t1.data<t2.data){
    //             Node a=new Node(t1.data);
    //             temp.next=a;
    //             temp=a;
    //             t1=t1.next;
    //         }
    //         else {
    //             Node a=new Node(t2.data);
    //             temp.next=a;
    //             temp=a;
    //             t2=t2.next;
    //         }
    //     }
    //     if(t1==null){
    //         temp.next=t2;
    //     }
    //     else{
    //         temp.next=t1;
    //     }
    //     return head.next;
    // }

    public static Node MERGE(Node l1,Node l2){
        Node t1=l1;
        Node t2=l2;
        Node h = new Node(100);
        Node temp=h;
        while(t1!=null && t2!=null){
            if(t1.data<t2.data){
                temp.next=t1;
                temp=t1;
                t1=t1.next;
              }
              else{
                temp.next=t2;
                temp=t2;
                t2=t2.next;
              }

        }
        if(t1==null){
            temp.next=t2;
        }
        else{
            temp.next=t1;
        }
        return h.next;
    }

    public static class Node{
        int data;Node next;
        Node(int data){
            this.data=data;
        }
    }
    public static void main(String[] args) {
          Node list1 = new Node(2);
          list1.next = new Node(4);
          list1.next.next = new Node(8);
          list1.next.next.next = new Node(9);

          Node list2 = new Node(1);
          list2.next = new Node(3);
          list2.next.next = new Node(7);
          list2.next.next.next = new Node(10);

          //Node r =  merge_list(list1, list2);
         Node r = MERGE(list1, list2);
         // Node temp=r;
         Node temp=r;
          System.out.println("merged list are \n");
          while(temp!=null){
            System.out.print(temp.data + " ");
            temp=temp.next;
          }
        
    }
    
}
